package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.MedicalEntity;
import java.io.Serializable;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Generic In-Memory Storage Container.
 * Demonstrates Generics (<T extends MedicalEntity>), Collections (Map, List), and Java 8 Streams.
 *
 * @param <T> Domain entity type extending MedicalEntity
 */
public class DataStore<T extends MedicalEntity> implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, T> storageMap;

    public DataStore() {
        this.storageMap = new LinkedHashMap<>();
    }

    public synchronized void save(T entity) {
        Validator.validateNotNull(entity, "Entity");
        Validator.validateStringNotEmpty(entity.getId(), "Entity ID");
        storageMap.put(entity.getId(), entity);
    }

    public synchronized Optional<T> findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(storageMap.get(id.trim()));
    }

    public synchronized boolean delete(String id) {
        if (id == null) return false;
        return storageMap.remove(id.trim()) != null;
    }

    public synchronized List<T> findAll() {
        return new ArrayList<>(storageMap.values());
    }

    public synchronized List<T> filter(Predicate<T> predicate) {
        if (predicate == null) return findAll();
        return storageMap.values().stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public synchronized int size() {
        return storageMap.size();
    }

    public synchronized void clear() {
        storageMap.clear();
    }

    public synchronized boolean containsId(String id) {
        return id != null && storageMap.containsKey(id.trim());
    }
}
