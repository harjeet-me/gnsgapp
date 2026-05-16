package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.VolunteerStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.VolunteerDuty} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VolunteerDutyDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate dutyDate;

    private ZonedDateTime startTime;

    private ZonedDateTime endTime;

    @NotNull
    @Size(max = 150)
    private String volunteerName;

    @Size(max = 30)
    private String phone;

    @Size(max = 120)
    private String email;

    @NotNull
    @Size(max = 150)
    private String dutyName;

    @Size(max = 150)
    private String dutyArea;

    @NotNull
    private VolunteerStatus status;

    @Lob
    private String notes;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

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

    public String getVolunteerName() {
        return volunteerName;
    }

    public void setVolunteerName(String volunteerName) {
        this.volunteerName = volunteerName;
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

    public String getDutyName() {
        return dutyName;
    }

    public void setDutyName(String dutyName) {
        this.dutyName = dutyName;
    }

    public String getDutyArea() {
        return dutyArea;
    }

    public void setDutyArea(String dutyArea) {
        this.dutyArea = dutyArea;
    }

    public VolunteerStatus getStatus() {
        return status;
    }

    public void setStatus(VolunteerStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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
        if (!(o instanceof VolunteerDutyDTO)) {
            return false;
        }

        VolunteerDutyDTO volunteerDutyDTO = (VolunteerDutyDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, volunteerDutyDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VolunteerDutyDTO{" +
            "id=" + getId() +
            ", dutyDate='" + getDutyDate() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", endTime='" + getEndTime() + "'" +
            ", volunteerName='" + getVolunteerName() + "'" +
            ", phone='" + getPhone() + "'" +
            ", email='" + getEmail() + "'" +
            ", dutyName='" + getDutyName() + "'" +
            ", dutyArea='" + getDutyArea() + "'" +
            ", status='" + getStatus() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", booking=" + getBooking() +
            ", anandKarajBooking=" + getAnandKarajBooking() +
            "}";
    }
}
