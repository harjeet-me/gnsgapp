package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.ActivityLog} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.ActivityLogResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /activity-logs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ActivityLogCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private StringFilter activityType;

    private StringFilter performedBy;

    private InstantFilter performedAt;

    private InstantFilter createdDate;

    private Boolean distinct;

    public ActivityLogCriteria() {}

    public ActivityLogCriteria(ActivityLogCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.activityType = other.optionalActivityType().map(StringFilter::copy).orElse(null);
        this.performedBy = other.optionalPerformedBy().map(StringFilter::copy).orElse(null);
        this.performedAt = other.optionalPerformedAt().map(InstantFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ActivityLogCriteria copy() {
        return new ActivityLogCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getReferenceType() {
        return referenceType;
    }

    public Optional<StringFilter> optionalReferenceType() {
        return Optional.ofNullable(referenceType);
    }

    public StringFilter referenceType() {
        if (referenceType == null) {
            setReferenceType(new StringFilter());
        }
        return referenceType;
    }

    public void setReferenceType(StringFilter referenceType) {
        this.referenceType = referenceType;
    }

    public StringFilter getReferenceNo() {
        return referenceNo;
    }

    public Optional<StringFilter> optionalReferenceNo() {
        return Optional.ofNullable(referenceNo);
    }

    public StringFilter referenceNo() {
        if (referenceNo == null) {
            setReferenceNo(new StringFilter());
        }
        return referenceNo;
    }

    public void setReferenceNo(StringFilter referenceNo) {
        this.referenceNo = referenceNo;
    }

    public StringFilter getActivityType() {
        return activityType;
    }

    public Optional<StringFilter> optionalActivityType() {
        return Optional.ofNullable(activityType);
    }

    public StringFilter activityType() {
        if (activityType == null) {
            setActivityType(new StringFilter());
        }
        return activityType;
    }

    public void setActivityType(StringFilter activityType) {
        this.activityType = activityType;
    }

    public StringFilter getPerformedBy() {
        return performedBy;
    }

    public Optional<StringFilter> optionalPerformedBy() {
        return Optional.ofNullable(performedBy);
    }

    public StringFilter performedBy() {
        if (performedBy == null) {
            setPerformedBy(new StringFilter());
        }
        return performedBy;
    }

    public void setPerformedBy(StringFilter performedBy) {
        this.performedBy = performedBy;
    }

    public InstantFilter getPerformedAt() {
        return performedAt;
    }

    public Optional<InstantFilter> optionalPerformedAt() {
        return Optional.ofNullable(performedAt);
    }

    public InstantFilter performedAt() {
        if (performedAt == null) {
            setPerformedAt(new InstantFilter());
        }
        return performedAt;
    }

    public void setPerformedAt(InstantFilter performedAt) {
        this.performedAt = performedAt;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ActivityLogCriteria that = (ActivityLogCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(activityType, that.activityType) &&
            Objects.equals(performedBy, that.performedBy) &&
            Objects.equals(performedAt, that.performedAt) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, referenceType, referenceNo, activityType, performedBy, performedAt, createdDate, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ActivityLogCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalActivityType().map(f -> "activityType=" + f + ", ").orElse("") +
            optionalPerformedBy().map(f -> "performedBy=" + f + ", ").orElse("") +
            optionalPerformedAt().map(f -> "performedAt=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
