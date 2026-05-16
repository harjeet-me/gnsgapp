package org.gnsg.v1.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.CalendarViewType;

/**
 * A DTO for the {@link org.gnsg.v1.domain.CalendarViewSetting} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CalendarViewSettingDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 150)
    private String viewName;

    @NotNull
    private CalendarViewType viewType;

    private Boolean isDefault;

    private Boolean showProgramBookings;

    private Boolean showAnandKarajBookings;

    private Boolean showRosterDuties;

    private Boolean showVolunteerDuties;

    private Boolean showPalkiDispatch;

    private Boolean showCancelledEvents;

    @Min(value = 0)
    @Max(value = 23)
    private Integer defaultStartHour;

    @Min(value = 0)
    @Max(value = 23)
    private Integer defaultEndHour;

    @Min(value = 5)
    private Integer slotDurationMinutes;

    @Size(max = 30)
    private String colorProgramBooking;

    @Size(max = 30)
    private String colorAnandKaraj;

    @Size(max = 30)
    private String colorRosterDuty;

    @Size(max = 30)
    private String colorVolunteerDuty;

    @Size(max = 30)
    private String colorPalkiDispatch;

    @Size(max = 100)
    private String createdBy;

    private Instant createdDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getViewName() {
        return viewName;
    }

    public void setViewName(String viewName) {
        this.viewName = viewName;
    }

    public CalendarViewType getViewType() {
        return viewType;
    }

    public void setViewType(CalendarViewType viewType) {
        this.viewType = viewType;
    }

    public Boolean getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(Boolean isDefault) {
        this.isDefault = isDefault;
    }

    public Boolean getShowProgramBookings() {
        return showProgramBookings;
    }

    public void setShowProgramBookings(Boolean showProgramBookings) {
        this.showProgramBookings = showProgramBookings;
    }

    public Boolean getShowAnandKarajBookings() {
        return showAnandKarajBookings;
    }

    public void setShowAnandKarajBookings(Boolean showAnandKarajBookings) {
        this.showAnandKarajBookings = showAnandKarajBookings;
    }

    public Boolean getShowRosterDuties() {
        return showRosterDuties;
    }

    public void setShowRosterDuties(Boolean showRosterDuties) {
        this.showRosterDuties = showRosterDuties;
    }

    public Boolean getShowVolunteerDuties() {
        return showVolunteerDuties;
    }

    public void setShowVolunteerDuties(Boolean showVolunteerDuties) {
        this.showVolunteerDuties = showVolunteerDuties;
    }

    public Boolean getShowPalkiDispatch() {
        return showPalkiDispatch;
    }

    public void setShowPalkiDispatch(Boolean showPalkiDispatch) {
        this.showPalkiDispatch = showPalkiDispatch;
    }

    public Boolean getShowCancelledEvents() {
        return showCancelledEvents;
    }

    public void setShowCancelledEvents(Boolean showCancelledEvents) {
        this.showCancelledEvents = showCancelledEvents;
    }

    public Integer getDefaultStartHour() {
        return defaultStartHour;
    }

    public void setDefaultStartHour(Integer defaultStartHour) {
        this.defaultStartHour = defaultStartHour;
    }

    public Integer getDefaultEndHour() {
        return defaultEndHour;
    }

    public void setDefaultEndHour(Integer defaultEndHour) {
        this.defaultEndHour = defaultEndHour;
    }

    public Integer getSlotDurationMinutes() {
        return slotDurationMinutes;
    }

    public void setSlotDurationMinutes(Integer slotDurationMinutes) {
        this.slotDurationMinutes = slotDurationMinutes;
    }

    public String getColorProgramBooking() {
        return colorProgramBooking;
    }

    public void setColorProgramBooking(String colorProgramBooking) {
        this.colorProgramBooking = colorProgramBooking;
    }

    public String getColorAnandKaraj() {
        return colorAnandKaraj;
    }

    public void setColorAnandKaraj(String colorAnandKaraj) {
        this.colorAnandKaraj = colorAnandKaraj;
    }

    public String getColorRosterDuty() {
        return colorRosterDuty;
    }

    public void setColorRosterDuty(String colorRosterDuty) {
        this.colorRosterDuty = colorRosterDuty;
    }

    public String getColorVolunteerDuty() {
        return colorVolunteerDuty;
    }

    public void setColorVolunteerDuty(String colorVolunteerDuty) {
        this.colorVolunteerDuty = colorVolunteerDuty;
    }

    public String getColorPalkiDispatch() {
        return colorPalkiDispatch;
    }

    public void setColorPalkiDispatch(String colorPalkiDispatch) {
        this.colorPalkiDispatch = colorPalkiDispatch;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CalendarViewSettingDTO)) {
            return false;
        }

        CalendarViewSettingDTO calendarViewSettingDTO = (CalendarViewSettingDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, calendarViewSettingDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CalendarViewSettingDTO{" +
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
