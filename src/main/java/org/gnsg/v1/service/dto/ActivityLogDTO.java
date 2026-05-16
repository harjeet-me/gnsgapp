package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link org.gnsg.v1.domain.ActivityLog} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ActivityLogDTO implements Serializable {

    private Long id;

    @Size(max = 80)
    private String referenceType;

    @Size(max = 80)
    private String referenceNo;

    @NotNull
    @Size(max = 100)
    private String activityType;

    @Lob
    private String description;

    @Size(max = 100)
    private String performedBy;

    private Instant performedAt;

    private Instant createdDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenceType() {
        return referenceType;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public void setPerformedBy(String performedBy) {
        this.performedBy = performedBy;
    }

    public Instant getPerformedAt() {
        return performedAt;
    }

    public void setPerformedAt(Instant performedAt) {
        this.performedAt = performedAt;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ActivityLogDTO)) {
            return false;
        }

        ActivityLogDTO activityLogDTO = (ActivityLogDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, activityLogDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ActivityLogDTO{" +
            "id=" + getId() +
            ", referenceType='" + getReferenceType() + "'" +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", activityType='" + getActivityType() + "'" +
            ", description='" + getDescription() + "'" +
            ", performedBy='" + getPerformedBy() + "'" +
            ", performedAt='" + getPerformedAt() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            "}";
    }
}
