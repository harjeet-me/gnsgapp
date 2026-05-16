package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.gnsg.v1.domain.enumeration.BookingStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A AnandKarajBooking.
 */
@Entity
@Table(name = "anand_karaj_booking")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AnandKarajBooking implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 80)
    @Column(name = "reference_no", length = 80, nullable = false, unique = true)
    private String referenceNo;

    @Size(max = 80)
    @Column(name = "external_ref_no", length = 80)
    private String externalRefNo;

    @NotNull
    @Size(max = 180)
    @Column(name = "title", length = 180, nullable = false)
    private String title;

    @NotNull
    @Column(name = "anand_karaj_date", nullable = false)
    private LocalDate anandKarajDate;

    @NotNull
    @Column(name = "start_time", nullable = false)
    private ZonedDateTime startTime;

    @NotNull
    @Column(name = "end_time", nullable = false)
    private ZonedDateTime endTime;

    @Min(value = 0)
    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private BookingStatus status;

    @Size(max = 150)
    @Column(name = "contact_person", length = 150)
    private String contactPerson;

    @Size(max = 30)
    @Column(name = "phone", length = 30)
    private String phone;

    @Size(max = 120)
    @Column(name = "email", length = 120)
    private String email;

    @Size(max = 255)
    @Column(name = "location_text", length = 255)
    private String locationText;

    @Lob
    @Column(name = "address")
    private String address;

    @NotNull
    @Size(max = 150)
    @Column(name = "groom_name", length = 150, nullable = false)
    private String groomName;

    @Size(max = 150)
    @Column(name = "groom_father_name", length = 150)
    private String groomFatherName;

    @Size(max = 150)
    @Column(name = "groom_mother_name", length = 150)
    private String groomMotherName;

    @Lob
    @Column(name = "groom_address")
    private String groomAddress;

    @NotNull
    @Size(max = 150)
    @Column(name = "bride_name", length = 150, nullable = false)
    private String brideName;

    @Size(max = 150)
    @Column(name = "bride_father_name", length = 150)
    private String brideFatherName;

    @Size(max = 150)
    @Column(name = "bride_mother_name", length = 150)
    private String brideMotherName;

    @Lob
    @Column(name = "bride_address")
    private String brideAddress;

    @DecimalMin(value = "0")
    @Column(name = "amount", precision = 21, scale = 2)
    private BigDecimal amount;

    @DecimalMin(value = "0")
    @Column(name = "deposit_paid", precision = 21, scale = 2)
    private BigDecimal depositPaid;

    @DecimalMin(value = "0")
    @Column(name = "balance_due", precision = 21, scale = 2)
    private BigDecimal balanceDue;

    @Size(max = 50)
    @Column(name = "payment_status", length = 50)
    private String paymentStatus;

    @Size(max = 80)
    @Column(name = "receipt_no", length = 80)
    private String receiptNo;

    @Size(max = 80)
    @Column(name = "source_channel", length = 80)
    private String sourceChannel;

    @Lob
    @Column(name = "special_instructions")
    private String specialInstructions;

    @Lob
    @Column(name = "internal_notes")
    private String internalNotes;

    @Lob
    @Column(name = "confirmation_text")
    private String confirmationText;

    @Lob
    @Column(name = "extra_data")
    private String extraData;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @Size(max = 100)
    @Column(name = "last_modified_by", length = 100)
    private String lastModifiedBy;

    @Column(name = "archived")
    private Boolean archived;

    @ManyToOne(fetch = FetchType.LAZY)
    private Location location;

    @ManyToOne(fetch = FetchType.LAZY)
    private GranthiSingh assignedGranthi;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AnandKarajBooking id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenceNo() {
        return this.referenceNo;
    }

    public AnandKarajBooking referenceNo(String referenceNo) {
        this.setReferenceNo(referenceNo);
        return this;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getExternalRefNo() {
        return this.externalRefNo;
    }

    public AnandKarajBooking externalRefNo(String externalRefNo) {
        this.setExternalRefNo(externalRefNo);
        return this;
    }

    public void setExternalRefNo(String externalRefNo) {
        this.externalRefNo = externalRefNo;
    }

    public String getTitle() {
        return this.title;
    }

    public AnandKarajBooking title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getAnandKarajDate() {
        return this.anandKarajDate;
    }

    public AnandKarajBooking anandKarajDate(LocalDate anandKarajDate) {
        this.setAnandKarajDate(anandKarajDate);
        return this;
    }

    public void setAnandKarajDate(LocalDate anandKarajDate) {
        this.anandKarajDate = anandKarajDate;
    }

    public ZonedDateTime getStartTime() {
        return this.startTime;
    }

    public AnandKarajBooking startTime(ZonedDateTime startTime) {
        this.setStartTime(startTime);
        return this;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return this.endTime;
    }

    public AnandKarajBooking endTime(ZonedDateTime endTime) {
        this.setEndTime(endTime);
        return this;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }

    public Integer getDurationMinutes() {
        return this.durationMinutes;
    }

    public AnandKarajBooking durationMinutes(Integer durationMinutes) {
        this.setDurationMinutes(durationMinutes);
        return this;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public BookingStatus getStatus() {
        return this.status;
    }

    public AnandKarajBooking status(BookingStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public String getContactPerson() {
        return this.contactPerson;
    }

    public AnandKarajBooking contactPerson(String contactPerson) {
        this.setContactPerson(contactPerson);
        return this;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getPhone() {
        return this.phone;
    }

    public AnandKarajBooking phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return this.email;
    }

    public AnandKarajBooking email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLocationText() {
        return this.locationText;
    }

    public AnandKarajBooking locationText(String locationText) {
        this.setLocationText(locationText);
        return this;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public String getAddress() {
        return this.address;
    }

    public AnandKarajBooking address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getGroomName() {
        return this.groomName;
    }

    public AnandKarajBooking groomName(String groomName) {
        this.setGroomName(groomName);
        return this;
    }

    public void setGroomName(String groomName) {
        this.groomName = groomName;
    }

    public String getGroomFatherName() {
        return this.groomFatherName;
    }

    public AnandKarajBooking groomFatherName(String groomFatherName) {
        this.setGroomFatherName(groomFatherName);
        return this;
    }

    public void setGroomFatherName(String groomFatherName) {
        this.groomFatherName = groomFatherName;
    }

    public String getGroomMotherName() {
        return this.groomMotherName;
    }

    public AnandKarajBooking groomMotherName(String groomMotherName) {
        this.setGroomMotherName(groomMotherName);
        return this;
    }

    public void setGroomMotherName(String groomMotherName) {
        this.groomMotherName = groomMotherName;
    }

    public String getGroomAddress() {
        return this.groomAddress;
    }

    public AnandKarajBooking groomAddress(String groomAddress) {
        this.setGroomAddress(groomAddress);
        return this;
    }

    public void setGroomAddress(String groomAddress) {
        this.groomAddress = groomAddress;
    }

    public String getBrideName() {
        return this.brideName;
    }

    public AnandKarajBooking brideName(String brideName) {
        this.setBrideName(brideName);
        return this;
    }

    public void setBrideName(String brideName) {
        this.brideName = brideName;
    }

    public String getBrideFatherName() {
        return this.brideFatherName;
    }

    public AnandKarajBooking brideFatherName(String brideFatherName) {
        this.setBrideFatherName(brideFatherName);
        return this;
    }

    public void setBrideFatherName(String brideFatherName) {
        this.brideFatherName = brideFatherName;
    }

    public String getBrideMotherName() {
        return this.brideMotherName;
    }

    public AnandKarajBooking brideMotherName(String brideMotherName) {
        this.setBrideMotherName(brideMotherName);
        return this;
    }

    public void setBrideMotherName(String brideMotherName) {
        this.brideMotherName = brideMotherName;
    }

    public String getBrideAddress() {
        return this.brideAddress;
    }

    public AnandKarajBooking brideAddress(String brideAddress) {
        this.setBrideAddress(brideAddress);
        return this;
    }

    public void setBrideAddress(String brideAddress) {
        this.brideAddress = brideAddress;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public AnandKarajBooking amount(BigDecimal amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getDepositPaid() {
        return this.depositPaid;
    }

    public AnandKarajBooking depositPaid(BigDecimal depositPaid) {
        this.setDepositPaid(depositPaid);
        return this;
    }

    public void setDepositPaid(BigDecimal depositPaid) {
        this.depositPaid = depositPaid;
    }

    public BigDecimal getBalanceDue() {
        return this.balanceDue;
    }

    public AnandKarajBooking balanceDue(BigDecimal balanceDue) {
        this.setBalanceDue(balanceDue);
        return this;
    }

    public void setBalanceDue(BigDecimal balanceDue) {
        this.balanceDue = balanceDue;
    }

    public String getPaymentStatus() {
        return this.paymentStatus;
    }

    public AnandKarajBooking paymentStatus(String paymentStatus) {
        this.setPaymentStatus(paymentStatus);
        return this;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getReceiptNo() {
        return this.receiptNo;
    }

    public AnandKarajBooking receiptNo(String receiptNo) {
        this.setReceiptNo(receiptNo);
        return this;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getSourceChannel() {
        return this.sourceChannel;
    }

    public AnandKarajBooking sourceChannel(String sourceChannel) {
        this.setSourceChannel(sourceChannel);
        return this;
    }

    public void setSourceChannel(String sourceChannel) {
        this.sourceChannel = sourceChannel;
    }

    public String getSpecialInstructions() {
        return this.specialInstructions;
    }

    public AnandKarajBooking specialInstructions(String specialInstructions) {
        this.setSpecialInstructions(specialInstructions);
        return this;
    }

    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }

    public String getInternalNotes() {
        return this.internalNotes;
    }

    public AnandKarajBooking internalNotes(String internalNotes) {
        this.setInternalNotes(internalNotes);
        return this;
    }

    public void setInternalNotes(String internalNotes) {
        this.internalNotes = internalNotes;
    }

    public String getConfirmationText() {
        return this.confirmationText;
    }

    public AnandKarajBooking confirmationText(String confirmationText) {
        this.setConfirmationText(confirmationText);
        return this;
    }

    public void setConfirmationText(String confirmationText) {
        this.confirmationText = confirmationText;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public AnandKarajBooking extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public AnandKarajBooking createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public AnandKarajBooking createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public AnandKarajBooking lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public AnandKarajBooking lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Boolean getArchived() {
        return this.archived;
    }

    public AnandKarajBooking archived(Boolean archived) {
        this.setArchived(archived);
        return this;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public AnandKarajBooking location(Location location) {
        this.setLocation(location);
        return this;
    }

    public GranthiSingh getAssignedGranthi() {
        return this.assignedGranthi;
    }

    public void setAssignedGranthi(GranthiSingh granthiSingh) {
        this.assignedGranthi = granthiSingh;
    }

    public AnandKarajBooking assignedGranthi(GranthiSingh granthiSingh) {
        this.setAssignedGranthi(granthiSingh);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AnandKarajBooking)) {
            return false;
        }
        return getId() != null && getId().equals(((AnandKarajBooking) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AnandKarajBooking{" +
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
            "}";
    }
}
