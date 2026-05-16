package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.domain.enumeration.RecurrenceFrequency;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.RecurringProgram} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.RecurringProgramResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /recurring-programs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecurringProgramCriteria implements Serializable, Criteria {

    /**
     * Class for filtering BookingCategory
     */
    public static class BookingCategoryFilter extends Filter<BookingCategory> {

        public BookingCategoryFilter() {}

        public BookingCategoryFilter(BookingCategoryFilter filter) {
            super(filter);
        }

        @Override
        public BookingCategoryFilter copy() {
            return new BookingCategoryFilter(this);
        }
    }

    /**
     * Class for filtering RecurrenceFrequency
     */
    public static class RecurrenceFrequencyFilter extends Filter<RecurrenceFrequency> {

        public RecurrenceFrequencyFilter() {}

        public RecurrenceFrequencyFilter(RecurrenceFrequencyFilter filter) {
            super(filter);
        }

        @Override
        public RecurrenceFrequencyFilter copy() {
            return new RecurrenceFrequencyFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter name;

    private BookingCategoryFilter category;

    private RecurrenceFrequencyFilter frequency;

    private LocalDateFilter startDate;

    private LocalDateFilter endDate;

    private StringFilter startTime;

    private StringFilter endTime;

    private StringFilter locationText;

    private BooleanFilter autoCreateBooking;

    private LocalDateFilter nextRunDate;

    private BooleanFilter active;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private LongFilter programDefinitionId;

    private LongFilter locationId;

    private Boolean distinct;

    public RecurringProgramCriteria() {}

    public RecurringProgramCriteria(RecurringProgramCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.name = other.optionalName().map(StringFilter::copy).orElse(null);
        this.category = other.optionalCategory().map(BookingCategoryFilter::copy).orElse(null);
        this.frequency = other.optionalFrequency().map(RecurrenceFrequencyFilter::copy).orElse(null);
        this.startDate = other.optionalStartDate().map(LocalDateFilter::copy).orElse(null);
        this.endDate = other.optionalEndDate().map(LocalDateFilter::copy).orElse(null);
        this.startTime = other.optionalStartTime().map(StringFilter::copy).orElse(null);
        this.endTime = other.optionalEndTime().map(StringFilter::copy).orElse(null);
        this.locationText = other.optionalLocationText().map(StringFilter::copy).orElse(null);
        this.autoCreateBooking = other.optionalAutoCreateBooking().map(BooleanFilter::copy).orElse(null);
        this.nextRunDate = other.optionalNextRunDate().map(LocalDateFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.programDefinitionId = other.optionalProgramDefinitionId().map(LongFilter::copy).orElse(null);
        this.locationId = other.optionalLocationId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public RecurringProgramCriteria copy() {
        return new RecurringProgramCriteria(this);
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

    public StringFilter getName() {
        return name;
    }

    public Optional<StringFilter> optionalName() {
        return Optional.ofNullable(name);
    }

    public StringFilter name() {
        if (name == null) {
            setName(new StringFilter());
        }
        return name;
    }

    public void setName(StringFilter name) {
        this.name = name;
    }

    public BookingCategoryFilter getCategory() {
        return category;
    }

    public Optional<BookingCategoryFilter> optionalCategory() {
        return Optional.ofNullable(category);
    }

    public BookingCategoryFilter category() {
        if (category == null) {
            setCategory(new BookingCategoryFilter());
        }
        return category;
    }

    public void setCategory(BookingCategoryFilter category) {
        this.category = category;
    }

    public RecurrenceFrequencyFilter getFrequency() {
        return frequency;
    }

    public Optional<RecurrenceFrequencyFilter> optionalFrequency() {
        return Optional.ofNullable(frequency);
    }

    public RecurrenceFrequencyFilter frequency() {
        if (frequency == null) {
            setFrequency(new RecurrenceFrequencyFilter());
        }
        return frequency;
    }

    public void setFrequency(RecurrenceFrequencyFilter frequency) {
        this.frequency = frequency;
    }

    public LocalDateFilter getStartDate() {
        return startDate;
    }

    public Optional<LocalDateFilter> optionalStartDate() {
        return Optional.ofNullable(startDate);
    }

    public LocalDateFilter startDate() {
        if (startDate == null) {
            setStartDate(new LocalDateFilter());
        }
        return startDate;
    }

    public void setStartDate(LocalDateFilter startDate) {
        this.startDate = startDate;
    }

    public LocalDateFilter getEndDate() {
        return endDate;
    }

    public Optional<LocalDateFilter> optionalEndDate() {
        return Optional.ofNullable(endDate);
    }

    public LocalDateFilter endDate() {
        if (endDate == null) {
            setEndDate(new LocalDateFilter());
        }
        return endDate;
    }

    public void setEndDate(LocalDateFilter endDate) {
        this.endDate = endDate;
    }

    public StringFilter getStartTime() {
        return startTime;
    }

    public Optional<StringFilter> optionalStartTime() {
        return Optional.ofNullable(startTime);
    }

    public StringFilter startTime() {
        if (startTime == null) {
            setStartTime(new StringFilter());
        }
        return startTime;
    }

    public void setStartTime(StringFilter startTime) {
        this.startTime = startTime;
    }

    public StringFilter getEndTime() {
        return endTime;
    }

    public Optional<StringFilter> optionalEndTime() {
        return Optional.ofNullable(endTime);
    }

    public StringFilter endTime() {
        if (endTime == null) {
            setEndTime(new StringFilter());
        }
        return endTime;
    }

    public void setEndTime(StringFilter endTime) {
        this.endTime = endTime;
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

    public BooleanFilter getAutoCreateBooking() {
        return autoCreateBooking;
    }

    public Optional<BooleanFilter> optionalAutoCreateBooking() {
        return Optional.ofNullable(autoCreateBooking);
    }

    public BooleanFilter autoCreateBooking() {
        if (autoCreateBooking == null) {
            setAutoCreateBooking(new BooleanFilter());
        }
        return autoCreateBooking;
    }

    public void setAutoCreateBooking(BooleanFilter autoCreateBooking) {
        this.autoCreateBooking = autoCreateBooking;
    }

    public LocalDateFilter getNextRunDate() {
        return nextRunDate;
    }

    public Optional<LocalDateFilter> optionalNextRunDate() {
        return Optional.ofNullable(nextRunDate);
    }

    public LocalDateFilter nextRunDate() {
        if (nextRunDate == null) {
            setNextRunDate(new LocalDateFilter());
        }
        return nextRunDate;
    }

    public void setNextRunDate(LocalDateFilter nextRunDate) {
        this.nextRunDate = nextRunDate;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public Optional<BooleanFilter> optionalActive() {
        return Optional.ofNullable(active);
    }

    public BooleanFilter active() {
        if (active == null) {
            setActive(new BooleanFilter());
        }
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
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

    public LongFilter getProgramDefinitionId() {
        return programDefinitionId;
    }

    public Optional<LongFilter> optionalProgramDefinitionId() {
        return Optional.ofNullable(programDefinitionId);
    }

    public LongFilter programDefinitionId() {
        if (programDefinitionId == null) {
            setProgramDefinitionId(new LongFilter());
        }
        return programDefinitionId;
    }

    public void setProgramDefinitionId(LongFilter programDefinitionId) {
        this.programDefinitionId = programDefinitionId;
    }

    public LongFilter getLocationId() {
        return locationId;
    }

    public Optional<LongFilter> optionalLocationId() {
        return Optional.ofNullable(locationId);
    }

    public LongFilter locationId() {
        if (locationId == null) {
            setLocationId(new LongFilter());
        }
        return locationId;
    }

    public void setLocationId(LongFilter locationId) {
        this.locationId = locationId;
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
        final RecurringProgramCriteria that = (RecurringProgramCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(name, that.name) &&
            Objects.equals(category, that.category) &&
            Objects.equals(frequency, that.frequency) &&
            Objects.equals(startDate, that.startDate) &&
            Objects.equals(endDate, that.endDate) &&
            Objects.equals(startTime, that.startTime) &&
            Objects.equals(endTime, that.endTime) &&
            Objects.equals(locationText, that.locationText) &&
            Objects.equals(autoCreateBooking, that.autoCreateBooking) &&
            Objects.equals(nextRunDate, that.nextRunDate) &&
            Objects.equals(active, that.active) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(programDefinitionId, that.programDefinitionId) &&
            Objects.equals(locationId, that.locationId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            name,
            category,
            frequency,
            startDate,
            endDate,
            startTime,
            endTime,
            locationText,
            autoCreateBooking,
            nextRunDate,
            active,
            createdDate,
            createdBy,
            programDefinitionId,
            locationId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecurringProgramCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalName().map(f -> "name=" + f + ", ").orElse("") +
            optionalCategory().map(f -> "category=" + f + ", ").orElse("") +
            optionalFrequency().map(f -> "frequency=" + f + ", ").orElse("") +
            optionalStartDate().map(f -> "startDate=" + f + ", ").orElse("") +
            optionalEndDate().map(f -> "endDate=" + f + ", ").orElse("") +
            optionalStartTime().map(f -> "startTime=" + f + ", ").orElse("") +
            optionalEndTime().map(f -> "endTime=" + f + ", ").orElse("") +
            optionalLocationText().map(f -> "locationText=" + f + ", ").orElse("") +
            optionalAutoCreateBooking().map(f -> "autoCreateBooking=" + f + ", ").orElse("") +
            optionalNextRunDate().map(f -> "nextRunDate=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalProgramDefinitionId().map(f -> "programDefinitionId=" + f + ", ").orElse("") +
            optionalLocationId().map(f -> "locationId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
