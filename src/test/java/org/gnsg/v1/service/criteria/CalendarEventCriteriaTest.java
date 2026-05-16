package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CalendarEventCriteriaTest {

    @Test
    void newCalendarEventCriteriaHasAllFiltersNullTest() {
        var calendarEventCriteria = new CalendarEventCriteria();
        assertThat(calendarEventCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void calendarEventCriteriaFluentMethodsCreatesFiltersTest() {
        var calendarEventCriteria = new CalendarEventCriteria();

        setAllFilters(calendarEventCriteria);

        assertThat(calendarEventCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void calendarEventCriteriaCopyCreatesNullFilterTest() {
        var calendarEventCriteria = new CalendarEventCriteria();
        var copy = calendarEventCriteria.copy();

        assertThat(calendarEventCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(calendarEventCriteria)
        );
    }

    @Test
    void calendarEventCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var calendarEventCriteria = new CalendarEventCriteria();
        setAllFilters(calendarEventCriteria);

        var copy = calendarEventCriteria.copy();

        assertThat(calendarEventCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(calendarEventCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var calendarEventCriteria = new CalendarEventCriteria();

        assertThat(calendarEventCriteria).hasToString("CalendarEventCriteria{}");
    }

    private static void setAllFilters(CalendarEventCriteria calendarEventCriteria) {
        calendarEventCriteria.id();
        calendarEventCriteria.eventType();
        calendarEventCriteria.referenceType();
        calendarEventCriteria.referenceNo();
        calendarEventCriteria.title();
        calendarEventCriteria.startDateTime();
        calendarEventCriteria.endDateTime();
        calendarEventCriteria.allDay();
        calendarEventCriteria.locationText();
        calendarEventCriteria.status();
        calendarEventCriteria.colorCode();
        calendarEventCriteria.displayOrder();
        calendarEventCriteria.isPrivate();
        calendarEventCriteria.visibleToPublic();
        calendarEventCriteria.visibleToGranthi();
        calendarEventCriteria.createdDate();
        calendarEventCriteria.lastModifiedDate();
        calendarEventCriteria.bookingId();
        calendarEventCriteria.anandKarajBookingId();
        calendarEventCriteria.rosterDutyId();
        calendarEventCriteria.distinct();
    }

    private static Condition<CalendarEventCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getEventType()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getStartDateTime()) &&
                condition.apply(criteria.getEndDateTime()) &&
                condition.apply(criteria.getAllDay()) &&
                condition.apply(criteria.getLocationText()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getColorCode()) &&
                condition.apply(criteria.getDisplayOrder()) &&
                condition.apply(criteria.getIsPrivate()) &&
                condition.apply(criteria.getVisibleToPublic()) &&
                condition.apply(criteria.getVisibleToGranthi()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getBookingId()) &&
                condition.apply(criteria.getAnandKarajBookingId()) &&
                condition.apply(criteria.getRosterDutyId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CalendarEventCriteria> copyFiltersAre(
        CalendarEventCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getEventType(), copy.getEventType()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getStartDateTime(), copy.getStartDateTime()) &&
                condition.apply(criteria.getEndDateTime(), copy.getEndDateTime()) &&
                condition.apply(criteria.getAllDay(), copy.getAllDay()) &&
                condition.apply(criteria.getLocationText(), copy.getLocationText()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getColorCode(), copy.getColorCode()) &&
                condition.apply(criteria.getDisplayOrder(), copy.getDisplayOrder()) &&
                condition.apply(criteria.getIsPrivate(), copy.getIsPrivate()) &&
                condition.apply(criteria.getVisibleToPublic(), copy.getVisibleToPublic()) &&
                condition.apply(criteria.getVisibleToGranthi(), copy.getVisibleToGranthi()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getBookingId(), copy.getBookingId()) &&
                condition.apply(criteria.getAnandKarajBookingId(), copy.getAnandKarajBookingId()) &&
                condition.apply(criteria.getRosterDutyId(), copy.getRosterDutyId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
