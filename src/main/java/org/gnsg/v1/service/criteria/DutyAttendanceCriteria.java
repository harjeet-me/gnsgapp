package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.DutyAttendance} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.DutyAttendanceResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /duty-attendances?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DutyAttendanceCriteria implements Serializable, Criteria {

    /**
     * Class for filtering AttendanceStatus
     */
    public static class AttendanceStatusFilter extends Filter<AttendanceStatus> {

        public AttendanceStatusFilter() {}

        public AttendanceStatusFilter(AttendanceStatusFilter filter) {
            super(filter);
        }

        @Override
        public AttendanceStatusFilter copy() {
            return new AttendanceStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter attendanceDate;

    private InstantFilter checkInTime;

    private InstantFilter checkOutTime;

    private AttendanceStatusFilter status;

    private StringFilter markedBy;

    private StringFilter gpsLocation;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private LongFilter rosterDutyId;

    private LongFilter granthiId;

    private Boolean distinct;

    public DutyAttendanceCriteria() {}

    public DutyAttendanceCriteria(DutyAttendanceCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.attendanceDate = other.optionalAttendanceDate().map(LocalDateFilter::copy).orElse(null);
        this.checkInTime = other.optionalCheckInTime().map(InstantFilter::copy).orElse(null);
        this.checkOutTime = other.optionalCheckOutTime().map(InstantFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(AttendanceStatusFilter::copy).orElse(null);
        this.markedBy = other.optionalMarkedBy().map(StringFilter::copy).orElse(null);
        this.gpsLocation = other.optionalGpsLocation().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.rosterDutyId = other.optionalRosterDutyId().map(LongFilter::copy).orElse(null);
        this.granthiId = other.optionalGranthiId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DutyAttendanceCriteria copy() {
        return new DutyAttendanceCriteria(this);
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

    public LocalDateFilter getAttendanceDate() {
        return attendanceDate;
    }

    public Optional<LocalDateFilter> optionalAttendanceDate() {
        return Optional.ofNullable(attendanceDate);
    }

    public LocalDateFilter attendanceDate() {
        if (attendanceDate == null) {
            setAttendanceDate(new LocalDateFilter());
        }
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDateFilter attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public InstantFilter getCheckInTime() {
        return checkInTime;
    }

    public Optional<InstantFilter> optionalCheckInTime() {
        return Optional.ofNullable(checkInTime);
    }

    public InstantFilter checkInTime() {
        if (checkInTime == null) {
            setCheckInTime(new InstantFilter());
        }
        return checkInTime;
    }

    public void setCheckInTime(InstantFilter checkInTime) {
        this.checkInTime = checkInTime;
    }

    public InstantFilter getCheckOutTime() {
        return checkOutTime;
    }

    public Optional<InstantFilter> optionalCheckOutTime() {
        return Optional.ofNullable(checkOutTime);
    }

    public InstantFilter checkOutTime() {
        if (checkOutTime == null) {
            setCheckOutTime(new InstantFilter());
        }
        return checkOutTime;
    }

    public void setCheckOutTime(InstantFilter checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public AttendanceStatusFilter getStatus() {
        return status;
    }

    public Optional<AttendanceStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public AttendanceStatusFilter status() {
        if (status == null) {
            setStatus(new AttendanceStatusFilter());
        }
        return status;
    }

    public void setStatus(AttendanceStatusFilter status) {
        this.status = status;
    }

    public StringFilter getMarkedBy() {
        return markedBy;
    }

    public Optional<StringFilter> optionalMarkedBy() {
        return Optional.ofNullable(markedBy);
    }

    public StringFilter markedBy() {
        if (markedBy == null) {
            setMarkedBy(new StringFilter());
        }
        return markedBy;
    }

    public void setMarkedBy(StringFilter markedBy) {
        this.markedBy = markedBy;
    }

    public StringFilter getGpsLocation() {
        return gpsLocation;
    }

    public Optional<StringFilter> optionalGpsLocation() {
        return Optional.ofNullable(gpsLocation);
    }

    public StringFilter gpsLocation() {
        if (gpsLocation == null) {
            setGpsLocation(new StringFilter());
        }
        return gpsLocation;
    }

    public void setGpsLocation(StringFilter gpsLocation) {
        this.gpsLocation = gpsLocation;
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

    public LongFilter getRosterDutyId() {
        return rosterDutyId;
    }

    public Optional<LongFilter> optionalRosterDutyId() {
        return Optional.ofNullable(rosterDutyId);
    }

    public LongFilter rosterDutyId() {
        if (rosterDutyId == null) {
            setRosterDutyId(new LongFilter());
        }
        return rosterDutyId;
    }

    public void setRosterDutyId(LongFilter rosterDutyId) {
        this.rosterDutyId = rosterDutyId;
    }

    public LongFilter getGranthiId() {
        return granthiId;
    }

    public Optional<LongFilter> optionalGranthiId() {
        return Optional.ofNullable(granthiId);
    }

    public LongFilter granthiId() {
        if (granthiId == null) {
            setGranthiId(new LongFilter());
        }
        return granthiId;
    }

    public void setGranthiId(LongFilter granthiId) {
        this.granthiId = granthiId;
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
        final DutyAttendanceCriteria that = (DutyAttendanceCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(attendanceDate, that.attendanceDate) &&
            Objects.equals(checkInTime, that.checkInTime) &&
            Objects.equals(checkOutTime, that.checkOutTime) &&
            Objects.equals(status, that.status) &&
            Objects.equals(markedBy, that.markedBy) &&
            Objects.equals(gpsLocation, that.gpsLocation) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(rosterDutyId, that.rosterDutyId) &&
            Objects.equals(granthiId, that.granthiId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            attendanceDate,
            checkInTime,
            checkOutTime,
            status,
            markedBy,
            gpsLocation,
            createdDate,
            createdBy,
            rosterDutyId,
            granthiId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DutyAttendanceCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalAttendanceDate().map(f -> "attendanceDate=" + f + ", ").orElse("") +
            optionalCheckInTime().map(f -> "checkInTime=" + f + ", ").orElse("") +
            optionalCheckOutTime().map(f -> "checkOutTime=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalMarkedBy().map(f -> "markedBy=" + f + ", ").orElse("") +
            optionalGpsLocation().map(f -> "gpsLocation=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalRosterDutyId().map(f -> "rosterDutyId=" + f + ", ").orElse("") +
            optionalGranthiId().map(f -> "granthiId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
