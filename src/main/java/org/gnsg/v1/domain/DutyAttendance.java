package org.gnsg.v1.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.AttendanceStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A DutyAttendance.
 */
@Entity
@Table(name = "duty_attendance")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DutyAttendance implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "attendance_date", nullable = false)
    private LocalDate attendanceDate;

    @Column(name = "check_in_time")
    private Instant checkInTime;

    @Column(name = "check_out_time")
    private Instant checkOutTime;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AttendanceStatus status;

    @Size(max = 100)
    @Column(name = "marked_by", length = 100)
    private String markedBy;

    @Size(max = 255)
    @Column(name = "gps_location", length = 255)
    private String gpsLocation;

    @Lob
    @Column(name = "notes")
    private String notes;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "assignedGranthi", "booking", "anandKarajBooking" }, allowSetters = true)
    private RosterDuty rosterDuty;

    @ManyToOne(optional = false)
    @NotNull
    private GranthiSingh granthi;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DutyAttendance id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getAttendanceDate() {
        return this.attendanceDate;
    }

    public DutyAttendance attendanceDate(LocalDate attendanceDate) {
        this.setAttendanceDate(attendanceDate);
        return this;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public Instant getCheckInTime() {
        return this.checkInTime;
    }

    public DutyAttendance checkInTime(Instant checkInTime) {
        this.setCheckInTime(checkInTime);
        return this;
    }

    public void setCheckInTime(Instant checkInTime) {
        this.checkInTime = checkInTime;
    }

    public Instant getCheckOutTime() {
        return this.checkOutTime;
    }

    public DutyAttendance checkOutTime(Instant checkOutTime) {
        this.setCheckOutTime(checkOutTime);
        return this;
    }

    public void setCheckOutTime(Instant checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public AttendanceStatus getStatus() {
        return this.status;
    }

    public DutyAttendance status(AttendanceStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }

    public String getMarkedBy() {
        return this.markedBy;
    }

    public DutyAttendance markedBy(String markedBy) {
        this.setMarkedBy(markedBy);
        return this;
    }

    public void setMarkedBy(String markedBy) {
        this.markedBy = markedBy;
    }

    public String getGpsLocation() {
        return this.gpsLocation;
    }

    public DutyAttendance gpsLocation(String gpsLocation) {
        this.setGpsLocation(gpsLocation);
        return this;
    }

    public void setGpsLocation(String gpsLocation) {
        this.gpsLocation = gpsLocation;
    }

    public String getNotes() {
        return this.notes;
    }

    public DutyAttendance notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public DutyAttendance createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public DutyAttendance createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public RosterDuty getRosterDuty() {
        return this.rosterDuty;
    }

    public void setRosterDuty(RosterDuty rosterDuty) {
        this.rosterDuty = rosterDuty;
    }

    public DutyAttendance rosterDuty(RosterDuty rosterDuty) {
        this.setRosterDuty(rosterDuty);
        return this;
    }

    public GranthiSingh getGranthi() {
        return this.granthi;
    }

    public void setGranthi(GranthiSingh granthiSingh) {
        this.granthi = granthiSingh;
    }

    public DutyAttendance granthi(GranthiSingh granthiSingh) {
        this.setGranthi(granthiSingh);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DutyAttendance)) {
            return false;
        }
        return getId() != null && getId().equals(((DutyAttendance) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DutyAttendance{" +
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
            "}";
    }
}
