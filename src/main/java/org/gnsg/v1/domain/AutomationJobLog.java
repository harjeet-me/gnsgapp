package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.gnsg.v1.domain.enumeration.AutomationStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AutomationJobLog.
 */
@Entity
@Table(name = "automation_job_log")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AutomationJobLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "job_name", length = 150, nullable = false)
    private String jobName;

    @Size(max = 80)
    @Column(name = "job_type", length = 80)
    private String jobType;

    @Size(max = 80)
    @Column(name = "reference_type", length = 80)
    private String referenceType;

    @Size(max = 80)
    @Column(name = "reference_no", length = 80)
    private String referenceNo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AutomationStatus status;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "finished_at")
    private Instant finishedAt;

    @Min(value = 0)
    @Column(name = "records_processed")
    private Integer recordsProcessed;

    @Min(value = 0)
    @Column(name = "success_count")
    private Integer successCount;

    @Min(value = 0)
    @Column(name = "failure_count")
    private Integer failureCount;

    @Lob
    @Column(name = "error_message")
    private String errorMessage;

    @Lob
    @Column(name = "extra_data")
    private String extraData;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AutomationJobLog id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobName() {
        return this.jobName;
    }

    public AutomationJobLog jobName(String jobName) {
        this.setJobName(jobName);
        return this;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getJobType() {
        return this.jobType;
    }

    public AutomationJobLog jobType(String jobType) {
        this.setJobType(jobType);
        return this;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getReferenceType() {
        return this.referenceType;
    }

    public AutomationJobLog referenceType(String referenceType) {
        this.setReferenceType(referenceType);
        return this;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return this.referenceNo;
    }

    public AutomationJobLog referenceNo(String referenceNo) {
        this.setReferenceNo(referenceNo);
        return this;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public AutomationStatus getStatus() {
        return this.status;
    }

    public AutomationJobLog status(AutomationStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(AutomationStatus status) {
        this.status = status;
    }

    public Instant getStartedAt() {
        return this.startedAt;
    }

    public AutomationJobLog startedAt(Instant startedAt) {
        this.setStartedAt(startedAt);
        return this;
    }

    public void setStartedAt(Instant startedAt) {
        this.startedAt = startedAt;
    }

    public Instant getFinishedAt() {
        return this.finishedAt;
    }

    public AutomationJobLog finishedAt(Instant finishedAt) {
        this.setFinishedAt(finishedAt);
        return this;
    }

    public void setFinishedAt(Instant finishedAt) {
        this.finishedAt = finishedAt;
    }

    public Integer getRecordsProcessed() {
        return this.recordsProcessed;
    }

    public AutomationJobLog recordsProcessed(Integer recordsProcessed) {
        this.setRecordsProcessed(recordsProcessed);
        return this;
    }

    public void setRecordsProcessed(Integer recordsProcessed) {
        this.recordsProcessed = recordsProcessed;
    }

    public Integer getSuccessCount() {
        return this.successCount;
    }

    public AutomationJobLog successCount(Integer successCount) {
        this.setSuccessCount(successCount);
        return this;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public Integer getFailureCount() {
        return this.failureCount;
    }

    public AutomationJobLog failureCount(Integer failureCount) {
        this.setFailureCount(failureCount);
        return this;
    }

    public void setFailureCount(Integer failureCount) {
        this.failureCount = failureCount;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public AutomationJobLog errorMessage(String errorMessage) {
        this.setErrorMessage(errorMessage);
        return this;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public AutomationJobLog extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public AutomationJobLog createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AutomationJobLog createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AutomationJobLog)) {
            return false;
        }
        return getId() != null && getId().equals(((AutomationJobLog) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AutomationJobLog{" +
            "id=" + getId() +
            ", jobName='" + getJobName() + "'" +
            ", jobType='" + getJobType() + "'" +
            ", referenceType='" + getReferenceType() + "'" +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", status='" + getStatus() + "'" +
            ", startedAt='" + getStartedAt() + "'" +
            ", finishedAt='" + getFinishedAt() + "'" +
            ", recordsProcessed=" + getRecordsProcessed() +
            ", successCount=" + getSuccessCount() +
            ", failureCount=" + getFailureCount() +
            ", errorMessage='" + getErrorMessage() + "'" +
            ", extraData='" + getExtraData() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            "}";
    }
}
