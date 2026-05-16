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
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.DutyStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A RosterDuty.
 */
@Entity
@Table(name = "roster_duty")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RosterDuty implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "duty_date", nullable = false)
    private LocalDate dutyDate;

    @NotNull
    @Column(name = "start_time", nullable = false)
    private ZonedDateTime startTime;

    @NotNull
    @Column(name = "end_time", nullable = false)
    private ZonedDateTime endTime;

    @NotNull
    @Size(max = 150)
    @Column(name = "duty_name", length = 150, nullable = false)
    private String dutyName;

    @Enumerated(EnumType.STRING)
    @Column(name = "duty_category")
    private BookingCategory dutyCategory;

    @Size(max = 255)
    @Column(name = "location_text", length = 255)
    private String locationText;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DutyStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_status")
    private AttendanceStatus attendanceStatus;

    @Column(name = "assigned_at")
    private Instant assignedAt;

    @Column(name = "responded_at")
    private Instant respondedAt;

    @Size(max = 255)
    @Column(name = "decline_reason", length = 255)
    private String declineReason;

    @DecimalMin(value = "0")
    @Column(name = "rate_amount", precision = 21, scale = 2)
    private BigDecimal rateAmount;

    @DecimalMin(value = "0")
    @Column(name = "calculated_amount", precision = 21, scale = 2)
    private BigDecimal calculatedAmount;

    @Column(name = "payment_eligible")
    private Boolean paymentEligible;

    @Column(name = "payment_generated")
    private Boolean paymentGenerated;

    @Lob
    @Column(name = "notes")
    private String notes;

    @Lob
    @Column(name = "completion_notes")
    private String completionNotes;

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

    @ManyToOne(optional = false)
    @NotNull
    private GranthiSingh assignedGranthi;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "programDefinition", "location", "assignedGranthi" }, allowSetters = true)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "location", "assignedGranthi" }, allowSetters = true)
    private AnandKarajBooking anandKarajBooking;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RosterDuty id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDutyDate() {
        return this.dutyDate;
    }

    public RosterDuty dutyDate(LocalDate dutyDate) {
        this.setDutyDate(dutyDate);
        return this;
    }

    public void setDutyDate(LocalDate dutyDate) {
        this.dutyDate = dutyDate;
    }

    public ZonedDateTime getStartTime() {
        return this.startTime;
    }

    public RosterDuty startTime(ZonedDateTime startTime) {
        this.setStartTime(startTime);
        return this;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return this.endTime;
    }

    public RosterDuty endTime(ZonedDateTime endTime) {
        this.setEndTime(endTime);
        return this;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }

    public String getDutyName() {
        return this.dutyName;
    }

    public RosterDuty dutyName(String dutyName) {
        this.setDutyName(dutyName);
        return this;
    }

    public void setDutyName(String dutyName) {
        this.dutyName = dutyName;
    }

    public BookingCategory getDutyCategory() {
        return this.dutyCategory;
    }

    public RosterDuty dutyCategory(BookingCategory dutyCategory) {
        this.setDutyCategory(dutyCategory);
        return this;
    }

    public void setDutyCategory(BookingCategory dutyCategory) {
        this.dutyCategory = dutyCategory;
    }

    public String getLocationText() {
        return this.locationText;
    }

    public RosterDuty locationText(String locationText) {
        this.setLocationText(locationText);
        return this;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public DutyStatus getStatus() {
        return this.status;
    }

    public RosterDuty status(DutyStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(DutyStatus status) {
        this.status = status;
    }

    public AttendanceStatus getAttendanceStatus() {
        return this.attendanceStatus;
    }

    public RosterDuty attendanceStatus(AttendanceStatus attendanceStatus) {
        this.setAttendanceStatus(attendanceStatus);
        return this;
    }

    public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    public Instant getAssignedAt() {
        return this.assignedAt;
    }

    public RosterDuty assignedAt(Instant assignedAt) {
        this.setAssignedAt(assignedAt);
        return this;
    }

    public void setAssignedAt(Instant assignedAt) {
        this.assignedAt = assignedAt;
    }

    public Instant getRespondedAt() {
        return this.respondedAt;
    }

    public RosterDuty respondedAt(Instant respondedAt) {
        this.setRespondedAt(respondedAt);
        return this;
    }

    public void setRespondedAt(Instant respondedAt) {
        this.respondedAt = respondedAt;
    }

    public String getDeclineReason() {
        return this.declineReason;
    }

    public RosterDuty declineReason(String declineReason) {
        this.setDeclineReason(declineReason);
        return this;
    }

    public void setDeclineReason(String declineReason) {
        this.declineReason = declineReason;
    }

    public BigDecimal getRateAmount() {
        return this.rateAmount;
    }

    public RosterDuty rateAmount(BigDecimal rateAmount) {
        this.setRateAmount(rateAmount);
        return this;
    }

    public void setRateAmount(BigDecimal rateAmount) {
        this.rateAmount = rateAmount;
    }

    public BigDecimal getCalculatedAmount() {
        return this.calculatedAmount;
    }

    public RosterDuty calculatedAmount(BigDecimal calculatedAmount) {
        this.setCalculatedAmount(calculatedAmount);
        return this;
    }

    public void setCalculatedAmount(BigDecimal calculatedAmount) {
        this.calculatedAmount = calculatedAmount;
    }

    public Boolean getPaymentEligible() {
        return this.paymentEligible;
    }

    public RosterDuty paymentEligible(Boolean paymentEligible) {
        this.setPaymentEligible(paymentEligible);
        return this;
    }

    public void setPaymentEligible(Boolean paymentEligible) {
        this.paymentEligible = paymentEligible;
    }

    public Boolean getPaymentGenerated() {
        return this.paymentGenerated;
    }

    public RosterDuty paymentGenerated(Boolean paymentGenerated) {
        this.setPaymentGenerated(paymentGenerated);
        return this;
    }

    public void setPaymentGenerated(Boolean paymentGenerated) {
        this.paymentGenerated = paymentGenerated;
    }

    public String getNotes() {
        return this.notes;
    }

    public RosterDuty notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCompletionNotes() {
        return this.completionNotes;
    }

    public RosterDuty completionNotes(String completionNotes) {
        this.setCompletionNotes(completionNotes);
        return this;
    }

    public void setCompletionNotes(String completionNotes) {
        this.completionNotes = completionNotes;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public RosterDuty extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public RosterDuty createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public RosterDuty createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public RosterDuty lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public RosterDuty lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    public Boolean getArchived() {
        return this.archived;
    }

    public RosterDuty archived(Boolean archived) {
        this.setArchived(archived);
        return this;
    }

    public void setArchived(Boolean archived) {
        this.archived = archived;
    }

    public GranthiSingh getAssignedGranthi() {
        return this.assignedGranthi;
    }

    public void setAssignedGranthi(GranthiSingh granthiSingh) {
        this.assignedGranthi = granthiSingh;
    }

    public RosterDuty assignedGranthi(GranthiSingh granthiSingh) {
        this.setAssignedGranthi(granthiSingh);
        return this;
    }

    public Booking getBooking() {
        return this.booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public RosterDuty booking(Booking booking) {
        this.setBooking(booking);
        return this;
    }

    public AnandKarajBooking getAnandKarajBooking() {
        return this.anandKarajBooking;
    }

    public void setAnandKarajBooking(AnandKarajBooking anandKarajBooking) {
        this.anandKarajBooking = anandKarajBooking;
    }

    public RosterDuty anandKarajBooking(AnandKarajBooking anandKarajBooking) {
        this.setAnandKarajBooking(anandKarajBooking);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RosterDuty)) {
            return false;
        }
        return getId() != null && getId().equals(((RosterDuty) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RosterDuty{" +
            "id=" + getId() +
            ", dutyDate='" + getDutyDate() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", endTime='" + getEndTime() + "'" +
            ", dutyName='" + getDutyName() + "'" +
            ", dutyCategory='" + getDutyCategory() + "'" +
            ", locationText='" + getLocationText() + "'" +
            ", status='" + getStatus() + "'" +
            ", attendanceStatus='" + getAttendanceStatus() + "'" +
            ", assignedAt='" + getAssignedAt() + "'" +
            ", respondedAt='" + getRespondedAt() + "'" +
            ", declineReason='" + getDeclineReason() + "'" +
            ", rateAmount=" + getRateAmount() +
            ", calculatedAmount=" + getCalculatedAmount() +
            ", paymentEligible='" + getPaymentEligible() + "'" +
            ", paymentGenerated='" + getPaymentGenerated() + "'" +
            ", notes='" + getNotes() + "'" +
            ", completionNotes='" + getCompletionNotes() + "'" +
            ", extraData='" + getExtraData() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            ", archived='" + getArchived() + "'" +
            "}";
    }
}
