package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.PalkiDispatchStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.PalkiDispatch} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.PalkiDispatchResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /palki-dispatches?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PalkiDispatchCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PalkiDispatchStatus
     */
    public static class PalkiDispatchStatusFilter extends Filter<PalkiDispatchStatus> {

        public PalkiDispatchStatusFilter() {}

        public PalkiDispatchStatusFilter(PalkiDispatchStatusFilter filter) {
            super(filter);
        }

        @Override
        public PalkiDispatchStatusFilter copy() {
            return new PalkiDispatchStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter dispatchNo;

    private LocalDateFilter dispatchDate;

    private ZonedDateTimeFilter pickupTime;

    private ZonedDateTimeFilter returnTime;

    private PalkiDispatchStatusFilter status;

    private StringFilter requesterName;

    private StringFilter phone;

    private StringFilter transportType;

    private StringFilter vehicleNo;

    private StringFilter driverName;

    private StringFilter driverPhone;

    private StringFilter dispatchedBy;

    private StringFilter receivedBy;

    private StringFilter returnedReceivedBy;

    private IntegerFilter rumaleCount;

    private BigDecimalFilter securityDeposit;

    private BigDecimalFilter damageCharge;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private LongFilter bookingId;

    private Boolean distinct;

    public PalkiDispatchCriteria() {}

    public PalkiDispatchCriteria(PalkiDispatchCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.dispatchNo = other.optionalDispatchNo().map(StringFilter::copy).orElse(null);
        this.dispatchDate = other.optionalDispatchDate().map(LocalDateFilter::copy).orElse(null);
        this.pickupTime = other.optionalPickupTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.returnTime = other.optionalReturnTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(PalkiDispatchStatusFilter::copy).orElse(null);
        this.requesterName = other.optionalRequesterName().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.transportType = other.optionalTransportType().map(StringFilter::copy).orElse(null);
        this.vehicleNo = other.optionalVehicleNo().map(StringFilter::copy).orElse(null);
        this.driverName = other.optionalDriverName().map(StringFilter::copy).orElse(null);
        this.driverPhone = other.optionalDriverPhone().map(StringFilter::copy).orElse(null);
        this.dispatchedBy = other.optionalDispatchedBy().map(StringFilter::copy).orElse(null);
        this.receivedBy = other.optionalReceivedBy().map(StringFilter::copy).orElse(null);
        this.returnedReceivedBy = other.optionalReturnedReceivedBy().map(StringFilter::copy).orElse(null);
        this.rumaleCount = other.optionalRumaleCount().map(IntegerFilter::copy).orElse(null);
        this.securityDeposit = other.optionalSecurityDeposit().map(BigDecimalFilter::copy).orElse(null);
        this.damageCharge = other.optionalDamageCharge().map(BigDecimalFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.bookingId = other.optionalBookingId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PalkiDispatchCriteria copy() {
        return new PalkiDispatchCriteria(this);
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

    public StringFilter getDispatchNo() {
        return dispatchNo;
    }

    public Optional<StringFilter> optionalDispatchNo() {
        return Optional.ofNullable(dispatchNo);
    }

    public StringFilter dispatchNo() {
        if (dispatchNo == null) {
            setDispatchNo(new StringFilter());
        }
        return dispatchNo;
    }

    public void setDispatchNo(StringFilter dispatchNo) {
        this.dispatchNo = dispatchNo;
    }

    public LocalDateFilter getDispatchDate() {
        return dispatchDate;
    }

    public Optional<LocalDateFilter> optionalDispatchDate() {
        return Optional.ofNullable(dispatchDate);
    }

    public LocalDateFilter dispatchDate() {
        if (dispatchDate == null) {
            setDispatchDate(new LocalDateFilter());
        }
        return dispatchDate;
    }

    public void setDispatchDate(LocalDateFilter dispatchDate) {
        this.dispatchDate = dispatchDate;
    }

    public ZonedDateTimeFilter getPickupTime() {
        return pickupTime;
    }

    public Optional<ZonedDateTimeFilter> optionalPickupTime() {
        return Optional.ofNullable(pickupTime);
    }

    public ZonedDateTimeFilter pickupTime() {
        if (pickupTime == null) {
            setPickupTime(new ZonedDateTimeFilter());
        }
        return pickupTime;
    }

    public void setPickupTime(ZonedDateTimeFilter pickupTime) {
        this.pickupTime = pickupTime;
    }

    public ZonedDateTimeFilter getReturnTime() {
        return returnTime;
    }

    public Optional<ZonedDateTimeFilter> optionalReturnTime() {
        return Optional.ofNullable(returnTime);
    }

    public ZonedDateTimeFilter returnTime() {
        if (returnTime == null) {
            setReturnTime(new ZonedDateTimeFilter());
        }
        return returnTime;
    }

    public void setReturnTime(ZonedDateTimeFilter returnTime) {
        this.returnTime = returnTime;
    }

    public PalkiDispatchStatusFilter getStatus() {
        return status;
    }

    public Optional<PalkiDispatchStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public PalkiDispatchStatusFilter status() {
        if (status == null) {
            setStatus(new PalkiDispatchStatusFilter());
        }
        return status;
    }

    public void setStatus(PalkiDispatchStatusFilter status) {
        this.status = status;
    }

    public StringFilter getRequesterName() {
        return requesterName;
    }

    public Optional<StringFilter> optionalRequesterName() {
        return Optional.ofNullable(requesterName);
    }

    public StringFilter requesterName() {
        if (requesterName == null) {
            setRequesterName(new StringFilter());
        }
        return requesterName;
    }

    public void setRequesterName(StringFilter requesterName) {
        this.requesterName = requesterName;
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

    public StringFilter getTransportType() {
        return transportType;
    }

    public Optional<StringFilter> optionalTransportType() {
        return Optional.ofNullable(transportType);
    }

    public StringFilter transportType() {
        if (transportType == null) {
            setTransportType(new StringFilter());
        }
        return transportType;
    }

    public void setTransportType(StringFilter transportType) {
        this.transportType = transportType;
    }

    public StringFilter getVehicleNo() {
        return vehicleNo;
    }

    public Optional<StringFilter> optionalVehicleNo() {
        return Optional.ofNullable(vehicleNo);
    }

    public StringFilter vehicleNo() {
        if (vehicleNo == null) {
            setVehicleNo(new StringFilter());
        }
        return vehicleNo;
    }

    public void setVehicleNo(StringFilter vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public StringFilter getDriverName() {
        return driverName;
    }

    public Optional<StringFilter> optionalDriverName() {
        return Optional.ofNullable(driverName);
    }

    public StringFilter driverName() {
        if (driverName == null) {
            setDriverName(new StringFilter());
        }
        return driverName;
    }

    public void setDriverName(StringFilter driverName) {
        this.driverName = driverName;
    }

    public StringFilter getDriverPhone() {
        return driverPhone;
    }

    public Optional<StringFilter> optionalDriverPhone() {
        return Optional.ofNullable(driverPhone);
    }

    public StringFilter driverPhone() {
        if (driverPhone == null) {
            setDriverPhone(new StringFilter());
        }
        return driverPhone;
    }

    public void setDriverPhone(StringFilter driverPhone) {
        this.driverPhone = driverPhone;
    }

    public StringFilter getDispatchedBy() {
        return dispatchedBy;
    }

    public Optional<StringFilter> optionalDispatchedBy() {
        return Optional.ofNullable(dispatchedBy);
    }

    public StringFilter dispatchedBy() {
        if (dispatchedBy == null) {
            setDispatchedBy(new StringFilter());
        }
        return dispatchedBy;
    }

    public void setDispatchedBy(StringFilter dispatchedBy) {
        this.dispatchedBy = dispatchedBy;
    }

    public StringFilter getReceivedBy() {
        return receivedBy;
    }

    public Optional<StringFilter> optionalReceivedBy() {
        return Optional.ofNullable(receivedBy);
    }

    public StringFilter receivedBy() {
        if (receivedBy == null) {
            setReceivedBy(new StringFilter());
        }
        return receivedBy;
    }

    public void setReceivedBy(StringFilter receivedBy) {
        this.receivedBy = receivedBy;
    }

    public StringFilter getReturnedReceivedBy() {
        return returnedReceivedBy;
    }

    public Optional<StringFilter> optionalReturnedReceivedBy() {
        return Optional.ofNullable(returnedReceivedBy);
    }

    public StringFilter returnedReceivedBy() {
        if (returnedReceivedBy == null) {
            setReturnedReceivedBy(new StringFilter());
        }
        return returnedReceivedBy;
    }

    public void setReturnedReceivedBy(StringFilter returnedReceivedBy) {
        this.returnedReceivedBy = returnedReceivedBy;
    }

    public IntegerFilter getRumaleCount() {
        return rumaleCount;
    }

    public Optional<IntegerFilter> optionalRumaleCount() {
        return Optional.ofNullable(rumaleCount);
    }

    public IntegerFilter rumaleCount() {
        if (rumaleCount == null) {
            setRumaleCount(new IntegerFilter());
        }
        return rumaleCount;
    }

    public void setRumaleCount(IntegerFilter rumaleCount) {
        this.rumaleCount = rumaleCount;
    }

    public BigDecimalFilter getSecurityDeposit() {
        return securityDeposit;
    }

    public Optional<BigDecimalFilter> optionalSecurityDeposit() {
        return Optional.ofNullable(securityDeposit);
    }

    public BigDecimalFilter securityDeposit() {
        if (securityDeposit == null) {
            setSecurityDeposit(new BigDecimalFilter());
        }
        return securityDeposit;
    }

    public void setSecurityDeposit(BigDecimalFilter securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public BigDecimalFilter getDamageCharge() {
        return damageCharge;
    }

    public Optional<BigDecimalFilter> optionalDamageCharge() {
        return Optional.ofNullable(damageCharge);
    }

    public BigDecimalFilter damageCharge() {
        if (damageCharge == null) {
            setDamageCharge(new BigDecimalFilter());
        }
        return damageCharge;
    }

    public void setDamageCharge(BigDecimalFilter damageCharge) {
        this.damageCharge = damageCharge;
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
        final PalkiDispatchCriteria that = (PalkiDispatchCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(dispatchNo, that.dispatchNo) &&
            Objects.equals(dispatchDate, that.dispatchDate) &&
            Objects.equals(pickupTime, that.pickupTime) &&
            Objects.equals(returnTime, that.returnTime) &&
            Objects.equals(status, that.status) &&
            Objects.equals(requesterName, that.requesterName) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(transportType, that.transportType) &&
            Objects.equals(vehicleNo, that.vehicleNo) &&
            Objects.equals(driverName, that.driverName) &&
            Objects.equals(driverPhone, that.driverPhone) &&
            Objects.equals(dispatchedBy, that.dispatchedBy) &&
            Objects.equals(receivedBy, that.receivedBy) &&
            Objects.equals(returnedReceivedBy, that.returnedReceivedBy) &&
            Objects.equals(rumaleCount, that.rumaleCount) &&
            Objects.equals(securityDeposit, that.securityDeposit) &&
            Objects.equals(damageCharge, that.damageCharge) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(bookingId, that.bookingId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            dispatchNo,
            dispatchDate,
            pickupTime,
            returnTime,
            status,
            requesterName,
            phone,
            transportType,
            vehicleNo,
            driverName,
            driverPhone,
            dispatchedBy,
            receivedBy,
            returnedReceivedBy,
            rumaleCount,
            securityDeposit,
            damageCharge,
            createdDate,
            createdBy,
            bookingId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PalkiDispatchCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalDispatchNo().map(f -> "dispatchNo=" + f + ", ").orElse("") +
            optionalDispatchDate().map(f -> "dispatchDate=" + f + ", ").orElse("") +
            optionalPickupTime().map(f -> "pickupTime=" + f + ", ").orElse("") +
            optionalReturnTime().map(f -> "returnTime=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalRequesterName().map(f -> "requesterName=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalTransportType().map(f -> "transportType=" + f + ", ").orElse("") +
            optionalVehicleNo().map(f -> "vehicleNo=" + f + ", ").orElse("") +
            optionalDriverName().map(f -> "driverName=" + f + ", ").orElse("") +
            optionalDriverPhone().map(f -> "driverPhone=" + f + ", ").orElse("") +
            optionalDispatchedBy().map(f -> "dispatchedBy=" + f + ", ").orElse("") +
            optionalReceivedBy().map(f -> "receivedBy=" + f + ", ").orElse("") +
            optionalReturnedReceivedBy().map(f -> "returnedReceivedBy=" + f + ", ").orElse("") +
            optionalRumaleCount().map(f -> "rumaleCount=" + f + ", ").orElse("") +
            optionalSecurityDeposit().map(f -> "securityDeposit=" + f + ", ").orElse("") +
            optionalDamageCharge().map(f -> "damageCharge=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalBookingId().map(f -> "bookingId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
