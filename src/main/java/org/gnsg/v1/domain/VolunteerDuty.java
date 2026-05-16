package org.gnsg.v1.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import org.gnsg.v1.domain.enumeration.VolunteerStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A VolunteerDuty.
 */
@Entity
@Table(name = "volunteer_duty")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class VolunteerDuty implements Serializable {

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

    @Column(name = "start_time")
    private ZonedDateTime startTime;

    @Column(name = "end_time")
    private ZonedDateTime endTime;

    @NotNull
    @Size(max = 150)
    @Column(name = "volunteer_name", length = 150, nullable = false)
    private String volunteerName;

    @Size(max = 30)
    @Column(name = "phone", length = 30)
    private String phone;

    @Size(max = 120)
    @Column(name = "email", length = 120)
    private String email;

    @NotNull
    @Size(max = 150)
    @Column(name = "duty_name", length = 150, nullable = false)
    private String dutyName;

    @Size(max = 150)
    @Column(name = "duty_area", length = 150)
    private String dutyArea;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private VolunteerStatus status;

    @Lob
    @Column(name = "notes")
    private String notes;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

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

    public VolunteerDuty id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDutyDate() {
        return this.dutyDate;
    }

    public VolunteerDuty dutyDate(LocalDate dutyDate) {
        this.setDutyDate(dutyDate);
        return this;
    }

    public void setDutyDate(LocalDate dutyDate) {
        this.dutyDate = dutyDate;
    }

    public ZonedDateTime getStartTime() {
        return this.startTime;
    }

    public VolunteerDuty startTime(ZonedDateTime startTime) {
        this.setStartTime(startTime);
        return this;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return this.endTime;
    }

    public VolunteerDuty endTime(ZonedDateTime endTime) {
        this.setEndTime(endTime);
        return this;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }

    public String getVolunteerName() {
        return this.volunteerName;
    }

    public VolunteerDuty volunteerName(String volunteerName) {
        this.setVolunteerName(volunteerName);
        return this;
    }

    public void setVolunteerName(String volunteerName) {
        this.volunteerName = volunteerName;
    }

    public String getPhone() {
        return this.phone;
    }

    public VolunteerDuty phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return this.email;
    }

    public VolunteerDuty email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDutyName() {
        return this.dutyName;
    }

    public VolunteerDuty dutyName(String dutyName) {
        this.setDutyName(dutyName);
        return this;
    }

    public void setDutyName(String dutyName) {
        this.dutyName = dutyName;
    }

    public String getDutyArea() {
        return this.dutyArea;
    }

    public VolunteerDuty dutyArea(String dutyArea) {
        this.setDutyArea(dutyArea);
        return this;
    }

    public void setDutyArea(String dutyArea) {
        this.dutyArea = dutyArea;
    }

    public VolunteerStatus getStatus() {
        return this.status;
    }

    public VolunteerDuty status(VolunteerStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(VolunteerStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return this.notes;
    }

    public VolunteerDuty notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public VolunteerDuty createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public VolunteerDuty createdBy(String createdBy) {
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

    public VolunteerDuty booking(Booking booking) {
        this.setBooking(booking);
        return this;
    }

    public AnandKarajBooking getAnandKarajBooking() {
        return this.anandKarajBooking;
    }

    public void setAnandKarajBooking(AnandKarajBooking anandKarajBooking) {
        this.anandKarajBooking = anandKarajBooking;
    }

    public VolunteerDuty anandKarajBooking(AnandKarajBooking anandKarajBooking) {
        this.setAnandKarajBooking(anandKarajBooking);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VolunteerDuty)) {
            return false;
        }
        return getId() != null && getId().equals(((VolunteerDuty) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "VolunteerDuty{" +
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
            "}";
    }
}
