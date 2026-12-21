package ir.tamin.finance.payment.util;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.*;
import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.framework.ws.rest.json.Filter;
import ir.tamin.framework.ws.rest.json.FilterWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
public final class QueryDslFilterConverter {

    private QueryDslFilterConverter() {
    }

    public static <T> Predicate toPredicate(List<Filter> filters, PathBuilder<T> root) {
        FilterWrapper wrapper = new FilterWrapper();
        wrapper.setFilters(new LinkedHashSet<>(filters));
        return toPredicate(wrapper, root);
    }

    public static <T> Predicate toPredicate(FilterWrapper filterWrapper, PathBuilder<T> root) {
        Assert.notNull(root, "Entity path must not be null");

        if (filterWrapper == null || filterWrapper.isEmpty()) {
            return Expressions.TRUE;
        }

        BooleanBuilder builder = new BooleanBuilder();
        for (Filter filter : Optional.ofNullable(filterWrapper.getFilters()).orElse(Collections.emptySet())) {
            try {
                if (!isValid(filter)) continue;

                Predicate predicate = buildPredicate(filter, root);
                if (predicate != null) {
                    builder.and(predicate);
                }

            } catch (Exception e) {
                log.error("Filter FAILED [{} {} {}] → {}", filter.getProperty(), filter.getOperator(), filter.getValue(), e.getMessage(), e);
            }
        }

        return builder.hasValue() ? builder.getValue() : Expressions.TRUE;
    }

    private static boolean isValid(Filter f) {
        if (f == null || !StringUtils.hasText(f.getProperty()) || f.getOperator() == null) {
            return false;
        }
        return !(requiresValue(f.getOperator()) && !StringUtils.hasText(f.getValue()));
    }

    private static boolean requiresValue(Filter.Operator op) {
        return !(op == Filter.Operator.IS_NULL || op == Filter.Operator.IS_NOT_NULL);
    }

    private static Predicate buildPredicate(Filter filter, PathBuilder<?> root) {
        Path<?> path = resolvePath(root, filter.getProperty());
        Filter.Operator operator = filter.getOperator();

        if (operator == Filter.Operator.IS_NULL) {
            return ExpressionUtils.predicate(Ops.IS_NULL, path);
        }
        if (operator == Filter.Operator.IS_NOT_NULL) {
            return ExpressionUtils.predicate(Ops.IS_NOT_NULL, path);
        }

        Object parsedValue = parseValue(path, filter.getValue(), operator);

        if (operator == Filter.Operator.BETWEEN) {
            List<?> values = (List<?>) parsedValue;
            assert values != null;
            return ExpressionUtils.predicate(Ops.BETWEEN, path,
                    ConstantImpl.create(values.get(0)),
                    ConstantImpl.create(values.get(1)));
        }

        if (operator == Filter.Operator.IN || operator == Filter.Operator.NOT_IN) {
            assert parsedValue != null;
            List<?> values = ((List<?>) parsedValue).stream()
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

            if (values.isEmpty()) {
                return operator == Filter.Operator.IN ? Expressions.FALSE : Expressions.TRUE;
            }

            return ExpressionUtils.predicate(
                    operator == Filter.Operator.IN ? Ops.IN : Ops.NOT_IN,
                    path,
                    ConstantImpl.create(values)
            );
        }

        if (parsedValue == null) return null;

        return ExpressionUtils.predicate(mapOperator(operator), path, ConstantImpl.create(parsedValue));
    }

    private static Path<?> resolvePath(PathBuilder<?> root, String property) {
        String[] parts = property.split("\\.");
        PathBuilder<?> current = root;

        for (int i = 0; i < parts.length - 1; i++) {
            current = current.get(parts[i], Object.class);
        }

        return current.get(parts[parts.length - 1]);
    }

    private static Object parseValue(Path<?> path, String value, Filter.Operator operator) {

        if (!StringUtils.hasText(value)) {
            return (operator == Filter.Operator.IN || operator == Filter.Operator.NOT_IN || operator == Filter.Operator.BETWEEN)
                    ? Collections.emptyList()
                    : null;
        }

        if (operator == Filter.Operator.IN || operator == Filter.Operator.NOT_IN) {
            return Arrays.stream(value.split(","))
                    .map(String::trim)
                    .map(v -> parseSingle(path, v))
                    .collect(Collectors.toList());
        }

        if (operator == Filter.Operator.BETWEEN) {
            String[] parts = value.split(",", 2);
            return List.of(
                    parseSingle(path, parts[0].trim()),
                    parseSingle(path, parts[1].trim())
            );
        }

        return parseSingle(path, value.trim());
    }

