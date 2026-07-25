package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import com.airtribe.meditrack.util.DateUtil;

/**
 * Base Abstract Class for all domain entities in MediTrack.
 * Demonstrates abstraction, encapsulation, timestamping, and Serializable interface.
 */
public abstract class MedicalEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public MedicalEntity() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public MedicalEntity(String id) {
        this();
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
        touch();
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void touch() {
        this.updatedAt = LocalDateTime.now();
    }

    /**
     * Abstract method for entity summary representation.
     */
    public abstract String getSummary();

    /**
     * Abstract method to validate entity integrity.
     */
    public abstract void validate();

    public String getFormattedCreatedAt() {
        return DateUtil.formatDisplayDateTime(createdAt);
    }
}
