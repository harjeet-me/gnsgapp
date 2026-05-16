package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.CalendarEventType;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.CalendarEvent} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.CalendarEventResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /calendar-events?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CalendarEventCriteria implements Serializable, Criteria {

    /**
     * Class for filtering CalendarEventType
     */
    public static class CalendarEventTypeFilter extends Filter<CalendarEventType> {

        public CalendarEventTypeFilter() {}

        public CalendarEventTypeFilter(CalendarEventTypeFilter filter) {
            super(filter);
        }

        @Override
        public CalendarEventTypeFilter copy() {
            return new CalendarEventTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private CalendarEventTypeFilter eventType;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private StringFilter title;

    private ZonedDateTimeFilter startDateTime;

    private ZonedDateTimeFilter endDateTime;

    private BooleanFilter allDay;

    private StringFilter locationText;

    private StringFilter status;

    private StringFilter colorCode;

    private IntegerFilter displayOrder;

    private BooleanFilter isPrivate;

    private BooleanFilter visibleToPublic;

    private BooleanFilter visibleToGranthi;

    private InstantFilter createdDate;

    private InstantFilter lastModifiedDate;

    private LongFilter bookingId;

    private LongFilter anandKarajBookingId;

    private LongFilter rosterDutyId;

    private Boolean distinct;

    public CalendarEventCriteria() {}

    public CalendarEventCriteria(CalendarEventCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.eventType = other.optionalEventType().map(CalendarEventTypeFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.startDateTime = other.optionalStartDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.endDateTime = other.optionalEndDateTime().map(ZonedDateTimeFilter::copy).orElse(null);
        this.allDay = other.optionalAllDay().map(BooleanFilter::copy).orElse(null);
        this.locationText = other.optionalLocationText().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(StringFilter::copy).orElse(null);
        this.colorCode = other.optionalColorCode().map(StringFilter::copy).orElse(null);
        this.displayOrder = other.optionalDisplayOrder().map(IntegerFilter::copy).orElse(null);
        this.isPrivate = other.optionalIsPrivate().map(BooleanFilter::copy).orElse(null);
        this.visibleToPublic = other.optionalVisibleToPublic().map(BooleanFilter::copy).orElse(null);
        this.visibleToGranthi = other.optionalVisibleToGranthi().map(BooleanFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.bookingId = other.optionalBookingId().map(LongFilter::copy).orElse(null);
        this.anandKarajBookingId = other.optionalAnandKarajBookingId().map(LongFilter::copy).orElse(null);
        this.rosterDutyId = other.optionalRosterDutyId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public CalendarEventCriteria copy() {
        return new CalendarEventCriteria(this);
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

    public CalendarEventTypeFilter getEventType() {
        return eventType;
    }

    public Optional<CalendarEventTypeFilter> optionalEventType() {
        return Optional.ofNullable(eventType);
    }

    public CalendarEventTypeFilter eventType() {
        if (eventType == null) {
            setEventType(new CalendarEventTypeFilter());
        }
        return eventType;
    }

    public void setEventType(CalendarEventTypeFilter eventType) {
        this.eventType = eventType;
    }

    public StringFilter getReferenceType() {
        return referenceType;
    }

    public Optional<StringFilter> optionalReferenceType() {
        return Optional.ofNullable(referenceType);
    }

    public StringFilter referenceType() {
        if (referenceType == null) {
            setReferenceType(new StringFilter());
        }
        return referenceType;
    }

    public void setReferenceType(StringFilter referenceType) {
        this.referenceType = referenceType;
    }

    public StringFilter getReferenceNo() {
        return referenceNo;
    }

    public Optional<StringFilter> optionalReferenceNo() {
        return Optional.ofNullable(referenceNo);
    }

    public StringFilter referenceNo() {
        if (referenceNo == null) {
            setReferenceNo(new StringFilter());
        }
        return referenceNo;
    }

    public void setReferenceNo(StringFilter referenceNo) {
        this.referenceNo = referenceNo;
    }

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
    }

    public ZonedDateTimeFilter getStartDateTime() {
        return startDateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalStartDateTime() {
        return Optional.ofNullable(startDateTime);
    }

    public ZonedDateTimeFilter startDateTime() {
        if (startDateTime == null) {
            setStartDateTime(new ZonedDateTimeFilter());
        }
        return startDateTime;
    }

    public void setStartDateTime(ZonedDateTimeFilter startDateTime) {
        this.startDateTime = startDateTime;
    }

    public ZonedDateTimeFilter getEndDateTime() {
        return endDateTime;
    }

    public Optional<ZonedDateTimeFilter> optionalEndDateTime() {
        return Optional.ofNullable(endDateTime);
    }

    public ZonedDateTimeFilter endDateTime() {
        if (endDateTime == null) {
            setEndDateTime(new ZonedDateTimeFilter());
        }
        return endDateTime;
    }

    public void setEndDateTime(ZonedDateTimeFilter endDateTime) {
        this.endDateTime = endDateTime;
    }

    public BooleanFilter getAllDay() {
        return allDay;
    }

    public Optional<BooleanFilter> optionalAllDay() {
        return Optional.ofNullable(allDay);
    }

    public BooleanFilter allDay() {
        if (allDay == null) {
            setAllDay(new BooleanFilter());
        }
        return allDay;
    }

    public void setAllDay(BooleanFilter allDay) {
        this.allDay = allDay;
    }

    public StringFilter getLocationText() {
        return locationText;
    }

    public Optional<StringFilter> optionalLocationText() {
        return Optional.ofNullable(locationText);
    }

    public StringFilter locationText() {
        if (locationText == null) {
            setLocationText(new StringFilter());
        }
        return locationText;
    }

    public void setLocationText(StringFilter locationText) {
        this.locationText = locationText;
    }

    public StringFilter getStatus() {
        return status;
    }

    public Optional<StringFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public StringFilter status() {
        if (status == null) {
            setStatus(new StringFilter());
        }
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public StringFilter getColorCode() {
        return colorCode;
    }

    public Optional<StringFilter> optionalColorCode() {
        return Optional.ofNullable(colorCode);
    }

    public StringFilter colorCode() {
        if (colorCode == null) {
            setColorCode(new StringFilter());
        }
        return colorCode;
    }

    public void setColorCode(StringFilter colorCode) {
        this.colorCode = colorCode;
    }

    public IntegerFilter getDisplayOrder() {
        return displayOrder;
    }

    public Optional<IntegerFilter> optionalDisplayOrder() {
        return Optional.ofNullable(displayOrder);
    }

    public IntegerFilter displayOrder() {
        if (displayOrder == null) {
            setDisplayOrder(new IntegerFilter());
        }
        return displayOrder;
    }

    public void setDisplayOrder(IntegerFilter displayOrder) {
        this.displayOrder = displayOrder;
    }

    public BooleanFilter getIsPrivate() {
        return isPrivate;
    }

    public Optional<BooleanFilter> optionalIsPrivate() {
        return Optional.ofNullable(isPrivate);
    }

    public BooleanFilter isPrivate() {
        if (isPrivate == null) {
            setIsPrivate(new BooleanFilter());
        }
        return isPrivate;
    }

    public void setIsPrivate(BooleanFilter isPrivate) {
        this.isPrivate = isPrivate;
    }

    public BooleanFilter getVisibleToPublic() {
        return visibleToPublic;
    }

    public Optional<BooleanFilter> optionalVisibleToPublic() {
        return Optional.ofNullable(visibleToPublic);
    }

    public BooleanFilter visibleToPublic() {
        if (visibleToPublic == null) {
            setVisibleToPublic(new BooleanFilter());
        }
        return visibleToPublic;
    }

    public void setVisibleToPublic(BooleanFilter visibleToPublic) {
        this.visibleToPublic = visibleToPublic;
    }

    public BooleanFilter getVisibleToGranthi() {
        return visibleToGranthi;
    }

    public Optional<BooleanFilter> optionalVisibleToGranthi() {
        return Optional.ofNullable(visibleToGranthi);
    }

    public BooleanFilter visibleToGranthi() {
        if (visibleToGranthi == null) {
            setVisibleToGranthi(new BooleanFilter());
        }
        return visibleToGranthi;
    }

    public void setVisibleToGranthi(BooleanFilter visibleToGranthi) {
        this.visibleToGranthi = visibleToGranthi;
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

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public LongFilter getBookingId() {
        return bookingId;
    }

    public Optional<LongFilter> optionalBookingId() {
        return Optional.ofNullable(bookingId);
    }

    public LongFilter bookingId() {
        if (bookingId == null) {
            setBookingId(new LongFilter());
        }
        return bookingId;
    }

    public void setBookingId(LongFilter bookingId) {
        this.bookingId = bookingId;
    }

    public LongFilter getAnandKarajBookingId() {
        return anandKarajBookingId;
    }

    public Optional<LongFilter> optionalAnandKarajBookingId() {
        return Optional.ofNullable(anandKarajBookingId);
    }

    public LongFilter anandKarajBookingId() {
        if (anandKarajBookingId == null) {
            setAnandKarajBookingId(new LongFilter());
        }
        return anandKarajBookingId;
    }

    public void setAnandKarajBookingId(LongFilter anandKarajBookingId) {
        this.anandKarajBookingId = anandKarajBookingId;
    }

    public LongFilter getRosterDutyId() {
        return rosterDutyId;
    }

    public Optional<LongFilter> optionalRosterDutyId() {
        return Optional.ofNullable(rosterDutyId);
    }

    public LongFilter rosterDutyId() {
        if (rosterDutyId == null) {
            setRosterDutyId(new LongFilter());
        }
        return rosterDutyId;
    }

    public void setRosterDutyId(LongFilter rosterDutyId) {
        this.rosterDutyId = rosterDutyId;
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
        final CalendarEventCriteria that = (CalendarEventCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(eventType, that.eventType) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(title, that.title) &&
            Objects.equals(startDateTime, that.startDateTime) &&
            Objects.equals(endDateTime, that.endDateTime) &&
            Objects.equals(allDay, that.allDay) &&
            Objects.equals(locationText, that.locationText) &&
            Objects.equals(status, that.status) &&
            Objects.equals(colorCode, that.colorCode) &&
            Objects.equals(displayOrder, that.displayOrder) &&
            Objects.equals(isPrivate, that.isPrivate) &&
            Objects.equals(visibleToPublic, that.visibleToPublic) &&
            Objects.equals(visibleToGranthi, that.visibleToGranthi) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(bookingId, that.bookingId) &&
            Objects.equals(anandKarajBookingId, that.anandKarajBookingId) &&
            Objects.equals(rosterDutyId, that.rosterDutyId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            eventType,
            referenceType,
            referenceNo,
            title,
            startDateTime,
            endDateTime,
            allDay,
            locationText,
            status,
            colorCode,
            displayOrder,
            isPrivate,
            visibleToPublic,
            visibleToGranthi,
            createdDate,
            lastModifiedDate,
            bookingId,
            anandKarajBookingId,
            rosterDutyId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CalendarEventCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalEventType().map(f -> "eventType=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalStartDateTime().map(f -> "startDateTime=" + f + ", ").orElse("") +
            optionalEndDateTime().map(f -> "endDateTime=" + f + ", ").orElse("") +
            optionalAllDay().map(f -> "allDay=" + f + ", ").orElse("") +
            optionalLocationText().map(f -> "locationText=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalColorCode().map(f -> "colorCode=" + f + ", ").orElse("") +
            optionalDisplayOrder().map(f -> "displayOrder=" + f + ", ").orElse("") +
            optionalIsPrivate().map(f -> "isPrivate=" + f + ", ").orElse("") +
            optionalVisibleToPublic().map(f -> "visibleToPublic=" + f + ", ").orElse("") +
            optionalVisibleToGranthi().map(f -> "visibleToGranthi=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalBookingId().map(f -> "bookingId=" + f + ", ").orElse("") +
            optionalAnandKarajBookingId().map(f -> "anandKarajBookingId=" + f + ", ").orElse("") +
            optionalRosterDutyId().map(f -> "rosterDutyId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