    private static Object parseSingle(Path<?> path, String value) {
        Class<?> type = resolveFieldType(path);

        log.debug("Resolving type for path {} → {}", path, type);

        if (type == null) {
            log.warn("Unknown type for path {} → fallback to String", path);
            return value;
        }

        if (type == String.class) return value;

        if (type == Boolean.class || type == boolean.class) {
            return Boolean.parseBoolean(value);
        }

        if (Number.class.isAssignableFrom(type)) {
            return parseNumber(value, type);
        }

        if (type == LocalDate.class) return LocalDate.parse(value);
        if (type == LocalDateTime.class) return LocalDateTime.parse(value);
        if (type == LocalTime.class) return LocalTime.parse(value);
        if (type == Instant.class) return Instant.parse(value);

        if (Date.class.isAssignableFrom(type)) {
            return java.sql.Date.valueOf(LocalDate.parse(value));
        }

        if (type.isEnum()) {
            return Enum.valueOf((Class<Enum>) type, value);
        }

        return value;
    }

    private static Number parseNumber(String value, Class<?> type) {
        if (type == Integer.class || type == int.class) return Integer.parseInt(value);
        if (type == Long.class || type == long.class) return Long.parseLong(value);
        if (type == Double.class || type == double.class) return Double.parseDouble(value);
        if (type == Float.class || type == float.class) return Float.parseFloat(value);
        return new BigDecimal(value);
    }

    private static Class<?> resolveFieldType(Path<?> path) {
        try {
            PathMetadata metadata = path.getMetadata();
            if (metadata == null) return null;

            List<String> fullPath = new ArrayList<>();
            PathMetadata current = metadata;

            while (current != null && current.getName() != null) {
                fullPath.add(current.getName());
                if (current.getParent() != null) {
                    current = current.getParent().getMetadata();
                } else {
                    break;
                }
            }

            Collections.reverse(fullPath);

            if (fullPath.size() <= 1) return null;

            fullPath = fullPath.subList(1, fullPath.size());

            Path<?> root = metadata.getParent();
            while (root != null) {
                Path<?> p = root;
                if (p.getMetadata().getParent() == null) break;
                root = p.getMetadata().getParent();
            }

            Class<?> currentType;

            if (root instanceof PathBuilder<?>) {
                currentType = ((PathBuilder<?>) root).getType();
            } else if (root instanceof EntityPathBase<?>) {
                currentType = ((EntityPathBase<?>) root).getType();
            } else {
                return null;
            }

            for (String fieldName : fullPath) {
                Field field = getFieldFromHierarchy(currentType, fieldName);
                field.setAccessible(true);
                currentType = field.getType();
            }

            return currentType;

        } catch (Exception e) {
            log.warn("Reflection failed for {} → {}", path, e.getMessage());
            return null;
        }
    }

    private static Ops mapOperator(Filter.Operator op) {
        return switch (op) {
            case EQUAL, _EQUAL -> Ops.EQ;
            case NOT_EQUAL -> Ops.NE;
            case LIKE -> Ops.LIKE;
            case LIKE_CASE_INSENSITIVE -> Ops.LIKE_IC;
            case GREATER_THAN, AFTER -> Ops.GT;
            case GREATER_THAN_OR_EQUAL -> Ops.GOE;
            case LESS_THAN, BEFORE -> Ops.LT;
            case LESS_THAN_OR_EQUAL -> Ops.LOE;
            default -> throw new UnsupportedOperationException("Unsupported operator: " + op);
        };
    }

    private static Field getFieldFromHierarchy(Class<?> clazz, String fieldName) throws NoSuchFieldException {
        Class<?> current = clazz;
        while (current != null && current != Object.class) {
            try {
                Field field = current.getDeclaredField(fieldName);
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException e) {
                current = current.getSuperclass();
            }
        }
        assert clazz != null;
        throw new NoSuchFieldException("Field '" + fieldName + "' not found in class " + clazz.getName() + " or its parents");
    }
}