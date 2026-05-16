package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.TaskStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.TaskChecklist} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.TaskChecklistResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /task-checklists?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TaskChecklistCriteria implements Serializable, Criteria {

    /**
     * Class for filtering TaskStatus
     */
    public static class TaskStatusFilter extends Filter<TaskStatus> {

        public TaskStatusFilter() {}

        public TaskStatusFilter(TaskStatusFilter filter) {
            super(filter);
        }

        @Override
        public TaskStatusFilter copy() {
            return new TaskStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private StringFilter taskName;

    private StringFilter taskCategory;

    private LocalDateFilter dueDate;

    private StringFilter dueTime;

    private StringFilter assignedTo;

    private TaskStatusFilter status;

    private InstantFilter completedAt;

    private StringFilter completedBy;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public TaskChecklistCriteria() {}

    public TaskChecklistCriteria(TaskChecklistCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.taskName = other.optionalTaskName().map(StringFilter::copy).orElse(null);
        this.taskCategory = other.optionalTaskCategory().map(StringFilter::copy).orElse(null);
        this.dueDate = other.optionalDueDate().map(LocalDateFilter::copy).orElse(null);
        this.dueTime = other.optionalDueTime().map(StringFilter::copy).orElse(null);
        this.assignedTo = other.optionalAssignedTo().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(TaskStatusFilter::copy).orElse(null);
        this.completedAt = other.optionalCompletedAt().map(InstantFilter::copy).orElse(null);
        this.completedBy = other.optionalCompletedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public TaskChecklistCriteria copy() {
        return new TaskChecklistCriteria(this);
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

    public StringFilter getTaskName() {
        return taskName;
    }

    public Optional<StringFilter> optionalTaskName() {
        return Optional.ofNullable(taskName);
    }

    public StringFilter taskName() {
        if (taskName == null) {
            setTaskName(new StringFilter());
        }
        return taskName;
    }

    public void setTaskName(StringFilter taskName) {
        this.taskName = taskName;
    }

    public StringFilter getTaskCategory() {
        return taskCategory;
    }

    public Optional<StringFilter> optionalTaskCategory() {
        return Optional.ofNullable(taskCategory);
    }

    public StringFilter taskCategory() {
        if (taskCategory == null) {
            setTaskCategory(new StringFilter());
        }
        return taskCategory;
    }

    public void setTaskCategory(StringFilter taskCategory) {
        this.taskCategory = taskCategory;
    }

    public LocalDateFilter getDueDate() {
        return dueDate;
    }

    public Optional<LocalDateFilter> optionalDueDate() {
        return Optional.ofNullable(dueDate);
    }

    public LocalDateFilter dueDate() {
        if (dueDate == null) {
            setDueDate(new LocalDateFilter());
        }
        return dueDate;
    }

    public void setDueDate(LocalDateFilter dueDate) {
        this.dueDate = dueDate;
    }

    public StringFilter getDueTime() {
        return dueTime;
    }

    public Optional<StringFilter> optionalDueTime() {
        return Optional.ofNullable(dueTime);
    }

    public StringFilter dueTime() {
        if (dueTime == null) {
            setDueTime(new StringFilter());
        }
        return dueTime;
    }

    public void setDueTime(StringFilter dueTime) {
        this.dueTime = dueTime;
    }

    public StringFilter getAssignedTo() {
        return assignedTo;
    }

    public Optional<StringFilter> optionalAssignedTo() {
        return Optional.ofNullable(assignedTo);
    }

    public StringFilter assignedTo() {
        if (assignedTo == null) {
            setAssignedTo(new StringFilter());
        }
        return assignedTo;
    }

    public void setAssignedTo(StringFilter assignedTo) {
        this.assignedTo = assignedTo;
    }

    public TaskStatusFilter getStatus() {
        return status;
    }

    public Optional<TaskStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public TaskStatusFilter status() {
        if (status == null) {
            setStatus(new TaskStatusFilter());
        }
        return status;
    }

    public void setStatus(TaskStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getCompletedAt() {
        return completedAt;
    }

    public Optional<InstantFilter> optionalCompletedAt() {
        return Optional.ofNullable(completedAt);
    }

    public InstantFilter completedAt() {
        if (completedAt == null) {
            setCompletedAt(new InstantFilter());
        }
        return completedAt;
    }

    public void setCompletedAt(InstantFilter completedAt) {
        this.completedAt = completedAt;
    }

    public StringFilter getCompletedBy() {
        return completedBy;
    }

    public Optional<StringFilter> optionalCompletedBy() {
        return Optional.ofNullable(completedBy);
    }

    public StringFilter completedBy() {
        if (completedBy == null) {
            setCompletedBy(new StringFilter());
        }
        return completedBy;
    }

    public void setCompletedBy(StringFilter completedBy) {
        this.completedBy = completedBy;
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
        final TaskChecklistCriteria that = (TaskChecklistCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(taskName, that.taskName) &&
            Objects.equals(taskCategory, that.taskCategory) &&
            Objects.equals(dueDate, that.dueDate) &&
            Objects.equals(dueTime, that.dueTime) &&
            Objects.equals(assignedTo, that.assignedTo) &&
            Objects.equals(status, that.status) &&
            Objects.equals(completedAt, that.completedAt) &&
            Objects.equals(completedBy, that.completedBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            referenceType,
            referenceNo,
            taskName,
            taskCategory,
            dueDate,
            dueTime,
            assignedTo,
            status,
            completedAt,
            completedBy,
            createdDate,
            createdBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TaskChecklistCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalTaskName().map(f -> "taskName=" + f + ", ").orElse("") +
            optionalTaskCategory().map(f -> "taskCategory=" + f + ", ").orElse("") +
            optionalDueDate().map(f -> "dueDate=" + f + ", ").orElse("") +
            optionalDueTime().map(f -> "dueTime=" + f + ", ").orElse("") +
            optionalAssignedTo().map(f -> "assignedTo=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCompletedAt().map(f -> "completedAt=" + f + ", ").orElse("") +
            optionalCompletedBy().map(f -> "completedBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
