package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.AutomationStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.AutomationJobLog} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.AutomationJobLogResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /automation-job-logs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AutomationJobLogCriteria implements Serializable, Criteria {

    /**
     * Class for filtering AutomationStatus
     */
    public static class AutomationStatusFilter extends Filter<AutomationStatus> {

        public AutomationStatusFilter() {}

        public AutomationStatusFilter(AutomationStatusFilter filter) {
            super(filter);
        }

        @Override
        public AutomationStatusFilter copy() {
            return new AutomationStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter jobName;

    private StringFilter jobType;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private AutomationStatusFilter status;

    private InstantFilter startedAt;

    private InstantFilter finishedAt;

    private IntegerFilter recordsProcessed;

    private IntegerFilter successCount;

    private IntegerFilter failureCount;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public AutomationJobLogCriteria() {}

    public AutomationJobLogCriteria(AutomationJobLogCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.jobName = other.optionalJobName().map(StringFilter::copy).orElse(null);
        this.jobType = other.optionalJobType().map(StringFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(AutomationStatusFilter::copy).orElse(null);
        this.startedAt = other.optionalStartedAt().map(InstantFilter::copy).orElse(null);
        this.finishedAt = other.optionalFinishedAt().map(InstantFilter::copy).orElse(null);
        this.recordsProcessed = other.optionalRecordsProcessed().map(IntegerFilter::copy).orElse(null);
        this.successCount = other.optionalSuccessCount().map(IntegerFilter::copy).orElse(null);
        this.failureCount = other.optionalFailureCount().map(IntegerFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AutomationJobLogCriteria copy() {
        return new AutomationJobLogCriteria(this);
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

    public StringFilter getJobName() {
        return jobName;
    }

    public Optional<StringFilter> optionalJobName() {
        return Optional.ofNullable(jobName);
    }

    public StringFilter jobName() {
        if (jobName == null) {
            setJobName(new StringFilter());
        }
        return jobName;
    }

    public void setJobName(StringFilter jobName) {
        this.jobName = jobName;
    }

    public StringFilter getJobType() {
        return jobType;
    }

    public Optional<StringFilter> optionalJobType() {
        return Optional.ofNullable(jobType);
    }

    public StringFilter jobType() {
        if (jobType == null) {
            setJobType(new StringFilter());
        }
        return jobType;
    }

    public void setJobType(StringFilter jobType) {
        this.jobType = jobType;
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

    public AutomationStatusFilter getStatus() {
        return status;
    }

    public Optional<AutomationStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public AutomationStatusFilter status() {
        if (status == null) {
            setStatus(new AutomationStatusFilter());
        }
        return status;
    }

    public void setStatus(AutomationStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getStartedAt() {
        return startedAt;
    }

    public Optional<InstantFilter> optionalStartedAt() {
        return Optional.ofNullable(startedAt);
    }

    public InstantFilter startedAt() {
        if (startedAt == null) {
            setStartedAt(new InstantFilter());
        }
        return startedAt;
    }

    public void setStartedAt(InstantFilter startedAt) {
        this.startedAt = startedAt;
    }

    public InstantFilter getFinishedAt() {
        return finishedAt;
    }

    public Optional<InstantFilter> optionalFinishedAt() {
        return Optional.ofNullable(finishedAt);
    }

    public InstantFilter finishedAt() {
        if (finishedAt == null) {
            setFinishedAt(new InstantFilter());
        }
        return finishedAt;
    }

    public void setFinishedAt(InstantFilter finishedAt) {
        this.finishedAt = finishedAt;
    }

    public IntegerFilter getRecordsProcessed() {
        return recordsProcessed;
    }

    public Optional<IntegerFilter> optionalRecordsProcessed() {
        return Optional.ofNullable(recordsProcessed);
    }

    public IntegerFilter recordsProcessed() {
        if (recordsProcessed == null) {
            setRecordsProcessed(new IntegerFilter());
        }
        return recordsProcessed;
    }

    public void setRecordsProcessed(IntegerFilter recordsProcessed) {
        this.recordsProcessed = recordsProcessed;
    }

    public IntegerFilter getSuccessCount() {
        return successCount;
    }

    public Optional<IntegerFilter> optionalSuccessCount() {
        return Optional.ofNullable(successCount);
    }

    public IntegerFilter successCount() {
        if (successCount == null) {
            setSuccessCount(new IntegerFilter());
        }
        return successCount;
    }

    public void setSuccessCount(IntegerFilter successCount) {
        this.successCount = successCount;
    }

    public IntegerFilter getFailureCount() {
        return failureCount;
    }

    public Optional<IntegerFilter> optionalFailureCount() {
        return Optional.ofNullable(failureCount);
    }

    public IntegerFilter failureCount() {
        if (failureCount == null) {
            setFailureCount(new IntegerFilter());
        }
        return failureCount;
    }

    public void setFailureCount(IntegerFilter failureCount) {
        this.failureCount = failureCount;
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

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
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
        final AutomationJobLogCriteria that = (AutomationJobLogCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(jobName, that.jobName) &&
            Objects.equals(jobType, that.jobType) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(status, that.status) &&
            Objects.equals(startedAt, that.startedAt) &&
            Objects.equals(finishedAt, that.finishedAt) &&
            Objects.equals(recordsProcessed, that.recordsProcessed) &&
            Objects.equals(successCount, that.successCount) &&
            Objects.equals(failureCount, that.failureCount) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            jobName,
            jobType,
            referenceType,
            referenceNo,
            status,
            startedAt,
            finishedAt,
            recordsProcessed,
            successCount,
            failureCount,
            createdDate,
            createdBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AutomationJobLogCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalJobName().map(f -> "jobName=" + f + ", ").orElse("") +
            optionalJobType().map(f -> "jobType=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalStartedAt().map(f -> "startedAt=" + f + ", ").orElse("") +
            optionalFinishedAt().map(f -> "finishedAt=" + f + ", ").orElse("") +
            optionalRecordsProcessed().map(f -> "recordsProcessed=" + f + ", ").orElse("") +
            optionalSuccessCount().map(f -> "successCount=" + f + ", ").orElse("") +
            optionalFailureCount().map(f -> "failureCount=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
