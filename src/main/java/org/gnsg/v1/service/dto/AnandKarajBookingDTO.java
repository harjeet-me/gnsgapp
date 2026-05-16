package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.BookingStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.AnandKarajBooking} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AnandKarajBookingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 80)
    private String referenceNo;

    @Size(max = 80)
    private String externalRefNo;

    @NotNull
    @Size(max = 180)
    private String title;

    @NotNull
    private LocalDate anandKarajDate;

    @NotNull
    private ZonedDateTime startTime;

    @NotNull
    private ZonedDateTime endTime;

    @Min(value = 0)
    private Integer durationMinutes;

    @NotNull
    private BookingStatus status;

    @Size(max = 150)
    private String contactPerson;

    @Size(max = 30)
    private String phone;

    @Size(max = 120)
    private String email;

    @Size(max = 255)
    private String locationText;

    @Lob
    private String address;

    @NotNull
    @Size(max = 150)
    private String groomName;

    @Size(max = 150)
    private String groomFatherName;

    @Size(max = 150)
    private String groomMotherName;

    @Lob
    private String groomAddress;

    @NotNull
    @Size(max = 150)
    private String brideName;

    @Size(max = 150)
    private String brideFatherName;

    @Size(max = 150)
    private String brideMotherName;

    @Lob
    private String brideAddress;

    @DecimalMin(value = "0")
    private BigDecimal amount;

    @DecimalMin(value = "0")
    private BigDecimal depositPaid;

    @DecimalMin(value = "0")
    private BigDecimal balanceDue;

    @Size(max = 50)
    private String paymentStatus;

    @Size(max = 80)
    private String receiptNo;

    @Size(max = 80)
    private String sourceChannel;

    @Lob
    private String specialInstructions;

    @Lob
    private String internalNotes;

    @Lob
    private String confirmationText;

    @Lob
    private String extraData;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    private Instant lastModifiedDate;

    @Size(max = 100)
    private String lastModifiedBy;

    private Boolean archived;

    private LocationDTO location;

    private GranthiSinghDTO assignedGranthi;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getExternalRefNo() {
        return externalRefNo;
    }

    public void setExternalRefNo(String externalRefNo) {
        this.externalRefNo = externalRefNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getAnandKarajDate() {
        return anandKarajDate;
    }

    public void setAnandKarajDate(LocalDate anandKarajDate) {
        this.anandKarajDate = anandKarajDate;
    }

    public ZonedDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLocationText() {
        return locationText;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGroomName() {
        return groomName;
    }

    public void setGroomName(String groomName) {
        this.groomName = groomName;
    }

    public String getGroomFatherName() {
        return groomFatherName;
    }

    public void setGroomFatherName(String groomFatherName) {
        this.groomFatherName = groomFatherName;
    }

    public String getGroomMotherName() {
        return groomMotherName;
    }

    public void setGroomMotherName(String groomMotherName) {
        this.groomMotherName = groomMotherName;
    }

    public String getGroomAddress() {
        return groomAddress;
    }

    public void setGroomAddress(String groomAddress) {
        this.groomAddress = groomAddress;
    }

    public String getBrideName() {
        return brideName;
    }

    public void setBrideName(String brideName) {
        this.brideName = brideName;
    }

    public String getBrideFatherName() {
        return brideFatherName;
    }

    public void setBrideFatherName(String brideFatherName) {
        this.brideFatherName = brideFatherName;
    }

    public String getBrideMotherName() {
        return brideMotherName;
    }

    public void setBrideMotherName(String brideMotherName) {
        this.brideMotherName = brideMotherName;
    }

    public String getBrideAddress() {
        return brideAddress;
    }

    public void setBrideAddress(String brideAddress) {
        this.brideAddress = brideAddress;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getDepositPaid() {
        return depositPaid;
    }

    public void setDepositPaid(BigDecimal depositPaid) {
        this.depositPaid = depositPaid;
    }

    public BigDecimal getBalanceDue() {
        return balanceDue;
    }

    public void setBalanceDue(BigDecimal balanceDue) {
        this.balanceDue = balanceDue;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getSourceChannel() {
        return sourceChannel;
    }

    public void setSourceChannel(String sourceChannel) {
        this.sourceChannel = sourceChannel;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }

    public String getInternalNotes() {
        return internalNotes;
    }

    public void setInternalNotes(String internalNotes) {
        this.internalNotes = internalNotes;
    }

    public String getConfirmationText() {
        return confirmationText;
    }

    public void setConfirmationText(String confirmationText) {
        this.confirmationText = confirmationText;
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

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Boolean getArchived() {
        return archived;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public LocationDTO getLocation() {
        return location;
    }

    public void setLocation(LocationDTO location) {
        this.location = location;
    }

    public GranthiSinghDTO getAssignedGranthi() {
        return assignedGranthi;
    }

    public void setAssignedGranthi(GranthiSinghDTO assignedGranthi) {
        this.assignedGranthi = assignedGranthi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AnandKarajBookingDTO)) {
            return false;
        }

        AnandKarajBookingDTO anandKarajBookingDTO = (AnandKarajBookingDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, anandKarajBookingDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AnandKarajBookingDTO{" +
            "id=" + getId() +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", externalRefNo='" + getExternalRefNo() + "'" +
            ", title='" + getTitle() + "'" +
            ", anandKarajDate='" + getAnandKarajDate() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", endTime='" + getEndTime() + "'" +
            ", durationMinutes=" + getDurationMinutes() +
            ", status='" + getStatus() + "'" +
            ", contactPerson='" + getContactPerson() + "'" +
            ", phone='" + getPhone() + "'" +
            ", email='" + getEmail() + "'" +
            ", locationText='" + getLocationText() + "'" +
            ", address='" + getAddress() + "'" +
            ", groomName='" + getGroomName() + "'" +
            ", groomFatherName='" + getGroomFatherName() + "'" +
            ", groomMotherName='" + getGroomMotherName() + "'" +
            ", groomAddress='" + getGroomAddress() + "'" +
            ", brideName='" + getBrideName() + "'" +
            ", brideFatherName='" + getBrideFatherName() + "'" +
            ", brideMotherName='" + getBrideMotherName() + "'" +
            ", brideAddress='" + getBrideAddress() + "'" +
            ", amount=" + getAmount() +
            ", depositPaid=" + getDepositPaid() +
            ", balanceDue=" + getBalanceDue() +
            ", paymentStatus='" + getPaymentStatus() + "'" +
            ", receiptNo='" + getReceiptNo() + "'" +
            ", sourceChannel='" + getSourceChannel() + "'" +
            ", specialInstructions='" + getSpecialInstructions() + "'" +
            ", internalNotes='" + getInternalNotes() + "'" +
            ", confirmationText='" + getConfirmationText() + "'" +
            ", extraData='" + getExtraData() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", archived='" + getArchived() + "'" +
            ", location=" + getLocation() +
            ", assignedGranthi=" + getAssignedGranthi() +
            "}";
    }
}
