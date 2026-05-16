package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.DutyStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.RosterDuty} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RosterDutyDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate dutyDate;

    @NotNull
    private ZonedDateTime startTime;

    @NotNull
    private ZonedDateTime endTime;

    @NotNull
    @Size(max = 150)
    private String dutyName;

    private BookingCategory dutyCategory;

    @Size(max = 255)
    private String locationText;

    @NotNull
    private DutyStatus status;

    private AttendanceStatus attendanceStatus;

    private Instant assignedAt;

    private Instant respondedAt;

    @Size(max = 255)
    private String declineReason;

    @DecimalMin(value = "0")
    private BigDecimal rateAmount;

    @DecimalMin(value = "0")
    private BigDecimal calculatedAmount;

    private Boolean paymentEligible;

    private Boolean paymentGenerated;

    @Lob
    private String notes;

    @Lob
    private String completionNotes;

    @Lob
    private String extraData;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    private Instant lastModifiedDate;

    @Size(max = 100)
    private String lastModifiedBy;

    private Boolean archived;

    @NotNull
    private GranthiSinghDTO assignedGranthi;

    private BookingDTO booking;

    private AnandKarajBookingDTO anandKarajBooking;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDutyDate() {
        return dutyDate;
    }

    public void setDutyDate(LocalDate dutyDate) {
        this.dutyDate = dutyDate;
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

    public String getDutyName() {
        return dutyName;
    }

    public void setDutyName(String dutyName) {
        this.dutyName = dutyName;
    }

    public BookingCategory getDutyCategory() {
        return dutyCategory;
    }

    public void setDutyCategory(BookingCategory dutyCategory) {
        this.dutyCategory = dutyCategory;
    }

    public String getLocationText() {
        return locationText;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public DutyStatus getStatus() {
        return status;
    }

    public void setStatus(DutyStatus status) {
        this.status = status;
    }

    public AttendanceStatus getAttendanceStatus() {
        return attendanceStatus;
    }

    public void setAttendanceStatus(AttendanceStatus attendanceStatus) {
        this.attendanceStatus = attendanceStatus;
    }

    public Instant getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(Instant assignedAt) {
        this.assignedAt = assignedAt;
    }

    public Instant getRespondedAt() {
        return respondedAt;
    }

    public void setRespondedAt(Instant respondedAt) {
        this.respondedAt = respondedAt;
    }

    public String getDeclineReason() {
        return declineReason;
    }

    public void setDeclineReason(String declineReason) {
        this.declineReason = declineReason;
    }

    public BigDecimal getRateAmount() {
        return rateAmount;
    }

    public void setRateAmount(BigDecimal rateAmount) {
        this.rateAmount = rateAmount;
    }

    public BigDecimal getCalculatedAmount() {
        return calculatedAmount;
    }

    public void setCalculatedAmount(BigDecimal calculatedAmount) {
        this.calculatedAmount = calculatedAmount;
    }

    public Boolean getPaymentEligible() {
        return paymentEligible;
    }

    public void setPaymentEligible(Boolean paymentEligible) {
        this.paymentEligible = paymentEligible;
    }

    public Boolean getPaymentGenerated() {
        return paymentGenerated;
    }

    public void setPaymentGenerated(Boolean paymentGenerated) {
        this.paymentGenerated = paymentGenerated;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCompletionNotes() {
        return completionNotes;
    }

    public void setCompletionNotes(String completionNotes) {
        this.completionNotes = completionNotes;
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

    public GranthiSinghDTO getAssignedGranthi() {
        return assignedGranthi;
    }

    public void setAssignedGranthi(GranthiSinghDTO assignedGranthi) {
        this.assignedGranthi = assignedGranthi;
    }

    public BookingDTO getBooking() {
        return booking;
    }

    public void setBooking(BookingDTO booking) {
        this.booking = booking;
    }

    public AnandKarajBookingDTO getAnandKarajBooking() {
        return anandKarajBooking;
    }

    public void setAnandKarajBooking(AnandKarajBookingDTO anandKarajBooking) {
        this.anandKarajBooking = anandKarajBooking;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RosterDutyDTO)) {
            return false;
        }

        RosterDutyDTO rosterDutyDTO = (RosterDutyDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, rosterDutyDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RosterDutyDTO{" +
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
            ", assignedGranthi=" + getAssignedGranthi() +
            ", booking=" + getBooking() +
            ", anandKarajBooking=" + getAnandKarajBooking() +
            "}";
    }
}
