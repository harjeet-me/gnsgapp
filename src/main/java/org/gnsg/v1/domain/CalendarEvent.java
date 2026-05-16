package org.gnsg.v1.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZonedDateTime;
import org.gnsg.v1.domain.enumeration.CalendarEventType;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A CalendarEvent.
 */
@Entity
@Table(name = "calendar_event")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CalendarEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private CalendarEventType eventType;

    @NotNull
    @Size(max = 80)
    @Column(name = "reference_type", length = 80, nullable = false)
    private String referenceType;

    @NotNull
    @Size(max = 80)
    @Column(name = "reference_no", length = 80, nullable = false)
    private String referenceNo;

    @NotNull
    @Size(max = 180)
    @Column(name = "title", length = 180, nullable = false)
    private String title;

    @Lob
    @Column(name = "description")
    private String description;

    @NotNull
    @Column(name = "start_date_time", nullable = false)
    private ZonedDateTime startDateTime;

    @NotNull
    @Column(name = "end_date_time", nullable = false)
    private ZonedDateTime endDateTime;

    @Column(name = "all_day")
    private Boolean allDay;

    @Size(max = 255)
    @Column(name = "location_text", length = 255)
    private String locationText;

    @Size(max = 50)
    @Column(name = "status", length = 50)
    private String status;

    @Size(max = 30)
    @Column(name = "color_code", length = 30)
    private String colorCode;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "is_private")
    private Boolean isPrivate;

    @Column(name = "visible_to_public")
    private Boolean visibleToPublic;

    @Column(name = "visible_to_granthi")
    private Boolean visibleToGranthi;

    @Lob
    @Column(name = "extra_data")
    private String extraData;

    @Column(name = "created_date")
    private Instant createdDate;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "programDefinition", "location", "assignedGranthi" }, allowSetters = true)
    private Booking booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "location", "assignedGranthi" }, allowSetters = true)
    private AnandKarajBooking anandKarajBooking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "assignedGranthi", "booking", "anandKarajBooking" }, allowSetters = true)
    private RosterDuty rosterDuty;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CalendarEvent id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CalendarEventType getEventType() {
        return this.eventType;
    }

    public CalendarEvent eventType(CalendarEventType eventType) {
        this.setEventType(eventType);
        return this;
    }

    public void setEventType(CalendarEventType eventType) {
        this.eventType = eventType;
    }

    public String getReferenceType() {
        return this.referenceType;
    }

    public CalendarEvent referenceType(String referenceType) {
        this.setReferenceType(referenceType);
        return this;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return this.referenceNo;
    }

    public CalendarEvent referenceNo(String referenceNo) {
        this.setReferenceNo(referenceNo);
        return this;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getTitle() {
        return this.title;
    }

    public CalendarEvent title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return this.description;
    }

    public CalendarEvent description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ZonedDateTime getStartDateTime() {
        return this.startDateTime;
    }

    public CalendarEvent startDateTime(ZonedDateTime startDateTime) {
        this.setStartDateTime(startDateTime);
        return this;
    }

    public void setStartDateTime(ZonedDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public CalendarEvent endDateTime(ZonedDateTime endDateTime) {
        this.setEndDateTime(endDateTime);
        return this;
    }

    public void setEndDateTime(ZonedDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public Boolean getAllDay() {
        return this.allDay;
    }

    public CalendarEvent allDay(Boolean allDay) {
        this.setAllDay(allDay);
        return this;
    }

    public void setAllDay(Boolean allDay) {
        this.allDay = allDay;
    }

    public String getLocationText() {
        return this.locationText;
    }

    public CalendarEvent locationText(String locationText) {
        this.setLocationText(locationText);
        return this;
    }

    public void setLocationText(String locationText) {
        this.locationText = locationText;
    }

    public String getStatus() {
        return this.status;
    }

    public CalendarEvent status(String status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getColorCode() {
        return this.colorCode;
    }

    public CalendarEvent colorCode(String colorCode) {
        this.setColorCode(colorCode);
        return this;
    }

    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }

    public Integer getDisplayOrder() {
        return this.displayOrder;
    }

    public CalendarEvent displayOrder(Integer displayOrder) {
        this.setDisplayOrder(displayOrder);
        return this;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public Boolean getIsPrivate() {
        return this.isPrivate;
    }

    public CalendarEvent isPrivate(Boolean isPrivate) {
        this.setIsPrivate(isPrivate);
        return this;
    }

    public void setIsPrivate(Boolean isPrivate) {
        this.isPrivate = isPrivate;
    }

    public Boolean getVisibleToPublic() {
        return this.visibleToPublic;
    }

    public CalendarEvent visibleToPublic(Boolean visibleToPublic) {
        this.setVisibleToPublic(visibleToPublic);
        return this;
    }

    public void setVisibleToPublic(Boolean visibleToPublic) {
        this.visibleToPublic = visibleToPublic;
    }

    public Boolean getVisibleToGranthi() {
        return this.visibleToGranthi;
    }

    public CalendarEvent visibleToGranthi(Boolean visibleToGranthi) {
        this.setVisibleToGranthi(visibleToGranthi);
        return this;
    }

    public void setVisibleToGranthi(Boolean visibleToGranthi) {
        this.visibleToGranthi = visibleToGranthi;
    }

    public String getExtraData() {
        return this.extraData;
    }

    public CalendarEvent extraData(String extraData) {
        this.setExtraData(extraData);
        return this;
    }

    public void setExtraData(String extraData) {
        this.extraData = extraData;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public CalendarEvent createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public CalendarEvent lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public Booking getBooking() {
        return this.booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public CalendarEvent booking(Booking booking) {
        this.setBooking(booking);
        return this;
    }

    public AnandKarajBooking getAnandKarajBooking() {
        return this.anandKarajBooking;
    }

    public void setAnandKarajBooking(AnandKarajBooking anandKarajBooking) {
        this.anandKarajBooking = anandKarajBooking;
    }

    public CalendarEvent anandKarajBooking(AnandKarajBooking anandKarajBooking) {
        this.setAnandKarajBooking(anandKarajBooking);
        return this;
    }

    public RosterDuty getRosterDuty() {
        return this.rosterDuty;
    }

    public void setRosterDuty(RosterDuty rosterDuty) {
        this.rosterDuty = rosterDuty;
    }

    public CalendarEvent rosterDuty(RosterDuty rosterDuty) {
        this.setRosterDuty(rosterDuty);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CalendarEvent)) {
            return false;
        }
        return getId() != null && getId().equals(((CalendarEvent) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CalendarEvent{" +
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
            "}";
    }
}
