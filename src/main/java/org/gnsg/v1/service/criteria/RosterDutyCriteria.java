package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.DutyStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.RosterDuty} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.RosterDutyResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /roster-duties?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RosterDutyCriteria implements Serializable, Criteria {

    /**
     * Class for filtering BookingCategory
     */
    public static class BookingCategoryFilter extends Filter<BookingCategory> {

        public BookingCategoryFilter() {}

        public BookingCategoryFilter(BookingCategoryFilter filter) {
            super(filter);
        }

        @Override
        public BookingCategoryFilter copy() {
            return new BookingCategoryFilter(this);
        }
    }

    /**
     * Class for filtering DutyStatus
     */
    public static class DutyStatusFilter extends Filter<DutyStatus> {

        public DutyStatusFilter() {}

        public DutyStatusFilter(DutyStatusFilter filter) {
            super(filter);
        }

        @Override
        public DutyStatusFilter copy() {
            return new DutyStatusFilter(this);
        }
    }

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

    private LocalDateFilter dutyDate;

    private ZonedDateTimeFilter startTime;

    private ZonedDateTimeFilter endTime;

    private StringFilter dutyName;

    private BookingCategoryFilter dutyCategory;

    private StringFilter locationText;

    private DutyStatusFilter status;

    private AttendanceStatusFilter attendanceStatus;

    private InstantFilter assignedAt;

    private InstantFilter respondedAt;

    private StringFilter declineReason;

    private BigDecimalFilter rateAmount;

    private BigDecimalFilter calculatedAmount;

    private BooleanFilter paymentEligible;

    private BooleanFilter paymentGenerated;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private InstantFilter lastModifiedDate;

    private StringFilter lastModifiedBy;

    private BooleanFilter archived;

    private LongFilter assignedGranthiId;

    private LongFilter bookingId;

    private LongFilter anandKarajBookingId;

    private Boolean distinct;

    public RosterDutyCriteria() {}

    public RosterDutyCriteria(RosterDutyCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.dutyDate = other.optionalDutyDate().map(LocalDateFilter::copy).orElse(null);
        this.startTime = other.optionalStartTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endTime = other.optionalEndTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.dutyName = other.optionalDutyName().map(StringFilter::copy).orElse(null);
        this.dutyCategory = other.optionalDutyCategory().map(BookingCategoryFilter::copy).orElse(null);
        this.locationText = other.optionalLocationText().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(DutyStatusFilter::copy).orElse(null);
        this.attendanceStatus = other.optionalAttendanceStatus().map(AttendanceStatusFilter::copy).orElse(null);
        this.assignedAt = other.optionalAssignedAt().map(InstantFilter::copy).orElse(null);
        this.respondedAt = other.optionalRespondedAt().map(InstantFilter::copy).orElse(null);
        this.declineReason = other.optionalDeclineReason().map(StringFilter::copy).orElse(null);
        this.rateAmount = other.optionalRateAmount().map(BigDecimalFilter::copy).orElse(null);
        this.calculatedAmount = other.optionalCalculatedAmount().map(BigDecimalFilter::copy).orElse(null);
        this.paymentEligible = other.optionalPaymentEligible().map(BooleanFilter::copy).orElse(null);
        this.paymentGenerated = other.optionalPaymentGenerated().map(BooleanFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.archived = other.optionalArchived().map(BooleanFilter::copy).orElse(null);
        this.assignedGranthiId = other.optionalAssignedGranthiId().map(LongFilter::copy).orElse(null);
        this.bookingId = other.optionalBookingId().map(LongFilter::copy).orElse(null);
        this.anandKarajBookingId = other.optionalAnandKarajBookingId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public RosterDutyCriteria copy() {
        return new RosterDutyCriteria(this);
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

    public BookingCategoryFilter getDutyCategory() {
        return dutyCategory;
    }

    public Optional<BookingCategoryFilter> optionalDutyCategory() {
        return Optional.ofNullable(dutyCategory);
    }

    public BookingCategoryFilter dutyCategory() {
        if (dutyCategory == null) {
            setDutyCategory(new BookingCategoryFilter());
        }
        return dutyCategory;
    }

    public void setDutyCategory(BookingCategoryFilter dutyCategory) {
        this.dutyCategory = dutyCategory;
    }

    public StringFilter getLocationText() {
        return locationText;
    }

    public Optional<StringFilter> optionalLocationText() {
        return Optional.ofNullable(locationText);
    }

    public StringFilter locationText() {
        if (locationText == null) {
            setLocationText(new StringFilter());
        }
        return locationText;
    }

    public void setLocationText(StringFilter locationText) {
        this.locationText = locationText;
    }

    public DutyStatusFilter getStatus() {
        return status;
    }

    public Optional<DutyStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public DutyStatusFilter status() {
        if (status == null) {
            setStatus(new DutyStatusFilter());
        }
        return status;
    }

    public void setStatus(DutyStatusFilter status) {
        this.status = status;
    }

    public AttendanceStatusFilter getAttendanceStatus() {
        return attendanceStatus;
    }

    public Optional<AttendanceStatusFilter> optionalAttendanceStatus() {
        return Optional.ofNullable(attendanceStatus);
    }

    public AttendanceStatusFilter attendanceStatus() {
        if (attendanceStatus == null) {
            setAttendanceStatus(new AttendanceStatusFilter());
        }
        return attendanceStatus;
    }

    public void setAttendanceStatus(AttendanceStatusFilter attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    public InstantFilter getAssignedAt() {
        return assignedAt;
    }

    public Optional<InstantFilter> optionalAssignedAt() {
        return Optional.ofNullable(assignedAt);
    }

    public InstantFilter assignedAt() {
        if (assignedAt == null) {
            setAssignedAt(new InstantFilter());
        }
        return assignedAt;
    }

    public void setAssignedAt(InstantFilter assignedAt) {
        this.assignedAt = assignedAt;
    }

    public InstantFilter getRespondedAt() {
        return respondedAt;
    }

    public Optional<InstantFilter> optionalRespondedAt() {
        return Optional.ofNullable(respondedAt);
    }

    public InstantFilter respondedAt() {
        if (respondedAt == null) {
            setRespondedAt(new InstantFilter());
        }
        return respondedAt;
    }

    public void setRespondedAt(InstantFilter respondedAt) {
        this.respondedAt = respondedAt;
    }

    public StringFilter getDeclineReason() {
        return declineReason;
    }

    public Optional<StringFilter> optionalDeclineReason() {
        return Optional.ofNullable(declineReason);
    }

    public StringFilter declineReason() {
        if (declineReason == null) {
            setDeclineReason(new StringFilter());
        }
        return declineReason;
    }

    public void setDeclineReason(StringFilter declineReason) {
        this.declineReason = declineReason;
    }

    public BigDecimalFilter getRateAmount() {
        return rateAmount;
    }

    public Optional<BigDecimalFilter> optionalRateAmount() {
        return Optional.ofNullable(rateAmount);
    }

    public BigDecimalFilter rateAmount() {
        if (rateAmount == null) {
            setRateAmount(new BigDecimalFilter());
        }
        return rateAmount;
    }

    public void setRateAmount(BigDecimalFilter rateAmount) {
        this.rateAmount = rateAmount;
    }

    public BigDecimalFilter getCalculatedAmount() {
        return calculatedAmount;
    }

    public Optional<BigDecimalFilter> optionalCalculatedAmount() {
        return Optional.ofNullable(calculatedAmount);
    }

    public BigDecimalFilter calculatedAmount() {
        if (calculatedAmount == null) {
            setCalculatedAmount(new BigDecimalFilter());
        }
        return calculatedAmount;
    }

    public void setCalculatedAmount(BigDecimalFilter calculatedAmount) {
        this.calculatedAmount = calculatedAmount;
    }

    public BooleanFilter getPaymentEligible() {
        return paymentEligible;
    }

    public Optional<BooleanFilter> optionalPaymentEligible() {
        return Optional.ofNullable(paymentEligible);
    }

    public BooleanFilter paymentEligible() {
        if (paymentEligible == null) {
            setPaymentEligible(new BooleanFilter());
        }
        return paymentEligible;
    }

    public void setPaymentEligible(BooleanFilter paymentEligible) {
        this.paymentEligible = paymentEligible;
    }

    public BooleanFilter getPaymentGenerated() {
        return paymentGenerated;
    }

    public Optional<BooleanFilter> optionalPaymentGenerated() {
        return Optional.ofNullable(paymentGenerated);
    }

    public BooleanFilter paymentGenerated() {
        if (paymentGenerated == null) {
            setPaymentGenerated(new BooleanFilter());
        }
        return paymentGenerated;
    }

    public void setPaymentGenerated(BooleanFilter paymentGenerated) {
        this.paymentGenerated = paymentGenerated;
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

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public BooleanFilter getArchived() {
        return archived;
    }

    public Optional<BooleanFilter> optionalArchived() {
        return Optional.ofNullable(archived);
    }

    public BooleanFilter archived() {
        if (archived == null) {
            setArchived(new BooleanFilter());
        }
        return archived;
    }

    public void setArchived(BooleanFilter archived) {
        this.archived = archived;
    }

    public LongFilter getAssignedGranthiId() {
        return assignedGranthiId;
    }

    public Optional<LongFilter> optionalAssignedGranthiId() {
        return Optional.ofNullable(assignedGranthiId);
    }

    public LongFilter assignedGranthiId() {
        if (assignedGranthiId == null) {
            setAssignedGranthiId(new LongFilter());
        }
        return assignedGranthiId;
    }

    public void setAssignedGranthiId(LongFilter assignedGranthiId) {
        this.assignedGranthiId = assignedGranthiId;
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
        final RosterDutyCriteria that = (RosterDutyCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(dutyDate, that.dutyDate) &&
            Objects.equals(startTime, that.startTime) &&
            Objects.equals(endTime, that.endTime) &&
            Objects.equals(dutyName, that.dutyName) &&
            Objects.equals(dutyCategory, that.dutyCategory) &&
            Objects.equals(locationText, that.locationText) &&
            Objects.equals(status, that.status) &&
            Objects.equals(attendanceStatus, that.attendanceStatus) &&
            Objects.equals(assignedAt, that.assignedAt) &&
            Objects.equals(respondedAt, that.respondedAt) &&
            Objects.equals(declineReason, that.declineReason) &&
            Objects.equals(rateAmount, that.rateAmount) &&
            Objects.equals(calculatedAmount, that.calculatedAmount) &&
            Objects.equals(paymentEligible, that.paymentEligible) &&
            Objects.equals(paymentGenerated, that.paymentGenerated) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(archived, that.archived) &&
            Objects.equals(assignedGranthiId, that.assignedGranthiId) &&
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
            dutyName,
            dutyCategory,
            locationText,
            status,
            attendanceStatus,
            assignedAt,
            respondedAt,
            declineReason,
            rateAmount,
            calculatedAmount,
            paymentEligible,
            paymentGenerated,
            createdDate,
            createdBy,
            lastModifiedDate,
            lastModifiedBy,
            archived,
            assignedGranthiId,
            bookingId,
            anandKarajBookingId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RosterDutyCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDutyDate().map(f -> "dutyDate=" + f + ", ").orElse("") +
            optionalStartTime().map(f -> "startTime=" + f + ", ").orElse("") +
            optionalEndTime().map(f -> "endTime=" + f + ", ").orElse("") +
            optionalDutyName().map(f -> "dutyName=" + f + ", ").orElse("") +
            optionalDutyCategory().map(f -> "dutyCategory=" + f + ", ").orElse("") +
            optionalLocationText().map(f -> "locationText=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalAttendanceStatus().map(f -> "attendanceStatus=" + f + ", ").orElse("") +
            optionalAssignedAt().map(f -> "assignedAt=" + f + ", ").orElse("") +
            optionalRespondedAt().map(f -> "respondedAt=" + f + ", ").orElse("") +
            optionalDeclineReason().map(f -> "declineReason=" + f + ", ").orElse("") +
            optionalRateAmount().map(f -> "rateAmount=" + f + ", ").orElse("") +
            optionalCalculatedAmount().map(f -> "calculatedAmount=" + f + ", ").orElse("") +
            optionalPaymentEligible().map(f -> "paymentEligible=" + f + ", ").orElse("") +
            optionalPaymentGenerated().map(f -> "paymentGenerated=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalArchived().map(f -> "archived=" + f + ", ").orElse("") +
            optionalAssignedGranthiId().map(f -> "assignedGranthiId=" + f + ", ").orElse("") +
            optionalBookingId().map(f -> "bookingId=" + f + ", ").orElse("") +
            optionalAnandKarajBookingId().map(f -> "anandKarajBookingId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
