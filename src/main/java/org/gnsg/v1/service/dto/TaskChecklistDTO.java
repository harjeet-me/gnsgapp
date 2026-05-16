package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.TaskStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.TaskChecklist} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TaskChecklistDTO implements Serializable {

    private Long id;

    @Size(max = 80)
    private String referenceType;

    @Size(max = 80)
    private String referenceNo;

    @NotNull
    @Size(max = 150)
    private String taskName;

    @Size(max = 100)
    private String taskCategory;

    private LocalDate dueDate;

    @Size(max = 20)
    private String dueTime;

    @Size(max = 150)
    private String assignedTo;

    @NotNull
    private TaskStatus status;

    private Instant completedAt;

    @Size(max = 100)
    private String completedBy;

    @Lob
    private String notes;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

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

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskCategory() {
        return taskCategory;
    }

    public void setTaskCategory(String taskCategory) {
        this.taskCategory = taskCategory;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getDueTime() {
        return dueTime;
    }

    public void setDueTime(String dueTime) {
        this.dueTime = dueTime;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Instant getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(Instant completedAt) {
        this.completedAt = completedAt;
    }

    public String getCompletedBy() {
        return completedBy;
    }

    public void setCompletedBy(String completedBy) {
        this.completedBy = completedBy;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TaskChecklistDTO)) {
            return false;
        }

        TaskChecklistDTO taskChecklistDTO = (TaskChecklistDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, taskChecklistDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TaskChecklistDTO{" +
            "id=" + getId() +
            ", referenceType='" + getReferenceType() + "'" +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", taskName='" + getTaskName() + "'" +
            ", taskCategory='" + getTaskCategory() + "'" +
            ", dueDate='" + getDueDate() + "'" +
            ", dueTime='" + getDueTime() + "'" +
            ", assignedTo='" + getAssignedTo() + "'" +
            ", status='" + getStatus() + "'" +
            ", completedAt='" + getCompletedAt() + "'" +
            ", completedBy='" + getCompletedBy() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            "}";
    }
}
