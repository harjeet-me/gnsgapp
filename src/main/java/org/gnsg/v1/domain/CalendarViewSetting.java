package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.gnsg.v1.domain.enumeration.CalendarViewType;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A CalendarViewSetting.
 */
@Entity
@Table(name = "calendar_view_setting")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CalendarViewSetting implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "view_name", length = 150, nullable = false)
    private String viewName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "view_type", nullable = false)
    private CalendarViewType viewType;

    @Column(name = "is_default")
    private Boolean isDefault;

    @Column(name = "show_program_bookings")
    private Boolean showProgramBookings;

    @Column(name = "show_anand_karaj_bookings")
    private Boolean showAnandKarajBookings;

    @Column(name = "show_roster_duties")
    private Boolean showRosterDuties;

    @Column(name = "show_volunteer_duties")
    private Boolean showVolunteerDuties;

    @Column(name = "show_palki_dispatch")
    private Boolean showPalkiDispatch;

    @Column(name = "show_cancelled_events")
    private Boolean showCancelledEvents;

    @Min(value = 0)
    @Max(value = 23)
    @Column(name = "default_start_hour")
    private Integer defaultStartHour;

    @Min(value = 0)
    @Max(value = 23)
    @Column(name = "default_end_hour")
    private Integer defaultEndHour;

    @Min(value = 5)
    @Column(name = "slot_duration_minutes")
    private Integer slotDurationMinutes;

    @Size(max = 30)
    @Column(name = "color_program_booking", length = 30)
    private String colorProgramBooking;

    @Size(max = 30)
    @Column(name = "color_anand_karaj", length = 30)
    private String colorAnandKaraj;

    @Size(max = 30)
    @Column(name = "color_roster_duty", length = 30)
    private String colorRosterDuty;

    @Size(max = 30)
    @Column(name = "color_volunteer_duty", length = 30)
    private String colorVolunteerDuty;

    @Size(max = 30)
    @Column(name = "color_palki_dispatch", length = 30)
    private String colorPalkiDispatch;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "created_date")
    private Instant createdDate;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CalendarViewSetting id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getViewName() {
        return this.viewName;
    }

    public CalendarViewSetting viewName(String viewName) {
        this.setViewName(viewName);
        return this;
    }

    public void setViewName(String viewName) {
        this.viewName = viewName;
    }

    public CalendarViewType getViewType() {
        return this.viewType;
    }

    public CalendarViewSetting viewType(CalendarViewType viewType) {
        this.setViewType(viewType);
        return this;
    }

    public void setViewType(CalendarViewType viewType) {
        this.viewType = viewType;
    }

    public Boolean getIsDefault() {
        return this.isDefault;
    }

    public CalendarViewSetting isDefault(Boolean isDefault) {
        this.setIsDefault(isDefault);
        return this;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    public Boolean getShowProgramBookings() {
        return this.showProgramBookings;
    }

    public CalendarViewSetting showProgramBookings(Boolean showProgramBookings) {
        this.setShowProgramBookings(showProgramBookings);
        return this;
    }

    public void setShowProgramBookings(Boolean showProgramBookings) {
        this.showProgramBookings = showProgramBookings;
    }

    public Boolean getShowAnandKarajBookings() {
        return this.showAnandKarajBookings;
    }

    public CalendarViewSetting showAnandKarajBookings(Boolean showAnandKarajBookings) {
        this.setShowAnandKarajBookings(showAnandKarajBookings);
        return this;
    }

    public void setShowAnandKarajBookings(Boolean showAnandKarajBookings) {
        this.showAnandKarajBookings = showAnandKarajBookings;
    }

    public Boolean getShowRosterDuties() {
        return this.showRosterDuties;
    }

    public CalendarViewSetting showRosterDuties(Boolean showRosterDuties) {
        this.setShowRosterDuties(showRosterDuties);
        return this;
    }

    public void setShowRosterDuties(Boolean showRosterDuties) {
        this.showRosterDuties = showRosterDuties;
    }

    public Boolean getShowVolunteerDuties() {
        return this.showVolunteerDuties;
    }

    public CalendarViewSetting showVolunteerDuties(Boolean showVolunteerDuties) {
        this.setShowVolunteerDuties(showVolunteerDuties);
        return this;
    }

    public void setShowVolunteerDuties(Boolean showVolunteerDuties) {
        this.showVolunteerDuties = showVolunteerDuties;
    }

    public Boolean getShowPalkiDispatch() {
        return this.showPalkiDispatch;
    }

    public CalendarViewSetting showPalkiDispatch(Boolean showPalkiDispatch) {
        this.setShowPalkiDispatch(showPalkiDispatch);
        return this;
    }

    public void setShowPalkiDispatch(Boolean showPalkiDispatch) {
        this.showPalkiDispatch = showPalkiDispatch;
    }

    public Boolean getShowCancelledEvents() {
        return this.showCancelledEvents;
    }

    public CalendarViewSetting showCancelledEvents(Boolean showCancelledEvents) {
        this.setShowCancelledEvents(showCancelledEvents);
        return this;
    }

    public void setShowCancelledEvents(Boolean showCancelledEvents) {
        this.showCancelledEvents = showCancelledEvents;
    }

    public Integer getDefaultStartHour() {
        return this.defaultStartHour;
    }

    public CalendarViewSetting defaultStartHour(Integer defaultStartHour) {
        this.setDefaultStartHour(defaultStartHour);
        return this;
    }

    public void setDefaultStartHour(Integer defaultStartHour) {
        this.defaultStartHour = defaultStartHour;
    }

    public Integer getDefaultEndHour() {
        return this.defaultEndHour;
    }

    public CalendarViewSetting defaultEndHour(Integer defaultEndHour) {
        this.setDefaultEndHour(defaultEndHour);
        return this;
    }

    public void setDefaultEndHour(Integer defaultEndHour) {
        this.defaultEndHour = defaultEndHour;
    }

    public Integer getSlotDurationMinutes() {
        return this.slotDurationMinutes;
    }

    public CalendarViewSetting slotDurationMinutes(Integer slotDurationMinutes) {
        this.setSlotDurationMinutes(slotDurationMinutes);
        return this;
    }

    public void setSlotDurationMinutes(Integer slotDurationMinutes) {
        this.slotDurationMinutes = slotDurationMinutes;
    }

    public String getColorProgramBooking() {
        return this.colorProgramBooking;
    }

    public CalendarViewSetting colorProgramBooking(String colorProgramBooking) {
        this.setColorProgramBooking(colorProgramBooking);
        return this;
    }

    public void setColorProgramBooking(String colorProgramBooking) {
        this.colorProgramBooking = colorProgramBooking;
    }

    public String getColorAnandKaraj() {
        return this.colorAnandKaraj;
    }

    public CalendarViewSetting colorAnandKaraj(String colorAnandKaraj) {
        this.setColorAnandKaraj(colorAnandKaraj);
        return this;
    }

    public void setColorAnandKaraj(String colorAnandKaraj) {
        this.colorAnandKaraj = colorAnandKaraj;
    }

    public String getColorRosterDuty() {
        return this.colorRosterDuty;
    }

    public CalendarViewSetting colorRosterDuty(String colorRosterDuty) {
        this.setColorRosterDuty(colorRosterDuty);
        return this;
    }

    public void setColorRosterDuty(String colorRosterDuty) {
        this.colorRosterDuty = colorRosterDuty;
    }

    public String getColorVolunteerDuty() {
        return this.colorVolunteerDuty;
    }

    public CalendarViewSetting colorVolunteerDuty(String colorVolunteerDuty) {
        this.setColorVolunteerDuty(colorVolunteerDuty);
        return this;
    }

    public void setColorVolunteerDuty(String colorVolunteerDuty) {
        this.colorVolunteerDuty = colorVolunteerDuty;
    }

    public String getColorPalkiDispatch() {
        return this.colorPalkiDispatch;
    }

    public CalendarViewSetting colorPalkiDispatch(String colorPalkiDispatch) {
        this.setColorPalkiDispatch(colorPalkiDispatch);
        return this;
    }

    public void setColorPalkiDispatch(String colorPalkiDispatch) {
        this.colorPalkiDispatch = colorPalkiDispatch;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public CalendarViewSetting createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public CalendarViewSetting createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CalendarViewSetting)) {
            return false;
        }
        return getId() != null && getId().equals(((CalendarViewSetting) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CalendarViewSetting{" +
            "id=" + getId() +
            ", viewName='" + getViewName() + "'" +
            ", viewType='" + getViewType() + "'" +
            ", isDefault='" + getIsDefault() + "'" +
            ", showProgramBookings='" + getShowProgramBookings() + "'" +
            ", showAnandKarajBookings='" + getShowAnandKarajBookings() + "'" +
            ", showRosterDuties='" + getShowRosterDuties() + "'" +
            ", showVolunteerDuties='" + getShowVolunteerDuties() + "'" +
            ", showPalkiDispatch='" + getShowPalkiDispatch() + "'" +
            ", showCancelledEvents='" + getShowCancelledEvents() + "'" +
            ", defaultStartHour=" + getDefaultStartHour() +
            ", defaultEndHour=" + getDefaultEndHour() +
            ", slotDurationMinutes=" + getSlotDurationMinutes() +
            ", colorProgramBooking='" + getColorProgramBooking() + "'" +
            ", colorAnandKaraj='" + getColorAnandKaraj() + "'" +
            ", colorRosterDuty='" + getColorRosterDuty() + "'" +
            ", colorVolunteerDuty='" + getColorVolunteerDuty() + "'" +
            ", colorPalkiDispatch='" + getColorPalkiDispatch() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            "}";
    }
}
