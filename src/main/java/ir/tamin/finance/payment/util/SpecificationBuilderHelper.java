package ir.tamin.finance.payment.util;

import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.framework.ws.rest.json.Filter;
import ir.tamin.framework.ws.rest.json.FilterWrapper;
import ir.tamin.framework.ws.rest.json.SortWrapper;
import jakarta.persistence.criteria.Path;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SpecificationBuilderHelper {

    public static <T> Specification<T> buildSpecification(FilterWrapper filterWrapper) {
        Specification<T> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filterWrapper != null) {
                for (Filter filter : filterWrapper.getFilters()) {
                    Path<?> path = getPath(root, filter.getProperty());
                    Class<?> fieldClass = path.getJavaType();

                    final boolean isFieldDate = fieldClass.equals(LocalDateTime.class) || fieldClass.equals(LocalDate.class);
                    switch (filter.getOperator()) {
                        case EQUAL, _EQUAL -> {
                            if (fieldClass.isEnum()) {
                                Object enumValue = getEnumValueFromString(fieldClass, filter.getValue());
                                predicates.add(cb.equal(path, enumValue));
                                break;
                            }
                            if (Boolean.class.equals(fieldClass)) {
                                Boolean booleanValue = filter.getValue().equals("true") ? Boolean.TRUE : Boolean.FALSE;
                                predicates.add(cb.equal(path, booleanValue));
                                break;
                            }

                            if (isFieldDate) {
                                LocalDate date = LocalDate.parse(filter.getValue());
                                LocalDateTime st = date.atStartOfDay();
                                LocalDateTime end = date.atTime(LocalTime.MAX);

                                @SuppressWarnings("unchecked")
                                Path<LocalDateTime> dateTimePath = (Path<LocalDateTime>) path;

                                predicates.add(cb.between(dateTimePath, st, end));
                                break;
                            }
                            predicates.add(cb.equal(path, filter.getValue()));
                        }
                        case NOT_EQUAL -> {
                            if (fieldClass.isEnum()) {
                                Object enumValue = getEnumValueFromString(fieldClass, filter.getValue());
                                predicates.add(cb.notEqual(path, enumValue));
                                break;
                            }
                            if (Boolean.class.equals(fieldClass)) {
                                Boolean booleanValue = filter.getValue().equals("true") ? Boolean.TRUE : Boolean.FALSE;
                                predicates.add(cb.notEqual(path, booleanValue));
                                break;
                            }
                            predicates.add(cb.notEqual(path, filter.getValue()));
                        }
                        case IN -> {
                            if (fieldClass.isEnum()) {
                                Object enumValue = getEnumValueFromString(fieldClass, filter.getValue());
                                predicates.add(cb.equal(path, enumValue));
                                break;
                            }
                            if (Boolean.class.equals(fieldClass)) {
                                Boolean booleanValue = filter.getValue().equals("true") ? Boolean.TRUE : Boolean.FALSE;
                                predicates.add(cb.equal(path, booleanValue));
                                break;
                            }
                            predicates.add(path.in((Object) (filter.getValue()).split(",")));
                        }
                        case NOT_IN -> predicates.add(path.in((Object) (filter.getValue()).split(",")).not());
                        case LIKE ->
                                predicates.add(cb.like(path.as(String.class), "%" + (filter.getValue()).replace("*", "") + "%"));
                        case BETWEEN -> {
                            String[] values = filter.getValue().split(",");
                            if (values.length == 2) {
                                predicates.add(cb.between(path.as(String.class), values[0], values[1]));
                            }
                        }
                        case GREATER_THAN_OR_EQUAL -> {
                            if (isFieldDate) {
                                LocalDate date = LocalDate.parse(filter.getValue());

                                @SuppressWarnings("unchecked")
                                Path<LocalDateTime> dateTimePath = (Path<LocalDateTime>) path;
                                predicates.add(cb.greaterThanOrEqualTo(dateTimePath, date.atStartOfDay()));
                                break;
                            }

                            predicates.add(cb.greaterThanOrEqualTo(path.as(String.class), filter.getValue()));
                        }
                        case LESS_THAN_OR_EQUAL -> {
                            if (isFieldDate) {
                                LocalDate date = LocalDate.parse(filter.getValue());

                                @SuppressWarnings("unchecked")
                                Path<LocalDateTime> dateTimePath = (Path<LocalDateTime>) path;
                                LocalDateTime end = date.atTime(LocalTime.MAX);
                                predicates.add(cb.lessThanOrEqualTo(dateTimePath, end));
                                break;
                            }
                            predicates.add(cb.lessThanOrEqualTo(path.as(String.class), filter.getValue()));
                        }
                        case GREATER_THAN -> predicates.add(cb.greaterThan(path.as(String.class), filter.getValue()));
                        case LESS_THAN -> predicates.add(cb.lessThan(path.as(String.class), filter.getValue()));
                        case IS_NULL -> predicates.add(cb.isNull(path));
                        case IS_NOT_NULL -> predicates.add(cb.isNotNull(path));
                        default -> throw new IllegalArgumentException("Unsupported operation: " + filter.getOperator());
                    }
                }
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };


        return spec;
    }


    public static PageRequest buildPageRequest(SortWrapper sortWrapper, PageRequest request) {
        Sort sort = Sort.unsorted();

        if (sortWrapper != null) {
            for (ir.tamin.framework.ws.rest.json.Sort s : sortWrapper.getSortSet()) {
                Sort nextSort = s.getDirection() == ir.tamin.framework.ws.rest.json.Sort.Direction.ASC ?
                        Sort.by(s.getProperty()).ascending() : Sort.by(s.getProperty()).descending();
                sort = sort.and(nextSort);
            }
        }
        return request.withSort(sort);
    }


    private static Path<?> getPath(Path<?> root, String propertyPath) {
        String[] parts = propertyPath.split("\\.");
        Path<?> path = root;
        for (String part : parts) {
            path = path.get(part);
        }
        return path;
    }

    private static <E extends Enum<E>> E getEnumValueFromString(Class<?> enumClass, String value) {
        try {
            return Enum.valueOf((Class<E>) enumClass, value);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Provided class is not an enum type: " + enumClass);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("invalid.input", value);
        }
    }
}
