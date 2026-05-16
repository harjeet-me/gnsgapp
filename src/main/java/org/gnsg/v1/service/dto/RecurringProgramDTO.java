package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.RecurrenceFrequency;

/**
 * A DTO for the {@link org.gnsg.v1.domain.RecurringProgram} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecurringProgramDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 150)
    private String name;

    @NotNull
    private BookingCategory category;

    @NotNull
    private RecurrenceFrequency frequency;

    @NotNull
    private LocalDate startDate;

    private LocalDate endDate;

    @Size(max = 20)
    private String startTime;

    @Size(max = 20)
    private String endTime;

    @Size(max = 255)
    private String locationText;

    private Boolean autoCreateBooking;

    private LocalDate nextRunDate;

    private Boolean active;

    @Lob
    private String notes;

    @Lob
    private String extraData;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    private ProgramDefinitionDTO programDefinition;

    private LocationDTO location;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BookingCategory getCategory() {
        return category;
    }

    public void setCategory(BookingCategory category) {
        this.category = category;
    }

    public RecurrenceFrequency getFrequency() {
        return frequency;
    }

    public void setFrequency(RecurrenceFrequency frequency) {
        this.frequency = frequency;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getLocationText() {
        return locationText;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public Boolean getAutoCreateBooking() {
        return autoCreateBooking;
    }

    public void setAutoCreateBooking(Boolean autoCreateBooking) {
        this.autoCreateBooking = autoCreateBooking;
    }

    public LocalDate getNextRunDate() {
        return nextRunDate;
    }

    public void setNextRunDate(LocalDate nextRunDate) {
        this.nextRunDate = nextRunDate;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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

    public ProgramDefinitionDTO getProgramDefinition() {
        return programDefinition;
    }

    public void setProgramDefinition(ProgramDefinitionDTO programDefinition) {
        this.programDefinition = programDefinition;
    }

    public LocationDTO getLocation() {
        return location;
    }

    public void setLocation(LocationDTO location) {
        this.location = location;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecurringProgramDTO)) {
            return false;
        }

        RecurringProgramDTO recurringProgramDTO = (RecurringProgramDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, recurringProgramDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecurringProgramDTO{" +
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
            ", programDefinition=" + getProgramDefinition() +
            ", location=" + getLocation() +
            "}";
    }
}
