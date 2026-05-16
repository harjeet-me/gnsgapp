package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.DutyAttendance} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DutyAttendanceDTO implements Serializable {

    private Long id;

    @NotNull
    private LocalDate attendanceDate;

    private Instant checkInTime;

    private Instant checkOutTime;

    @NotNull
    private AttendanceStatus status;

    @Size(max = 100)
    private String markedBy;

    @Size(max = 255)
    private String gpsLocation;

    @Lob
    private String notes;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    private RosterDutyDTO rosterDuty;

    @NotNull
    private GranthiSinghDTO granthi;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public Instant getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(Instant checkInTime) {
        this.checkInTime = checkInTime;
    }

    public Instant getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(Instant checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public String getMarkedBy() {
        return markedBy;
    }

    public void setMarkedBy(String markedBy) {
        this.markedBy = markedBy;
    }

    public String getGpsLocation() {
        return gpsLocation;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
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

    public RosterDutyDTO getRosterDuty() {
        return rosterDuty;
    }

    public void setRosterDuty(RosterDutyDTO rosterDuty) {
        this.rosterDuty = rosterDuty;
    }

    public GranthiSinghDTO getGranthi() {
        return granthi;
    }

    public void setGranthi(GranthiSinghDTO granthi) {
        this.granthi = granthi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DutyAttendanceDTO)) {
            return false;
        }

        DutyAttendanceDTO dutyAttendanceDTO = (DutyAttendanceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, dutyAttendanceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DutyAttendanceDTO{" +
            "id=" + getId() +
            ", attendanceDate='" + getAttendanceDate() + "'" +
            ", checkInTime='" + getCheckInTime() + "'" +
            ", checkOutTime='" + getCheckOutTime() + "'" +
            ", status='" + getStatus() + "'" +
            ", markedBy='" + getMarkedBy() + "'" +
            ", gpsLocation='" + getGpsLocation() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", rosterDuty=" + getRosterDuty() +
            ", granthi=" + getGranthi() +
            "}";
    }
}
