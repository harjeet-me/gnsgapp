package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.PalkiDispatchStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.PalkiDispatch} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PalkiDispatchDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 80)
    private String dispatchNo;

    @NotNull
    private LocalDate dispatchDate;

    private ZonedDateTime pickupTime;

    private ZonedDateTime returnTime;

    @NotNull
    private PalkiDispatchStatus status;

    @Size(max = 150)
    private String requesterName;

    @Size(max = 30)
    private String phone;

    @Lob
    private String address;

    @Size(max = 80)
    private String transportType;

    @Size(max = 80)
    private String vehicleNo;

    @Size(max = 150)
    private String driverName;

    @Size(max = 30)
    private String driverPhone;

    @Size(max = 100)
    private String dispatchedBy;

    @Size(max = 100)
    private String receivedBy;

    @Size(max = 100)
    private String returnedReceivedBy;

    @Min(value = 0)
    private Integer rumaleCount;

    @Lob
    private String palkiItems;

    @Lob
    private String dispatchCondition;

    @Lob
    private String returnCondition;

    @DecimalMin(value = "0")
    private BigDecimal securityDeposit;

    @DecimalMin(value = "0")
    private BigDecimal damageCharge;

    @Lob
    private String notes;

    @Lob
    private String extraData;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    private BookingDTO booking;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDispatchNo() {
        return dispatchNo;
    }

    public void setDispatchNo(String dispatchNo) {
        this.dispatchNo = dispatchNo;
    }

    public LocalDate getDispatchDate() {
        return dispatchDate;
    }

    public void setDispatchDate(LocalDate dispatchDate) {
        this.dispatchDate = dispatchDate;
    }

    public ZonedDateTime getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(ZonedDateTime pickupTime) {
        this.pickupTime = pickupTime;
    }

    public ZonedDateTime getReturnTime() {
        return returnTime;
    }

    public void setReturnTime(ZonedDateTime returnTime) {
        this.returnTime = returnTime;
    }

    public PalkiDispatchStatus getStatus() {
        return status;
    }

    public void setStatus(PalkiDispatchStatus status) {
        this.status = status;
    }

    public String getRequesterName() {
        return requesterName;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTransportType() {
        return transportType;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverPhone() {
        return driverPhone;
    }

    public void setDriverPhone(String driverPhone) {
        this.driverPhone = driverPhone;
    }

    public String getDispatchedBy() {
        return dispatchedBy;
    }

    public void setDispatchedBy(String dispatchedBy) {
        this.dispatchedBy = dispatchedBy;
    }

    public String getReceivedBy() {
        return receivedBy;
    }

    public void setReceivedBy(String receivedBy) {
        this.receivedBy = receivedBy;
    }

    public String getReturnedReceivedBy() {
        return returnedReceivedBy;
    }

    public void setReturnedReceivedBy(String returnedReceivedBy) {
        this.returnedReceivedBy = returnedReceivedBy;
    }

    public Integer getRumaleCount() {
        return rumaleCount;
    }

    public void setRumaleCount(Integer rumaleCount) {
        this.rumaleCount = rumaleCount;
    }

    public String getPalkiItems() {
        return palkiItems;
    }

    public void setPalkiItems(String palkiItems) {
        this.palkiItems = palkiItems;
    }

    public String getDispatchCondition() {
        return dispatchCondition;
    }

    public void setDispatchCondition(String dispatchCondition) {
        this.dispatchCondition = dispatchCondition;
    }

    public String getReturnCondition() {
        return returnCondition;
    }

    public void setReturnCondition(String returnCondition) {
        this.returnCondition = returnCondition;
    }

    public BigDecimal getSecurityDeposit() {
        return securityDeposit;
    }

    public void setSecurityDeposit(BigDecimal securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public BigDecimal getDamageCharge() {
        return damageCharge;
    }

    public void setDamageCharge(BigDecimal damageCharge) {
        this.damageCharge = damageCharge;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getExtraData() {
        return extraData;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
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

    public BookingDTO getBooking() {
        return booking;
    }

    public void setBooking(BookingDTO booking) {
        this.booking = booking;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PalkiDispatchDTO)) {
            return false;
        }

        PalkiDispatchDTO palkiDispatchDTO = (PalkiDispatchDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, palkiDispatchDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PalkiDispatchDTO{" +
            "id=" + getId() +
            ", dispatchNo='" + getDispatchNo() + "'" +
            ", dispatchDate='" + getDispatchDate() + "'" +
            ", pickupTime='" + getPickupTime() + "'" +
            ", returnTime='" + getReturnTime() + "'" +
            ", status='" + getStatus() + "'" +
            ", requesterName='" + getRequesterName() + "'" +
            ", phone='" + getPhone() + "'" +
            ", address='" + getAddress() + "'" +
            ", transportType='" + getTransportType() + "'" +
            ", vehicleNo='" + getVehicleNo() + "'" +
            ", driverName='" + getDriverName() + "'" +
            ", driverPhone='" + getDriverPhone() + "'" +
            ", dispatchedBy='" + getDispatchedBy() + "'" +
            ", receivedBy='" + getReceivedBy() + "'" +
            ", returnedReceivedBy='" + getReturnedReceivedBy() + "'" +
            ", rumaleCount=" + getRumaleCount() +
            ", palkiItems='" + getPalkiItems() + "'" +
            ", dispatchCondition='" + getDispatchCondition() + "'" +
            ", returnCondition='" + getReturnCondition() + "'" +
            ", securityDeposit=" + getSecurityDeposit() +
            ", damageCharge=" + getDamageCharge() +
            ", notes='" + getNotes() + "'" +
            ", extraData='" + getExtraData() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", booking=" + getBooking() +
            "}";
    }
}
