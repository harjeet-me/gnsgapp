package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.VolunteerStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.VolunteerDuty} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.VolunteerDutyResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /volunteer-duties?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VolunteerDutyCriteria implements Serializable, Criteria {

    /**
     * Class for filtering VolunteerStatus
     */
    public static class VolunteerStatusFilter extends Filter<VolunteerStatus> {

        public VolunteerStatusFilter() {}

        public VolunteerStatusFilter(VolunteerStatusFilter filter) {
            super(filter);
        }

        @Override
        public VolunteerStatusFilter copy() {
            return new VolunteerStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private LocalDateFilter dutyDate;

    private ZonedDateTimeFilter startTime;

    private ZonedDateTimeFilter endTime;

    private StringFilter volunteerName;

    private StringFilter phone;

    private StringFilter email;

    private StringFilter dutyName;

    private StringFilter dutyArea;

    private VolunteerStatusFilter status;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private LongFilter bookingId;

    private LongFilter anandKarajBookingId;

    private Boolean distinct;

    public VolunteerDutyCriteria() {}

    public VolunteerDutyCriteria(VolunteerDutyCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.dutyDate = other.optionalDutyDate().map(LocalDateFilter::copy).orElse(null);
        this.startTime = other.optionalStartTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endTime = other.optionalEndTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.volunteerName = other.optionalVolunteerName().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.email = other.optionalEmail().map(StringFilter::copy).orElse(null);
        this.dutyName = other.optionalDutyName().map(StringFilter::copy).orElse(null);
        this.dutyArea = other.optionalDutyArea().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(VolunteerStatusFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.bookingId = other.optionalBookingId().map(LongFilter::copy).orElse(null);
        this.anandKarajBookingId = other.optionalAnandKarajBookingId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public VolunteerDutyCriteria copy() {
        return new VolunteerDutyCriteria(this);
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

    public LocalDateFilter getDutyDate() {
        return dutyDate;
    }

    public Optional<LocalDateFilter> optionalDutyDate() {
        return Optional.ofNullable(dutyDate);
    }

    public LocalDateFilter dutyDate() {
        if (dutyDate == null) {
            setDutyDate(new LocalDateFilter());
        }
        return dutyDate;
    }

    public void setDutyDate(LocalDateFilter dutyDate) {
        this.dutyDate = dutyDate;
    }

    public ZonedDateTimeFilter getStartTime() {
        return startTime;
    }

    public Optional<ZonedDateTimeFilter> optionalStartTime() {
        return Optional.ofNullable(startTime);
    }

    public ZonedDateTimeFilter startTime() {
        if (startTime == null) {
            setStartTime(new ZonedDateTimeFilter());
        }
        return startTime;
    }

    public void setStartTime(ZonedDateTimeFilter startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTimeFilter getEndTime() {
        return endTime;
    }

    public Optional<ZonedDateTimeFilter> optionalEndTime() {
        return Optional.ofNullable(endTime);
    }

    public ZonedDateTimeFilter endTime() {
        if (endTime == null) {
            setEndTime(new ZonedDateTimeFilter());
        }
        return endTime;
    }

    public void setEndTime(ZonedDateTimeFilter endTime) {
        this.endTime = endTime;
    }

    public StringFilter getVolunteerName() {
        return volunteerName;
    }

    public Optional<StringFilter> optionalVolunteerName() {
        return Optional.ofNullable(volunteerName);
    }

    public StringFilter volunteerName() {
        if (volunteerName == null) {
            setVolunteerName(new StringFilter());
        }
        return volunteerName;
    }

    public void setVolunteerName(StringFilter volunteerName) {
        this.volunteerName = volunteerName;
    }

    public StringFilter getPhone() {
        return phone;
    }

    public Optional<StringFilter> optionalPhone() {
        return Optional.ofNullable(phone);
    }

    public StringFilter phone() {
        if (phone == null) {
            setPhone(new StringFilter());
        }
        return phone;
    }

    public void setPhone(StringFilter phone) {
        this.phone = phone;
    }

    public StringFilter getEmail() {
        return email;
    }

    public Optional<StringFilter> optionalEmail() {
        return Optional.ofNullable(email);
    }

    public StringFilter email() {
        if (email == null) {
            setEmail(new StringFilter());
        }
        return email;
    }

    public void setEmail(StringFilter email) {
        this.email = email;
    }

    public StringFilter getDutyName() {
        return dutyName;
    }

    public Optional<StringFilter> optionalDutyName() {
        return Optional.ofNullable(dutyName);
    }

    public StringFilter dutyName() {
        if (dutyName == null) {
            setDutyName(new StringFilter());
        }
        return dutyName;
    }

    public void setDutyName(StringFilter dutyName) {
        this.dutyName = dutyName;
    }

    public StringFilter getDutyArea() {
        return dutyArea;
    }

    public Optional<StringFilter> optionalDutyArea() {
        return Optional.ofNullable(dutyArea);
    }

    public StringFilter dutyArea() {
        if (dutyArea == null) {
            setDutyArea(new StringFilter());
        }
        return dutyArea;
    }

    public void setDutyArea(StringFilter dutyArea) {
        this.dutyArea = dutyArea;
    }

    public VolunteerStatusFilter getStatus() {
        return status;
    }

    public Optional<VolunteerStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public VolunteerStatusFilter status() {
        if (status == null) {
            setStatus(new VolunteerStatusFilter());
        }
        return status;
    }

    public void setStatus(VolunteerStatusFilter status) {
        this.status = status;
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

    public LongFilter getBookingId() {
        return bookingId;
    }

    public Optional<LongFilter> optionalBookingId() {
        return Optional.ofNullable(bookingId);
    }

    public LongFilter bookingId() {
        if (bookingId == null) {
            setBookingId(new LongFilter());
        }
        return bookingId;
    }

    public void setBookingId(LongFilter bookingId) {
        this.bookingId = bookingId;
    }

    public LongFilter getAnandKarajBookingId() {
        return anandKarajBookingId;
    }

    public Optional<LongFilter> optionalAnandKarajBookingId() {
        return Optional.ofNullable(anandKarajBookingId);
    }

    public LongFilter anandKarajBookingId() {
        if (anandKarajBookingId == null) {
            setAnandKarajBookingId(new LongFilter());
        }
        return anandKarajBookingId;
    }

    public void setAnandKarajBookingId(LongFilter anandKarajBookingId) {
        this.anandKarajBookingId = anandKarajBookingId;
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
        final VolunteerDutyCriteria that = (VolunteerDutyCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(dutyDate, that.dutyDate) &&
            Objects.equals(startTime, that.startTime) &&
            Objects.equals(endTime, that.endTime) &&
            Objects.equals(volunteerName, that.volunteerName) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(email, that.email) &&
            Objects.equals(dutyName, that.dutyName) &&
            Objects.equals(dutyArea, that.dutyArea) &&
            Objects.equals(status, that.status) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(bookingId, that.bookingId) &&
            Objects.equals(anandKarajBookingId, that.anandKarajBookingId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            dutyDate,
            startTime,
            endTime,
            volunteerName,
            phone,
            email,
            dutyName,
            dutyArea,
            status,
            createdDate,
            createdBy,
            bookingId,
            anandKarajBookingId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VolunteerDutyCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDutyDate().map(f -> "dutyDate=" + f + ", ").orElse("") +
            optionalStartTime().map(f -> "startTime=" + f + ", ").orElse("") +
            optionalEndTime().map(f -> "endTime=" + f + ", ").orElse("") +
            optionalVolunteerName().map(f -> "volunteerName=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalEmail().map(f -> "email=" + f + ", ").orElse("") +
            optionalDutyName().map(f -> "dutyName=" + f + ", ").orElse("") +
            optionalDutyArea().map(f -> "dutyArea=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalBookingId().map(f -> "bookingId=" + f + ", ").orElse("") +
            optionalAnandKarajBookingId().map(f -> "anandKarajBookingId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
