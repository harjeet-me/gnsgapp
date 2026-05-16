package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.BookingStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Booking.
 */
@Entity
@Table(name = "booking")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Booking implements Serializable {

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
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private BookingCategory category;

    @NotNull
    @Size(max = 180)
    @Column(name = "title", length = 180, nullable = false)
    private String title;

    @NotNull
    @Size(max = 150)
    @Column(name = "requester_name", length = 150, nullable = false)
    private String requesterName;

    @Size(max = 150)
    @Column(name = "contact_person", length = 150)
    private String contactPerson;

    @Size(max = 30)
    @Column(name = "phone", length = 30)
    private String phone;

    @Size(max = 120)
    @Column(name = "email", length = 120)
    private String email;

    @NotNull
    @Column(name = "booking_date", nullable = false)
    private LocalDate bookingDate;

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

    @Size(max = 255)
    @Column(name = "location_text", length = 255)
    private String locationText;

    @Lob
    @Column(name = "address")
    private String address;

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
    private ProgramDefinition programDefinition;

    @ManyToOne(fetch = FetchType.LAZY)
    private Location location;

    @ManyToOne(fetch = FetchType.LAZY)
    private GranthiSingh assignedGranthi;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Booking id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReferenceNo() {
        return this.referenceNo;
    }

    public Booking referenceNo(String referenceNo) {
        this.setReferenceNo(referenceNo);
        return this;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getExternalRefNo() {
        return this.externalRefNo;
    }

    public Booking externalRefNo(String externalRefNo) {
        this.setExternalRefNo(externalRefNo);
        return this;
    }

    public void setExternalRefNo(String externalRefNo) {
        this.externalRefNo = externalRefNo;
    }

    public BookingCategory getCategory() {
        return this.category;
    }

    public Booking category(BookingCategory category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(BookingCategory category) {
        this.category = category;
    }

    public String getTitle() {
        return this.title;
    }

    public Booking title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getRequesterName() {
        return this.requesterName;
    }

    public Booking requesterName(String requesterName) {
        this.setRequesterName(requesterName);
        return this;
    }

    public void setRequesterName(String requesterName) {
        this.requesterName = requesterName;
    }

    public String getContactPerson() {
        return this.contactPerson;
    }

    public Booking contactPerson(String contactPerson) {
        this.setContactPerson(contactPerson);
        return this;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getPhone() {
        return this.phone;
    }

    public Booking phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return this.email;
    }

    public Booking email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBookingDate() {
        return this.bookingDate;
    }

    public Booking bookingDate(LocalDate bookingDate) {
        this.setBookingDate(bookingDate);
        return this;
    }

    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public ZonedDateTime getStartTime() {
        return this.startTime;
    }

    public Booking startTime(ZonedDateTime startTime) {
        this.setStartTime(startTime);
        return this;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return this.endTime;
    }

    public Booking endTime(ZonedDateTime endTime) {
        this.setEndTime(endTime);
        return this;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }

    public Integer getDurationMinutes() {
        return this.durationMinutes;
    }

    public Booking durationMinutes(Integer durationMinutes) {
        this.setDurationMinutes(durationMinutes);
        return this;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public BookingStatus getStatus() {
        return this.status;
    }

    public Booking status(BookingStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public String getLocationText() {
        return this.locationText;
    }

    public Booking locationText(String locationText) {
        this.setLocationText(locationText);
        return this;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public String getAddress() {
        return this.address;
    }

    public Booking address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public Booking amount(BigDecimal amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getDepositPaid() {
        return this.depositPaid;
    }

    public Booking depositPaid(BigDecimal depositPaid) {
        this.setDepositPaid(depositPaid);
        return this;
    }

    public void setDepositPaid(BigDecimal depositPaid) {
        this.depositPaid = depositPaid;
    }

    public BigDecimal getBalanceDue() {
        return this.balanceDue;
    }

    public Booking balanceDue(BigDecimal balanceDue) {
        this.setBalanceDue(balanceDue);
        return this;
    }

    public void setBalanceDue(BigDecimal balanceDue) {
        this.balanceDue = balanceDue;
    }

    public String getPaymentStatus() {
        return this.paymentStatus;
    }

    public Booking paymentStatus(String paymentStatus) {
        this.setPaymentStatus(paymentStatus);
        return this;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getReceiptNo() {
        return this.receiptNo;
    }

    public Booking receiptNo(String receiptNo) {
        this.setReceiptNo(receiptNo);
        return this;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getSourceChannel() {
        return this.sourceChannel;
    }

    public Booking sourceChannel(String sourceChannel) {
        this.setSourceChannel(sourceChannel);
        return this;
    }

    public void setSourceChannel(String sourceChannel) {
        this.sourceChannel = sourceChannel;
    }

    public String getSpecialInstructions() {
        return this.specialInstructions;
    }

    public Booking specialInstructions(String specialInstructions) {
        this.setSpecialInstructions(specialInstructions);
        return this;
    }

    public void setSpecialInstructions(String specialInstructions) {
        this.specialInstructions = specialInstructions;
    }

    public String getInternalNotes() {
        return this.internalNotes;
    }

    public Booking internalNotes(String internalNotes) {
        this.setInternalNotes(internalNotes);
        return this;
    }

    public void setInternalNotes(String internalNotes) {
        this.internalNotes = internalNotes;
    }

    public String getConfirmationText() {
        return this.confirmationText;
    }

    public Booking confirmationText(String confirmationText) {
        this.setConfirmationText(confirmationText);
        return this;
    }

    public void setConfirmationText(String confirmationText) {
        this.confirmationText = confirmationText;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public Booking extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public Booking createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public Booking createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public Booking lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public Booking lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Boolean getArchived() {
        return this.archived;
    }

    public Booking archived(Boolean archived) {
        this.setArchived(archived);
        return this;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public ProgramDefinition getProgramDefinition() {
        return this.programDefinition;
    }

    public void setProgramDefinition(ProgramDefinition programDefinition) {
        this.programDefinition = programDefinition;
    }

    public Booking programDefinition(ProgramDefinition programDefinition) {
        this.setProgramDefinition(programDefinition);
        return this;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Booking location(Location location) {
        this.setLocation(location);
        return this;
    }

    public GranthiSingh getAssignedGranthi() {
        return this.assignedGranthi;
    }

    public void setAssignedGranthi(GranthiSingh granthiSingh) {
        this.assignedGranthi = granthiSingh;
    }

    public Booking assignedGranthi(GranthiSingh granthiSingh) {
        this.setAssignedGranthi(granthiSingh);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Booking)) {
            return false;
        }
        return getId() != null && getId().equals(((Booking) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Booking{" +
            "id=" + getId() +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", externalRefNo='" + getExternalRefNo() + "'" +
            ", category='" + getCategory() + "'" +
            ", title='" + getTitle() + "'" +
            ", requesterName='" + getRequesterName() + "'" +
            ", contactPerson='" + getContactPerson() + "'" +
            ", phone='" + getPhone() + "'" +
            ", email='" + getEmail() + "'" +
            ", bookingDate='" + getBookingDate() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", endTime='" + getEndTime() + "'" +
            ", durationMinutes=" + getDurationMinutes() +
            ", status='" + getStatus() + "'" +
            ", locationText='" + getLocationText() + "'" +
            ", address='" + getAddress() + "'" +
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
