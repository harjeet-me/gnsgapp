package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.RecurrenceFrequency;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A RecurringProgram.
 */
@Entity
@Table(name = "recurring_program")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecurringProgram implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "name", length = 150, nullable = false)
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false)
    private BookingCategory category;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "frequency", nullable = false)
    private RecurrenceFrequency frequency;

    @NotNull
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Size(max = 20)
    @Column(name = "start_time", length = 20)
    private String startTime;

    @Size(max = 20)
    @Column(name = "end_time", length = 20)
    private String endTime;

    @Size(max = 255)
    @Column(name = "location_text", length = 255)
    private String locationText;

    @Column(name = "auto_create_booking")
    private Boolean autoCreateBooking;

    @Column(name = "next_run_date")
    private LocalDate nextRunDate;

    @Column(name = "active")
    private Boolean active;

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
    private ProgramDefinition programDefinition;

    @ManyToOne(fetch = FetchType.LAZY)
    private Location location;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RecurringProgram id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public RecurringProgram name(String name) {
        this.setName(name);
        return this;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BookingCategory getCategory() {
        return this.category;
    }

    public RecurringProgram category(BookingCategory category) {
        this.setCategory(category);
        return this;
    }

    public void setCategory(BookingCategory category) {
        this.category = category;
    }

    public RecurrenceFrequency getFrequency() {
        return this.frequency;
    }

    public RecurringProgram frequency(RecurrenceFrequency frequency) {
        this.setFrequency(frequency);
        return this;
    }

    public void setFrequency(RecurrenceFrequency frequency) {
        this.frequency = frequency;
    }

    public LocalDate getStartDate() {
        return this.startDate;
    }

    public RecurringProgram startDate(LocalDate startDate) {
        this.setStartDate(startDate);
        return this;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return this.endDate;
    }

    public RecurringProgram endDate(LocalDate endDate) {
        this.setEndDate(endDate);
        return this;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public RecurringProgram startTime(String startTime) {
        this.setStartTime(startTime);
        return this;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public RecurringProgram endTime(String endTime) {
        this.setEndTime(endTime);
        return this;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getLocationText() {
        return this.locationText;
    }

    public RecurringProgram locationText(String locationText) {
        this.setLocationText(locationText);
        return this;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public Boolean getAutoCreateBooking() {
        return this.autoCreateBooking;
    }

    public RecurringProgram autoCreateBooking(Boolean autoCreateBooking) {
        this.setAutoCreateBooking(autoCreateBooking);
        return this;
    }

    public void setAutoCreateBooking(Boolean autoCreateBooking) {
        this.autoCreateBooking = autoCreateBooking;
    }

    public LocalDate getNextRunDate() {
        return this.nextRunDate;
    }

    public RecurringProgram nextRunDate(LocalDate nextRunDate) {
        this.setNextRunDate(nextRunDate);
        return this;
    }

    public void setNextRunDate(LocalDate nextRunDate) {
        this.nextRunDate = nextRunDate;
    }

    public Boolean getActive() {
        return this.active;
    }

    public RecurringProgram active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getNotes() {
        return this.notes;
    }

    public RecurringProgram notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public RecurringProgram extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public RecurringProgram createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public RecurringProgram createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public ProgramDefinition getProgramDefinition() {
        return this.programDefinition;
    }

    public void setProgramDefinition(ProgramDefinition programDefinition) {
        this.programDefinition = programDefinition;
    }

    public RecurringProgram programDefinition(ProgramDefinition programDefinition) {
        this.setProgramDefinition(programDefinition);
        return this;
    }

    public Location getLocation() {
        return this.location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public RecurringProgram location(Location location) {
        this.setLocation(location);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecurringProgram)) {
            return false;
        }
        return getId() != null && getId().equals(((RecurringProgram) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecurringProgram{" +
            "id=" + getId() +
            ", name='" + getName() + "'" +
            ", category='" + getCategory() + "'" +
            ", frequency='" + getFrequency() + "'" +
            ", startDate='" + getStartDate() + "'" +
            ", endDate='" + getEndDate() + "'" +
            ", startTime='" + getStartTime() + "'" +
            ", endTime='" + getEndTime() + "'" +
            ", locationText='" + getLocationText() + "'" +
            ", autoCreateBooking='" + getAutoCreateBooking() + "'" +
            ", nextRunDate='" + getNextRunDate() + "'" +
            ", active='" + getActive() + "'" +
            ", notes='" + getNotes() + "'" +
            ", extraData='" + getExtraData() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            "}";
    }
}
