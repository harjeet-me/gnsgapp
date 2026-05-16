package org.gnsg.v1.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.gnsg.v1.domain.enumeration.PalkiDispatchStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A PalkiDispatch.
 */
@Entity
@Table(name = "palki_dispatch")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PalkiDispatch implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 80)
    @Column(name = "dispatch_no", length = 80, nullable = false, unique = true)
    private String dispatchNo;

    @NotNull
    @Column(name = "dispatch_date", nullable = false)
    private LocalDate dispatchDate;

    @Column(name = "pickup_time")
    private ZonedDateTime pickupTime;

    @Column(name = "return_time")
    private ZonedDateTime returnTime;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private PalkiDispatchStatus status;

    @Size(max = 150)
    @Column(name = "requester_name", length = 150)
    private String requesterName;

    @Size(max = 30)
    @Column(name = "phone", length = 30)
    private String phone;

    @Lob
    @Column(name = "address")
    private String address;

    @Size(max = 80)
    @Column(name = "transport_type", length = 80)
    private String transportType;

    @Size(max = 80)
    @Column(name = "vehicle_no", length = 80)
    private String vehicleNo;

    @Size(max = 150)
    @Column(name = "driver_name", length = 150)
    private String driverName;

    @Size(max = 30)
    @Column(name = "driver_phone", length = 30)
    private String driverPhone;

    @Size(max = 100)
    @Column(name = "dispatched_by", length = 100)
    private String dispatchedBy;

    @Size(max = 100)
    @Column(name = "received_by", length = 100)
    private String receivedBy;

    @Size(max = 100)
    @Column(name = "returned_received_by", length = 100)
    private String returnedReceivedBy;

    @Min(value = 0)
    @Column(name = "rumale_count")
    private Integer rumaleCount;

    @Lob
    @Column(name = "palki_items")
    private String palkiItems;

    @Lob
    @Column(name = "dispatch_condition")
    private String dispatchCondition;

    @Lob
    @Column(name = "return_condition")
    private String returnCondition;

    @DecimalMin(value = "0")
    @Column(name = "security_deposit", precision = 21, scale = 2)
    private BigDecimal securityDeposit;

    @DecimalMin(value = "0")
    @Column(name = "damage_charge", precision = 21, scale = 2)
    private BigDecimal damageCharge;

    @Lob
    @Column(name = "notes")
    private String notes;

    @Lob
    @Column(name = "extra_data")
    private String extraData;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "programDefinition", "location", "assignedGranthi" }, allowSetters = true)
    private Booking booking;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public PalkiDispatch id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDispatchNo() {
        return this.dispatchNo;
    }

    public PalkiDispatch dispatchNo(String dispatchNo) {
        this.setDispatchNo(dispatchNo);
        return this;
    }

    public void setDispatchNo(String dispatchNo) {
        this.dispatchNo = dispatchNo;
    }

    public LocalDate getDispatchDate() {
        return this.dispatchDate;
    }

    public PalkiDispatch dispatchDate(LocalDate dispatchDate) {
        this.setDispatchDate(dispatchDate);
        return this;
    }

    public void setDispatchDate(LocalDate dispatchDate) {
        this.dispatchDate = dispatchDate;
    }

    public ZonedDateTime getPickupTime() {
        return this.pickupTime;
    }

    public PalkiDispatch pickupTime(ZonedDateTime pickupTime) {
        this.setPickupTime(pickupTime);
        return this;
    }

    public void setPickupTime(ZonedDateTime pickupTime) {
        this.pickupTime = pickupTime;
    }

    public ZonedDateTime getReturnTime() {
        return this.returnTime;
    }

    public PalkiDispatch returnTime(ZonedDateTime returnTime) {
        this.setReturnTime(returnTime);
        return this;
    }

    public void setReturnTime(ZonedDateTime returnTime) {
        this.returnTime = returnTime;
    }

    public PalkiDispatchStatus getStatus() {
        return this.status;
    }

    public PalkiDispatch status(PalkiDispatchStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(PalkiDispatchStatus status) {
        this.status = status;
    }

    public String getRequesterName() {
        return this.requesterName;
    }

    public PalkiDispatch requesterName(String requesterName) {
        this.setRequesterName(requesterName);
        return this;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getPhone() {
        return this.phone;
    }

    public PalkiDispatch phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return this.address;
    }

    public PalkiDispatch address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTransportType() {
        return this.transportType;
    }

    public PalkiDispatch transportType(String transportType) {
        this.setTransportType(transportType);
        return this;
    }

    public void setTransportType(String transportType) {
        this.transportType = transportType;
    }

    public String getVehicleNo() {
        return this.vehicleNo;
    }

    public PalkiDispatch vehicleNo(String vehicleNo) {
        this.setVehicleNo(vehicleNo);
        return this;
    }

    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }

    public String getDriverName() {
        return this.driverName;
    }

    public PalkiDispatch driverName(String driverName) {
        this.setDriverName(driverName);
        return this;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverPhone() {
        return this.driverPhone;
    }

    public PalkiDispatch driverPhone(String driverPhone) {
        this.setDriverPhone(driverPhone);
        return this;
    }

    public void setDriverPhone(String driverPhone) {
        this.driverPhone = driverPhone;
    }

    public String getDispatchedBy() {
        return this.dispatchedBy;
    }

    public PalkiDispatch dispatchedBy(String dispatchedBy) {
        this.setDispatchedBy(dispatchedBy);
        return this;
    }

    public void setDispatchedBy(String dispatchedBy) {
        this.dispatchedBy = dispatchedBy;
    }

    public String getReceivedBy() {
        return this.receivedBy;
    }

    public PalkiDispatch receivedBy(String receivedBy) {
        this.setReceivedBy(receivedBy);
        return this;
    }

    public void setReceivedBy(String receivedBy) {
        this.receivedBy = receivedBy;
    }

    public String getReturnedReceivedBy() {
        return this.returnedReceivedBy;
    }

    public PalkiDispatch returnedReceivedBy(String returnedReceivedBy) {
        this.setReturnedReceivedBy(returnedReceivedBy);
        return this;
    }

    public void setReturnedReceivedBy(String returnedReceivedBy) {
        this.returnedReceivedBy = returnedReceivedBy;
    }

    public Integer getRumaleCount() {
        return this.rumaleCount;
    }

    public PalkiDispatch rumaleCount(Integer rumaleCount) {
        this.setRumaleCount(rumaleCount);
        return this;
    }

    public void setRumaleCount(Integer rumaleCount) {
        this.rumaleCount = rumaleCount;
    }

    public String getPalkiItems() {
        return this.palkiItems;
    }

    public PalkiDispatch palkiItems(String palkiItems) {
        this.setPalkiItems(palkiItems);
        return this;
    }

    public void setPalkiItems(String palkiItems) {
        this.palkiItems = palkiItems;
    }

    public String getDispatchCondition() {
        return this.dispatchCondition;
    }

    public PalkiDispatch dispatchCondition(String dispatchCondition) {
        this.setDispatchCondition(dispatchCondition);
        return this;
    }

    public void setDispatchCondition(String dispatchCondition) {
        this.dispatchCondition = dispatchCondition;
    }

    public String getReturnCondition() {
        return this.returnCondition;
    }

    public PalkiDispatch returnCondition(String returnCondition) {
        this.setReturnCondition(returnCondition);
        return this;
    }

    public void setReturnCondition(String returnCondition) {
        this.returnCondition = returnCondition;
    }

    public BigDecimal getSecurityDeposit() {
        return this.securityDeposit;
    }

    public PalkiDispatch securityDeposit(BigDecimal securityDeposit) {
        this.setSecurityDeposit(securityDeposit);
        return this;
    }

    public void setSecurityDeposit(BigDecimal securityDeposit) {
        this.securityDeposit = securityDeposit;
    }

    public BigDecimal getDamageCharge() {
        return this.damageCharge;
    }

    public PalkiDispatch damageCharge(BigDecimal damageCharge) {
        this.setDamageCharge(damageCharge);
        return this;
    }

    public void setDamageCharge(BigDecimal damageCharge) {
        this.damageCharge = damageCharge;
    }

    public String getNotes() {
        return this.notes;
    }

    public PalkiDispatch notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public PalkiDispatch extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public PalkiDispatch createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public PalkiDispatch createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Booking getBooking() {
        return this.booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public PalkiDispatch booking(Booking booking) {
        this.setBooking(booking);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PalkiDispatch)) {
            return false;
        }
        return getId() != null && getId().equals(((PalkiDispatch) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PalkiDispatch{" +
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
            "}";
    }
}
