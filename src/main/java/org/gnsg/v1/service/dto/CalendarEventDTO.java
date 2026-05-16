package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.CalendarEventType;

/**
 * A DTO for the {@link org.gnsg.v1.domain.CalendarEvent} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CalendarEventDTO implements Serializable {

    private Long id;

    @NotNull
    private CalendarEventType eventType;

    @NotNull
    @Size(max = 80)
    private String referenceType;

    @NotNull
    @Size(max = 80)
    private String referenceNo;

    @NotNull
    @Size(max = 180)
    private String title;

    @Lob
    private String description;

    @NotNull
    private ZonedDateTime startDateTime;

    @NotNull
    private ZonedDateTime endDateTime;

    private Boolean allDay;

    @Size(max = 255)
    private String locationText;

    @Size(max = 50)
    private String status;

    @Size(max = 30)
    private String colorCode;

    private Integer displayOrder;

    private Boolean isPrivate;

    private Boolean visibleToPublic;

    private Boolean visibleToGranthi;

    @Lob
    private String extraData;

    private Instant createdDate;

    private Instant lastModifiedDate;

    private BookingDTO booking;

    private AnandKarajBookingDTO anandKarajBooking;

    private RosterDutyDTO rosterDuty;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CalendarEventType getEventType() {
        return eventType;
    }

    public void setEventType(CalendarEventType eventType) {
        this.eventType = eventType;
    }

    public String getReferenceType() {
        return referenceType;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ZonedDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(ZonedDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(ZonedDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public Boolean getAllDay() {
        return allDay;
    }

    public void setAllDay(Boolean allDay) {
        this.allDay = allDay;
    }

    public String getLocationText() {
        return locationText;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getColorCode() {
        return colorCode;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public Boolean getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(Boolean isPrivate) {
        this.isPrivate = isPrivate;
    }

    public Boolean getVisibleToPublic() {
        return visibleToPublic;
    }

    public void setVisibleToPublic(Boolean visibleToPublic) {
        this.visibleToPublic = visibleToPublic;
    }

    public Boolean getVisibleToGranthi() {
        return visibleToGranthi;
    }

    public void setVisibleToGranthi(Boolean visibleToGranthi) {
        this.visibleToGranthi = visibleToGranthi;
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

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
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

    public RosterDutyDTO getRosterDuty() {
        return rosterDuty;
    }

    public void setRosterDuty(RosterDutyDTO rosterDuty) {
        this.rosterDuty = rosterDuty;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CalendarEventDTO)) {
            return false;
        }

        CalendarEventDTO calendarEventDTO = (CalendarEventDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, calendarEventDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CalendarEventDTO{" +
            "id=" + getId() +
            ", eventType='" + getEventType() + "'" +
            ", referenceType='" + getReferenceType() + "'" +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", title='" + getTitle() + "'" +
            ", description='" + getDescription() + "'" +
            ", startDateTime='" + getStartDateTime() + "'" +
            ", endDateTime='" + getEndDateTime() + "'" +
            ", allDay='" + getAllDay() + "'" +
            ", locationText='" + getLocationText() + "'" +
            ", status='" + getStatus() + "'" +
            ", colorCode='" + getColorCode() + "'" +
            ", displayOrder=" + getDisplayOrder() +
            ", isPrivate='" + getIsPrivate() + "'" +
            ", visibleToPublic='" + getVisibleToPublic() + "'" +
            ", visibleToGranthi='" + getVisibleToGranthi() + "'" +
            ", extraData='" + getExtraData() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", booking=" + getBooking() +
            ", anandKarajBooking=" + getAnandKarajBooking() +
            ", rosterDuty=" + getRosterDuty() +
            "}";
    }
}
