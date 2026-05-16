package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.BookingStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.AnandKarajBooking} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.AnandKarajBookingResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /anand-karaj-bookings?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AnandKarajBookingCriteria implements Serializable, Criteria {

    /**
     * Class for filtering BookingStatus
     */
    public static class BookingStatusFilter extends Filter<BookingStatus> {

        public BookingStatusFilter() {}

        public BookingStatusFilter(BookingStatusFilter filter) {
            super(filter);
        }

        @Override
        public BookingStatusFilter copy() {
            return new BookingStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter referenceNo;

    private StringFilter externalRefNo;

    private StringFilter title;

    private LocalDateFilter anandKarajDate;

    private ZonedDateTimeFilter startTime;

    private ZonedDateTimeFilter endTime;

    private IntegerFilter durationMinutes;

    private BookingStatusFilter status;

    private StringFilter contactPerson;

    private StringFilter phone;

    private StringFilter email;

    private StringFilter locationText;

    private StringFilter groomName;

    private StringFilter groomFatherName;

    private StringFilter groomMotherName;

    private StringFilter brideName;

    private StringFilter brideFatherName;

    private StringFilter brideMotherName;

    private BigDecimalFilter amount;

    private BigDecimalFilter depositPaid;

    private BigDecimalFilter balanceDue;

    private StringFilter paymentStatus;

    private StringFilter receiptNo;

    private StringFilter sourceChannel;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private InstantFilter lastModifiedDate;

    private StringFilter lastModifiedBy;

    private BooleanFilter archived;

    private LongFilter locationId;

    private LongFilter assignedGranthiId;

    private Boolean distinct;

    public AnandKarajBookingCriteria() {}

    public AnandKarajBookingCriteria(AnandKarajBookingCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.externalRefNo = other.optionalExternalRefNo().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.anandKarajDate = other.optionalAnandKarajDate().map(LocalDateFilter::copy).orElse(null);
        this.startTime = other.optionalStartTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endTime = other.optionalEndTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.durationMinutes = other.optionalDurationMinutes().map(IntegerFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(BookingStatusFilter::copy).orElse(null);
        this.contactPerson = other.optionalContactPerson().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.email = other.optionalEmail().map(StringFilter::copy).orElse(null);
        this.locationText = other.optionalLocationText().map(StringFilter::copy).orElse(null);
        this.groomName = other.optionalGroomName().map(StringFilter::copy).orElse(null);
        this.groomFatherName = other.optionalGroomFatherName().map(StringFilter::copy).orElse(null);
        this.groomMotherName = other.optionalGroomMotherName().map(StringFilter::copy).orElse(null);
        this.brideName = other.optionalBrideName().map(StringFilter::copy).orElse(null);
        this.brideFatherName = other.optionalBrideFatherName().map(StringFilter::copy).orElse(null);
        this.brideMotherName = other.optionalBrideMotherName().map(StringFilter::copy).orElse(null);
        this.amount = other.optionalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.depositPaid = other.optionalDepositPaid().map(BigDecimalFilter::copy).orElse(null);
        this.balanceDue = other.optionalBalanceDue().map(BigDecimalFilter::copy).orElse(null);
        this.paymentStatus = other.optionalPaymentStatus().map(StringFilter::copy).orElse(null);
        this.receiptNo = other.optionalReceiptNo().map(StringFilter::copy).orElse(null);
        this.sourceChannel = other.optionalSourceChannel().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.archived = other.optionalArchived().map(BooleanFilter::copy).orElse(null);
        this.locationId = other.optionalLocationId().map(LongFilter::copy).orElse(null);
        this.assignedGranthiId = other.optionalAssignedGranthiId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AnandKarajBookingCriteria copy() {
        return new AnandKarajBookingCriteria(this);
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

    public StringFilter getExternalRefNo() {
        return externalRefNo;
    }

    public Optional<StringFilter> optionalExternalRefNo() {
        return Optional.ofNullable(externalRefNo);
    }

    public StringFilter externalRefNo() {
        if (externalRefNo == null) {
            setExternalRefNo(new StringFilter());
        }
        return externalRefNo;
    }

    public void setExternalRefNo(StringFilter externalRefNo) {
        this.externalRefNo = externalRefNo;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public LocalDateFilter getAnandKarajDate() {
        return anandKarajDate;
    }

    public Optional<LocalDateFilter> optionalAnandKarajDate() {
        return Optional.ofNullable(anandKarajDate);
    }

    public LocalDateFilter anandKarajDate() {
        if (anandKarajDate == null) {
            setAnandKarajDate(new LocalDateFilter());
        }
        return anandKarajDate;
    }

    public void setAnandKarajDate(LocalDateFilter anandKarajDate) {
        this.anandKarajDate = anandKarajDate;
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

    public IntegerFilter getDurationMinutes() {
        return durationMinutes;
    }

    public Optional<IntegerFilter> optionalDurationMinutes() {
        return Optional.ofNullable(durationMinutes);
    }

    public IntegerFilter durationMinutes() {
        if (durationMinutes == null) {
            setDurationMinutes(new IntegerFilter());
        }
        return durationMinutes;
    }

    public void setDurationMinutes(IntegerFilter durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public BookingStatusFilter getStatus() {
        return status;
    }

    public Optional<BookingStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public BookingStatusFilter status() {
        if (status == null) {
            setStatus(new BookingStatusFilter());
        }
        return status;
    }

    public void setStatus(BookingStatusFilter status) {
        this.status = status;
    }

    public StringFilter getContactPerson() {
        return contactPerson;
    }

    public Optional<StringFilter> optionalContactPerson() {
        return Optional.ofNullable(contactPerson);
    }

    public StringFilter contactPerson() {
        if (contactPerson == null) {
            setContactPerson(new StringFilter());
        }
        return contactPerson;
    }

    public void setContactPerson(StringFilter contactPerson) {
        this.contactPerson = contactPerson;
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

    public StringFilter getGroomName() {
        return groomName;
    }

    public Optional<StringFilter> optionalGroomName() {
        return Optional.ofNullable(groomName);
    }

    public StringFilter groomName() {
        if (groomName == null) {
            setGroomName(new StringFilter());
        }
        return groomName;
    }

    public void setGroomName(StringFilter groomName) {
        this.groomName = groomName;
    }

    public StringFilter getGroomFatherName() {
        return groomFatherName;
    }

    public Optional<StringFilter> optionalGroomFatherName() {
        return Optional.ofNullable(groomFatherName);
    }

    public StringFilter groomFatherName() {
        if (groomFatherName == null) {
            setGroomFatherName(new StringFilter());
        }
        return groomFatherName;
    }

    public void setGroomFatherName(StringFilter groomFatherName) {
        this.groomFatherName = groomFatherName;
    }

    public StringFilter getGroomMotherName() {
        return groomMotherName;
    }

    public Optional<StringFilter> optionalGroomMotherName() {
        return Optional.ofNullable(groomMotherName);
    }

    public StringFilter groomMotherName() {
        if (groomMotherName == null) {
            setGroomMotherName(new StringFilter());
        }
        return groomMotherName;
    }

    public void setGroomMotherName(StringFilter groomMotherName) {
        this.groomMotherName = groomMotherName;
    }

    public StringFilter getBrideName() {
        return brideName;
    }

    public Optional<StringFilter> optionalBrideName() {
        return Optional.ofNullable(brideName);
    }

    public StringFilter brideName() {
        if (brideName == null) {
            setBrideName(new StringFilter());
        }
        return brideName;
    }

    public void setBrideName(StringFilter brideName) {
        this.brideName = brideName;
    }

    public StringFilter getBrideFatherName() {
        return brideFatherName;
    }

    public Optional<StringFilter> optionalBrideFatherName() {
        return Optional.ofNullable(brideFatherName);
    }

    public StringFilter brideFatherName() {
        if (brideFatherName == null) {
            setBrideFatherName(new StringFilter());
        }
        return brideFatherName;
    }

    public void setBrideFatherName(StringFilter brideFatherName) {
        this.brideFatherName = brideFatherName;
    }

    public StringFilter getBrideMotherName() {
        return brideMotherName;
    }

    public Optional<StringFilter> optionalBrideMotherName() {
        return Optional.ofNullable(brideMotherName);
    }

    public StringFilter brideMotherName() {
        if (brideMotherName == null) {
            setBrideMotherName(new StringFilter());
        }
        return brideMotherName;
    }

    public void setBrideMotherName(StringFilter brideMotherName) {
        this.brideMotherName = brideMotherName;
    }

    public BigDecimalFilter getAmount() {
        return amount;
    }

    public Optional<BigDecimalFilter> optionalAmount() {
        return Optional.ofNullable(amount);
    }

    public BigDecimalFilter amount() {
        if (amount == null) {
            setAmount(new BigDecimalFilter());
        }
        return amount;
    }

    public void setAmount(BigDecimalFilter amount) {
        this.amount = amount;
    }

    public BigDecimalFilter getDepositPaid() {
        return depositPaid;
    }

    public Optional<BigDecimalFilter> optionalDepositPaid() {
        return Optional.ofNullable(depositPaid);
    }

    public BigDecimalFilter depositPaid() {
        if (depositPaid == null) {
            setDepositPaid(new BigDecimalFilter());
        }
        return depositPaid;
    }

    public void setDepositPaid(BigDecimalFilter depositPaid) {
        this.depositPaid = depositPaid;
    }

    public BigDecimalFilter getBalanceDue() {
        return balanceDue;
    }

    public Optional<BigDecimalFilter> optionalBalanceDue() {
        return Optional.ofNullable(balanceDue);
    }

    public BigDecimalFilter balanceDue() {
        if (balanceDue == null) {
            setBalanceDue(new BigDecimalFilter());
        }
        return balanceDue;
    }

    public void setBalanceDue(BigDecimalFilter balanceDue) {
        this.balanceDue = balanceDue;
    }

    public StringFilter getPaymentStatus() {
        return paymentStatus;
    }

    public Optional<StringFilter> optionalPaymentStatus() {
        return Optional.ofNullable(paymentStatus);
    }

    public StringFilter paymentStatus() {
        if (paymentStatus == null) {
            setPaymentStatus(new StringFilter());
        }
        return paymentStatus;
    }

    public void setPaymentStatus(StringFilter paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public StringFilter getReceiptNo() {
        return receiptNo;
    }

    public Optional<StringFilter> optionalReceiptNo() {
        return Optional.ofNullable(receiptNo);
    }

    public StringFilter receiptNo() {
        if (receiptNo == null) {
            setReceiptNo(new StringFilter());
        }
        return receiptNo;
    }

    public void setReceiptNo(StringFilter receiptNo) {
        this.receiptNo = receiptNo;
    }

    public StringFilter getSourceChannel() {
        return sourceChannel;
    }

    public Optional<StringFilter> optionalSourceChannel() {
        return Optional.ofNullable(sourceChannel);
    }

    public StringFilter sourceChannel() {
        if (sourceChannel == null) {
            setSourceChannel(new StringFilter());
        }
        return sourceChannel;
    }

    public void setSourceChannel(StringFilter sourceChannel) {
        this.sourceChannel = sourceChannel;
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

    public LongFilter getLocationId() {
        return locationId;
    }

    public Optional<LongFilter> optionalLocationId() {
        return Optional.ofNullable(locationId);
    }

    public LongFilter locationId() {
        if (locationId == null) {
            setLocationId(new LongFilter());
        }
        return locationId;
    }

    public void setLocationId(LongFilter locationId) {
        this.locationId = locationId;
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
        final AnandKarajBookingCriteria that = (AnandKarajBookingCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(externalRefNo, that.externalRefNo) &&
            Objects.equals(title, that.title) &&
            Objects.equals(anandKarajDate, that.anandKarajDate) &&
            Objects.equals(startTime, that.startTime) &&
            Objects.equals(endTime, that.endTime) &&
            Objects.equals(durationMinutes, that.durationMinutes) &&
            Objects.equals(status, that.status) &&
            Objects.equals(contactPerson, that.contactPerson) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(email, that.email) &&
            Objects.equals(locationText, that.locationText) &&
            Objects.equals(groomName, that.groomName) &&
            Objects.equals(groomFatherName, that.groomFatherName) &&
            Objects.equals(groomMotherName, that.groomMotherName) &&
            Objects.equals(brideName, that.brideName) &&
            Objects.equals(brideFatherName, that.brideFatherName) &&
            Objects.equals(brideMotherName, that.brideMotherName) &&
            Objects.equals(amount, that.amount) &&
            Objects.equals(depositPaid, that.depositPaid) &&
            Objects.equals(balanceDue, that.balanceDue) &&
            Objects.equals(paymentStatus, that.paymentStatus) &&
            Objects.equals(receiptNo, that.receiptNo) &&
            Objects.equals(sourceChannel, that.sourceChannel) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(archived, that.archived) &&
            Objects.equals(locationId, that.locationId) &&
            Objects.equals(assignedGranthiId, that.assignedGranthiId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            referenceNo,
            externalRefNo,
            title,
            anandKarajDate,
            startTime,
            endTime,
            durationMinutes,
            status,
            contactPerson,
            phone,
            email,
            locationText,
            groomName,
            groomFatherName,
            groomMotherName,
            brideName,
            brideFatherName,
            brideMotherName,
            amount,
            depositPaid,
            balanceDue,
            paymentStatus,
            receiptNo,
            sourceChannel,
            createdDate,
            createdBy,
            lastModifiedDate,
            lastModifiedBy,
            archived,
            locationId,
            assignedGranthiId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AnandKarajBookingCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalExternalRefNo().map(f -> "externalRefNo=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalAnandKarajDate().map(f -> "anandKarajDate=" + f + ", ").orElse("") +
            optionalStartTime().map(f -> "startTime=" + f + ", ").orElse("") +
            optionalEndTime().map(f -> "endTime=" + f + ", ").orElse("") +
            optionalDurationMinutes().map(f -> "durationMinutes=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalContactPerson().map(f -> "contactPerson=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalEmail().map(f -> "email=" + f + ", ").orElse("") +
            optionalLocationText().map(f -> "locationText=" + f + ", ").orElse("") +
            optionalGroomName().map(f -> "groomName=" + f + ", ").orElse("") +
            optionalGroomFatherName().map(f -> "groomFatherName=" + f + ", ").orElse("") +
            optionalGroomMotherName().map(f -> "groomMotherName=" + f + ", ").orElse("") +
            optionalBrideName().map(f -> "brideName=" + f + ", ").orElse("") +
            optionalBrideFatherName().map(f -> "brideFatherName=" + f + ", ").orElse("") +
            optionalBrideMotherName().map(f -> "brideMotherName=" + f + ", ").orElse("") +
            optionalAmount().map(f -> "amount=" + f + ", ").orElse("") +
            optionalDepositPaid().map(f -> "depositPaid=" + f + ", ").orElse("") +
            optionalBalanceDue().map(f -> "balanceDue=" + f + ", ").orElse("") +
            optionalPaymentStatus().map(f -> "paymentStatus=" + f + ", ").orElse("") +
            optionalReceiptNo().map(f -> "receiptNo=" + f + ", ").orElse("") +
            optionalSourceChannel().map(f -> "sourceChannel=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalArchived().map(f -> "archived=" + f + ", ").orElse("") +
            optionalLocationId().map(f -> "locationId=" + f + ", ").orElse("") +
            optionalAssignedGranthiId().map(f -> "assignedGranthiId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
