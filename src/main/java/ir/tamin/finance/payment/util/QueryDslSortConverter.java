package ir.tamin.finance.payment.util;

import com.querydsl.core.types.Order;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Path;
import com.querydsl.core.types.dsl.PathBuilder;
import ir.tamin.finance.payment.exception.BadRequestException;
import ir.tamin.framework.ws.rest.json.Sort;
import ir.tamin.framework.ws.rest.json.SortWrapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
public class QueryDslSortConverter {

    /**
     * Converts SortWrapper to QueryDSL OrderSpecifiers with security validation
     *
     * @param sortWrapper           Sort criteria container
     * @param rootPath              Root PathBuilder for entity (e.g., new PathBuilder<>(User.class, "user"))
     * @param allowedSortProperties Whitelist of allowed sort properties (SECURITY CRITICAL)
     * @param <T>                   Entity type
     * @return Array of OrderSpecifiers ready for repository consumption
     * @throws IllegalArgumentException on invalid/unauthorized sort properties
     */
    public static <T> OrderSpecifier<?>[] toOrderSpecifiers(
            SortWrapper sortWrapper,
            PathBuilder<T> rootPath,
            Set<String> allowedSortProperties) {

        if (sortWrapper == null || rootPath == null || sortWrapper.getSortSet() == null || sortWrapper.getSortSet().isEmpty()) {
            return new OrderSpecifier[0];
        }

        if (allowedSortProperties != null) {
            validateAllowedProperties(sortWrapper, allowedSortProperties);
        }


        return sortWrapper.getSortSet().stream()
                .filter(Objects::nonNull)
                .map(sort -> convertSingleSort(sort, rootPath))
                .toArray(OrderSpecifier[]::new);
    }

    /**
     * SECURITY CRITICAL: Prevent overposting and information leakage
     */
    private static void validateAllowedProperties(SortWrapper wrapper, Set<String> allowed) {
        if (allowed == null || allowed.isEmpty()) {
            throw new IllegalStateException("Sort property whitelist cannot be empty. Configure allowed sort fields!");
        }

        Set<String> invalid = wrapper.getSortSet().stream()
                .filter(Objects::nonNull)
                .map(Sort::getProperty)
                .filter(prop -> !allowed.contains(prop))
                .collect(Collectors.toSet());

        if (!invalid.isEmpty()) {
            String msg = String.format(
                    "Unauthorized sort properties detected. Allowed: %s | Rejected: %s",
                    String.join(", ", allowed),
                    String.join(", ", invalid)
            );
            log.warn("Sort security violation: {}", msg);
            throw new BadRequestException("Invalid sort properties: " + String.join(", ", invalid));
        }
    }

    private static OrderSpecifier<?> convertSingleSort(Sort sort, PathBuilder<?> rootPath) {
        if (sort.getProperty() == null || sort.getProperty().trim().isEmpty()) {
            throw new IllegalArgumentException("Sort property cannot be empty");
        }
        if (sort.getDirection() == null) {
            throw new IllegalArgumentException("Sort direction required for property: " + sort.getProperty());
        }

        try {
            Path<?> path = resolvePath(rootPath, sort.getProperty().trim());
            Order order = (sort.getDirection() == Sort.Direction.ASC) ? Order.ASC : Order.DESC;

            @SuppressWarnings("unchecked")
            Path<? extends Comparable<?>> comparablePath = (Path<? extends Comparable<?>>) path;
            return new OrderSpecifier<>(order, comparablePath);

        } catch (Exception e) {
            String msg = String.format("Invalid sort property '%s': %s",
                    sort.getProperty(), e.getMessage());
            log.error(msg, e);
            throw new IllegalArgumentException(msg, e);
        }
    }

    /**
     * Resolves nested property paths with entity traversal validation
     * Example: "department.name" -> traverses department entity to get name path
     */
    private static Path<?> resolvePath(PathBuilder<?> root, String property) {
        String[] parts = property.split("\\.");

        PathBuilder<?> current = root;
        for (int i = 0; i < parts.length - 1; i++) {
            String part = parts[i].trim();
            if (!StringUtils.hasText(part)) {
                throw new IllegalArgumentException("Empty segment in property path: " + property);
            }

            Path<?> next = current.get(part);
            if (!(next instanceof PathBuilder)) {
                throw new IllegalArgumentException(String.format(
                        "Cannot traverse non-entity property '%s' in path '%s' (type: %s). " +
                                "Only entity relationships can be traversed for sorting.",
                        part, property, next.getClass().getSimpleName()));
            }
            current = (PathBuilder<?>) next;
        }

        String leafProperty = parts[parts.length - 1].trim();
        if (!StringUtils.hasText(leafProperty)) {
            throw new IllegalArgumentException("Invalid trailing segment in property path: " + property);
        }
        return current.get(leafProperty);
    }

    // ==================== HELPER METHODS FOR CONTROLLER ====================

    /**
     * Create safe default whitelist (CALLER MUST CUSTOMIZE PER ENDPOINT)
     * Example usage in controller:
     * Set<String> allowed = QueryDslSortConverter.createWhitelist("id", "name", "createdDate");
     */
    public static Set<String> createWhitelist(String... properties) {
        return Arrays.stream(properties)
                .filter(StringUtils::hasText)
                .map(String::toLowerCase)
                .map(String::trim)
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    /**
     * Convert Spring Data Sort to our SortWrapper (for hybrid implementations)
     */
    public static SortWrapper fromSpringDataSort(org.springframework.data.domain.Sort springSort) {
        SortWrapper wrapper = new SortWrapper();
        Set<Sort> sorts = new LinkedHashSet<>();

        springSort.forEach(order -> {
            Sort sort = new Sort();
            sort.setProperty(order.getProperty());
            sort.setDirection(order.isAscending() ? Sort.Direction.ASC : Sort.Direction.DESC);
            sorts.add(sort);
        });

        wrapper.setSortSet(sorts);
        return wrapper;
    }

}
