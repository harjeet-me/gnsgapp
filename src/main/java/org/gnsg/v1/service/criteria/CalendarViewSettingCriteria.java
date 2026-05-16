package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.CalendarViewType;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.CalendarViewSetting} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.CalendarViewSettingResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /calendar-view-settings?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CalendarViewSettingCriteria implements Serializable, Criteria {

    /**
     * Class for filtering CalendarViewType
     */
    public static class CalendarViewTypeFilter extends Filter<CalendarViewType> {

        public CalendarViewTypeFilter() {}

        public CalendarViewTypeFilter(CalendarViewTypeFilter filter) {
            super(filter);
        }

        @Override
        public CalendarViewTypeFilter copy() {
            return new CalendarViewTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter viewName;

    private CalendarViewTypeFilter viewType;

    private BooleanFilter isDefault;

    private BooleanFilter showProgramBookings;

    private BooleanFilter showAnandKarajBookings;

    private BooleanFilter showRosterDuties;

    private BooleanFilter showVolunteerDuties;

    private BooleanFilter showPalkiDispatch;

    private BooleanFilter showCancelledEvents;

    private IntegerFilter defaultStartHour;

    private IntegerFilter defaultEndHour;

    private IntegerFilter slotDurationMinutes;

    private StringFilter colorProgramBooking;

    private StringFilter colorAnandKaraj;

    private StringFilter colorRosterDuty;

    private StringFilter colorVolunteerDuty;

    private StringFilter colorPalkiDispatch;

    private StringFilter createdBy;

    private InstantFilter createdDate;

    private Boolean distinct;

    public CalendarViewSettingCriteria() {}

    public CalendarViewSettingCriteria(CalendarViewSettingCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.viewName = other.optionalViewName().map(StringFilter::copy).orElse(null);
        this.viewType = other.optionalViewType().map(CalendarViewTypeFilter::copy).orElse(null);
        this.isDefault = other.optionalIsDefault().map(BooleanFilter::copy).orElse(null);
        this.showProgramBookings = other.optionalShowProgramBookings().map(BooleanFilter::copy).orElse(null);
        this.showAnandKarajBookings = other.optionalShowAnandKarajBookings().map(BooleanFilter::copy).orElse(null);
        this.showRosterDuties = other.optionalShowRosterDuties().map(BooleanFilter::copy).orElse(null);
        this.showVolunteerDuties = other.optionalShowVolunteerDuties().map(BooleanFilter::copy).orElse(null);
        this.showPalkiDispatch = other.optionalShowPalkiDispatch().map(BooleanFilter::copy).orElse(null);
        this.showCancelledEvents = other.optionalShowCancelledEvents().map(BooleanFilter::copy).orElse(null);
        this.defaultStartHour = other.optionalDefaultStartHour().map(IntegerFilter::copy).orElse(null);
        this.defaultEndHour = other.optionalDefaultEndHour().map(IntegerFilter::copy).orElse(null);
        this.slotDurationMinutes = other.optionalSlotDurationMinutes().map(IntegerFilter::copy).orElse(null);
        this.colorProgramBooking = other.optionalColorProgramBooking().map(StringFilter::copy).orElse(null);
        this.colorAnandKaraj = other.optionalColorAnandKaraj().map(StringFilter::copy).orElse(null);
        this.colorRosterDuty = other.optionalColorRosterDuty().map(StringFilter::copy).orElse(null);
        this.colorVolunteerDuty = other.optionalColorVolunteerDuty().map(StringFilter::copy).orElse(null);
        this.colorPalkiDispatch = other.optionalColorPalkiDispatch().map(StringFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public CalendarViewSettingCriteria copy() {
        return new CalendarViewSettingCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getViewName() {
        return viewName;
    }

    public Optional<StringFilter> optionalViewName() {
        return Optional.ofNullable(viewName);
    }

    public StringFilter viewName() {
        if (viewName == null) {
            setViewName(new StringFilter());
        }
        return viewName;
    }

    public void setViewName(StringFilter viewName) {
        this.viewName = viewName;
    }

    public CalendarViewTypeFilter getViewType() {
        return viewType;
    }

    public Optional<CalendarViewTypeFilter> optionalViewType() {
        return Optional.ofNullable(viewType);
    }

    public CalendarViewTypeFilter viewType() {
        if (viewType == null) {
            setViewType(new CalendarViewTypeFilter());
        }
        return viewType;
    }

    public void setViewType(CalendarViewTypeFilter viewType) {
        this.viewType = viewType;
    }

    public BooleanFilter getIsDefault() {
        return isDefault;
    }

    public Optional<BooleanFilter> optionalIsDefault() {
        return Optional.ofNullable(isDefault);
    }

    public BooleanFilter isDefault() {
        if (isDefault == null) {
            setIsDefault(new BooleanFilter());
        }
        return isDefault;
    }

    public void setIsDefault(BooleanFilter isDefault) {
        this.isDefault = isDefault;
    }

    public BooleanFilter getShowProgramBookings() {
        return showProgramBookings;
    }

    public Optional<BooleanFilter> optionalShowProgramBookings() {
        return Optional.ofNullable(showProgramBookings);
    }

    public BooleanFilter showProgramBookings() {
        if (showProgramBookings == null) {
            setShowProgramBookings(new BooleanFilter());
        }
        return showProgramBookings;
    }

    public void setShowProgramBookings(BooleanFilter showProgramBookings) {
        this.showProgramBookings = showProgramBookings;
    }

    public BooleanFilter getShowAnandKarajBookings() {
        return showAnandKarajBookings;
    }

    public Optional<BooleanFilter> optionalShowAnandKarajBookings() {
        return Optional.ofNullable(showAnandKarajBookings);
    }

    public BooleanFilter showAnandKarajBookings() {
        if (showAnandKarajBookings == null) {
            setShowAnandKarajBookings(new BooleanFilter());
        }
        return showAnandKarajBookings;
    }

    public void setShowAnandKarajBookings(BooleanFilter showAnandKarajBookings) {
        this.showAnandKarajBookings = showAnandKarajBookings;
    }

    public BooleanFilter getShowRosterDuties() {
        return showRosterDuties;
    }

    public Optional<BooleanFilter> optionalShowRosterDuties() {
        return Optional.ofNullable(showRosterDuties);
    }

    public BooleanFilter showRosterDuties() {
        if (showRosterDuties == null) {
            setShowRosterDuties(new BooleanFilter());
        }
        return showRosterDuties;
    }

    public void setShowRosterDuties(BooleanFilter showRosterDuties) {
        this.showRosterDuties = showRosterDuties;
    }

    public BooleanFilter getShowVolunteerDuties() {
        return showVolunteerDuties;
    }

    public Optional<BooleanFilter> optionalShowVolunteerDuties() {
        return Optional.ofNullable(showVolunteerDuties);
    }

    public BooleanFilter showVolunteerDuties() {
        if (showVolunteerDuties == null) {
            setShowVolunteerDuties(new BooleanFilter());
        }
        return showVolunteerDuties;
    }

    public void setShowVolunteerDuties(BooleanFilter showVolunteerDuties) {
        this.showVolunteerDuties = showVolunteerDuties;
    }

    public BooleanFilter getShowPalkiDispatch() {
        return showPalkiDispatch;
    }

    public Optional<BooleanFilter> optionalShowPalkiDispatch() {
        return Optional.ofNullable(showPalkiDispatch);
    }

    public BooleanFilter showPalkiDispatch() {
        if (showPalkiDispatch == null) {
            setShowPalkiDispatch(new BooleanFilter());
        }
        return showPalkiDispatch;
    }

    public void setShowPalkiDispatch(BooleanFilter showPalkiDispatch) {
        this.showPalkiDispatch = showPalkiDispatch;
    }

    public BooleanFilter getShowCancelledEvents() {
        return showCancelledEvents;
    }

    public Optional<BooleanFilter> optionalShowCancelledEvents() {
        return Optional.ofNullable(showCancelledEvents);
    }

    public BooleanFilter showCancelledEvents() {
        if (showCancelledEvents == null) {
            setShowCancelledEvents(new BooleanFilter());
        }
        return showCancelledEvents;
    }

    public void setShowCancelledEvents(BooleanFilter showCancelledEvents) {
        this.showCancelledEvents = showCancelledEvents;
    }

    public IntegerFilter getDefaultStartHour() {
        return defaultStartHour;
    }

    public Optional<IntegerFilter> optionalDefaultStartHour() {
        return Optional.ofNullable(defaultStartHour);
    }

    public IntegerFilter defaultStartHour() {
        if (defaultStartHour == null) {
            setDefaultStartHour(new IntegerFilter());
        }
        return defaultStartHour;
    }

    public void setDefaultStartHour(IntegerFilter defaultStartHour) {
        this.defaultStartHour = defaultStartHour;
    }

    public IntegerFilter getDefaultEndHour() {
        return defaultEndHour;
    }

    public Optional<IntegerFilter> optionalDefaultEndHour() {
        return Optional.ofNullable(defaultEndHour);
    }

    public IntegerFilter defaultEndHour() {
        if (defaultEndHour == null) {
            setDefaultEndHour(new IntegerFilter());
        }
        return defaultEndHour;
    }

    public void setDefaultEndHour(IntegerFilter defaultEndHour) {
        this.defaultEndHour = defaultEndHour;
    }

    public IntegerFilter getSlotDurationMinutes() {
        return slotDurationMinutes;
    }

    public Optional<IntegerFilter> optionalSlotDurationMinutes() {
        return Optional.ofNullable(slotDurationMinutes);
    }

    public IntegerFilter slotDurationMinutes() {
        if (slotDurationMinutes == null) {
            setSlotDurationMinutes(new IntegerFilter());
        }
        return slotDurationMinutes;
    }

    public void setSlotDurationMinutes(IntegerFilter slotDurationMinutes) {
        this.slotDurationMinutes = slotDurationMinutes;
    }

    public StringFilter getColorProgramBooking() {
        return colorProgramBooking;
    }

    public Optional<StringFilter> optionalColorProgramBooking() {
        return Optional.ofNullable(colorProgramBooking);
    }

    public StringFilter colorProgramBooking() {
        if (colorProgramBooking == null) {
            setColorProgramBooking(new StringFilter());
        }
        return colorProgramBooking;
    }

    public void setColorProgramBooking(StringFilter colorProgramBooking) {
        this.colorProgramBooking = colorProgramBooking;
    }

    public StringFilter getColorAnandKaraj() {
        return colorAnandKaraj;
    }

    public Optional<StringFilter> optionalColorAnandKaraj() {
        return Optional.ofNullable(colorAnandKaraj);
    }

    public StringFilter colorAnandKaraj() {
        if (colorAnandKaraj == null) {
            setColorAnandKaraj(new StringFilter());
        }
        return colorAnandKaraj;
    }

    public void setColorAnandKaraj(StringFilter colorAnandKaraj) {
        this.colorAnandKaraj = colorAnandKaraj;
    }

    public StringFilter getColorRosterDuty() {
        return colorRosterDuty;
    }

    public Optional<StringFilter> optionalColorRosterDuty() {
        return Optional.ofNullable(colorRosterDuty);
    }

    public StringFilter colorRosterDuty() {
        if (colorRosterDuty == null) {
            setColorRosterDuty(new StringFilter());
        }
        return colorRosterDuty;
    }

    public void setColorRosterDuty(StringFilter colorRosterDuty) {
        this.colorRosterDuty = colorRosterDuty;
    }

    public StringFilter getColorVolunteerDuty() {
        return colorVolunteerDuty;
    }

    public Optional<StringFilter> optionalColorVolunteerDuty() {
        return Optional.ofNullable(colorVolunteerDuty);
    }

    public StringFilter colorVolunteerDuty() {
        if (colorVolunteerDuty == null) {
            setColorVolunteerDuty(new StringFilter());
        }
        return colorVolunteerDuty;
    }

    public void setColorVolunteerDuty(StringFilter colorVolunteerDuty) {
        this.colorVolunteerDuty = colorVolunteerDuty;
    }

    public StringFilter getColorPalkiDispatch() {
        return colorPalkiDispatch;
    }

    public Optional<StringFilter> optionalColorPalkiDispatch() {
        return Optional.ofNullable(colorPalkiDispatch);
    }

    public StringFilter colorPalkiDispatch() {
        if (colorPalkiDispatch == null) {
            setColorPalkiDispatch(new StringFilter());
        }
        return colorPalkiDispatch;
    }

    public void setColorPalkiDispatch(StringFilter colorPalkiDispatch) {
        this.colorPalkiDispatch = colorPalkiDispatch;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final CalendarViewSettingCriteria that = (CalendarViewSettingCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(viewName, that.viewName) &&
            Objects.equals(viewType, that.viewType) &&
            Objects.equals(isDefault, that.isDefault) &&
            Objects.equals(showProgramBookings, that.showProgramBookings) &&
            Objects.equals(showAnandKarajBookings, that.showAnandKarajBookings) &&
            Objects.equals(showRosterDuties, that.showRosterDuties) &&
            Objects.equals(showVolunteerDuties, that.showVolunteerDuties) &&
            Objects.equals(showPalkiDispatch, that.showPalkiDispatch) &&
            Objects.equals(showCancelledEvents, that.showCancelledEvents) &&
            Objects.equals(defaultStartHour, that.defaultStartHour) &&
            Objects.equals(defaultEndHour, that.defaultEndHour) &&
            Objects.equals(slotDurationMinutes, that.slotDurationMinutes) &&
            Objects.equals(colorProgramBooking, that.colorProgramBooking) &&
            Objects.equals(colorAnandKaraj, that.colorAnandKaraj) &&
            Objects.equals(colorRosterDuty, that.colorRosterDuty) &&
            Objects.equals(colorVolunteerDuty, that.colorVolunteerDuty) &&
            Objects.equals(colorPalkiDispatch, that.colorPalkiDispatch) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            viewName,
            viewType,
            isDefault,
            showProgramBookings,
            showAnandKarajBookings,
            showRosterDuties,
            showVolunteerDuties,
            showPalkiDispatch,
            showCancelledEvents,
            defaultStartHour,
            defaultEndHour,
            slotDurationMinutes,
            colorProgramBooking,
            colorAnandKaraj,
            colorRosterDuty,
            colorVolunteerDuty,
            colorPalkiDispatch,
            createdBy,
            createdDate,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CalendarViewSettingCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalViewName().map(f -> "viewName=" + f + ", ").orElse("") +
            optionalViewType().map(f -> "viewType=" + f + ", ").orElse("") +
            optionalIsDefault().map(f -> "isDefault=" + f + ", ").orElse("") +
            optionalShowProgramBookings().map(f -> "showProgramBookings=" + f + ", ").orElse("") +
            optionalShowAnandKarajBookings().map(f -> "showAnandKarajBookings=" + f + ", ").orElse("") +
            optionalShowRosterDuties().map(f -> "showRosterDuties=" + f + ", ").orElse("") +
            optionalShowVolunteerDuties().map(f -> "showVolunteerDuties=" + f + ", ").orElse("") +
            optionalShowPalkiDispatch().map(f -> "showPalkiDispatch=" + f + ", ").orElse("") +
            optionalShowCancelledEvents().map(f -> "showCancelledEvents=" + f + ", ").orElse("") +
            optionalDefaultStartHour().map(f -> "defaultStartHour=" + f + ", ").orElse("") +
            optionalDefaultEndHour().map(f -> "defaultEndHour=" + f + ", ").orElse("") +
            optionalSlotDurationMinutes().map(f -> "slotDurationMinutes=" + f + ", ").orElse("") +
            optionalColorProgramBooking().map(f -> "colorProgramBooking=" + f + ", ").orElse("") +
            optionalColorAnandKaraj().map(f -> "colorAnandKaraj=" + f + ", ").orElse("") +
            optionalColorRosterDuty().map(f -> "colorRosterDuty=" + f + ", ").orElse("") +
            optionalColorVolunteerDuty().map(f -> "colorVolunteerDuty=" + f + ", ").orElse("") +
            optionalColorPalkiDispatch().map(f -> "colorPalkiDispatch=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
