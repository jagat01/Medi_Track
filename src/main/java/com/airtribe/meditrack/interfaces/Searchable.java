package com.airtribe.meditrack.interfaces;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Generic Searchable interface.
 * Demonstrates Generics, abstract search contracts, and default methods with Java Streams.
 *
 * @param <T> Entity type being searched
 */
public interface Searchable<T> {

    /**
     * Determines whether this entity matches a search keyword.
     * @param keyword search term
     * @return true if matches, false otherwise
     */
    boolean matches(String keyword);

    /**
     * Filters a list of items using the keyword match.
     * Default method leveraging streams.
     *
     * @param items list of generic items
     * @param keyword search keyword
     * @return list of matching items
     */
    default List<T> searchByKeyword(List<T> items, String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return items;
        }
        String lower = keyword.toLowerCase().trim();
        return items.stream()
                .filter(item -> {
                    if (item instanceof Searchable) {
                        return ((Searchable<?>) item).matches(lower);
                    }
                    return item.toString().toLowerCase().contains(lower);
                })
                .collect(Collectors.toList());
    }
}
