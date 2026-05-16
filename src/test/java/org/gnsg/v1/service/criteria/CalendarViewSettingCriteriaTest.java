package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CalendarViewSettingCriteriaTest {

    @Test
    void newCalendarViewSettingCriteriaHasAllFiltersNullTest() {
        var calendarViewSettingCriteria = new CalendarViewSettingCriteria();
        assertThat(calendarViewSettingCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void calendarViewSettingCriteriaFluentMethodsCreatesFiltersTest() {
        var calendarViewSettingCriteria = new CalendarViewSettingCriteria();

        setAllFilters(calendarViewSettingCriteria);

        assertThat(calendarViewSettingCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void calendarViewSettingCriteriaCopyCreatesNullFilterTest() {
        var calendarViewSettingCriteria = new CalendarViewSettingCriteria();
        var copy = calendarViewSettingCriteria.copy();

        assertThat(calendarViewSettingCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(calendarViewSettingCriteria)
        );
    }

    @Test
    void calendarViewSettingCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var calendarViewSettingCriteria = new CalendarViewSettingCriteria();
        setAllFilters(calendarViewSettingCriteria);

        var copy = calendarViewSettingCriteria.copy();

        assertThat(calendarViewSettingCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(calendarViewSettingCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var calendarViewSettingCriteria = new CalendarViewSettingCriteria();

        assertThat(calendarViewSettingCriteria).hasToString("CalendarViewSettingCriteria{}");
    }

    private static void setAllFilters(CalendarViewSettingCriteria calendarViewSettingCriteria) {
        calendarViewSettingCriteria.id();
        calendarViewSettingCriteria.viewName();
        calendarViewSettingCriteria.viewType();
        calendarViewSettingCriteria.isDefault();
        calendarViewSettingCriteria.showProgramBookings();
        calendarViewSettingCriteria.showAnandKarajBookings();
        calendarViewSettingCriteria.showRosterDuties();
        calendarViewSettingCriteria.showVolunteerDuties();
        calendarViewSettingCriteria.showPalkiDispatch();
        calendarViewSettingCriteria.showCancelledEvents();
        calendarViewSettingCriteria.defaultStartHour();
        calendarViewSettingCriteria.defaultEndHour();
        calendarViewSettingCriteria.slotDurationMinutes();
        calendarViewSettingCriteria.colorProgramBooking();
        calendarViewSettingCriteria.colorAnandKaraj();
        calendarViewSettingCriteria.colorRosterDuty();
        calendarViewSettingCriteria.colorVolunteerDuty();
        calendarViewSettingCriteria.colorPalkiDispatch();
        calendarViewSettingCriteria.createdBy();
        calendarViewSettingCriteria.createdDate();
        calendarViewSettingCriteria.distinct();
    }

    private static Condition<CalendarViewSettingCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getViewName()) &&
                condition.apply(criteria.getViewType()) &&
                condition.apply(criteria.getIsDefault()) &&
                condition.apply(criteria.getShowProgramBookings()) &&
                condition.apply(criteria.getShowAnandKarajBookings()) &&
                condition.apply(criteria.getShowRosterDuties()) &&
                condition.apply(criteria.getShowVolunteerDuties()) &&
                condition.apply(criteria.getShowPalkiDispatch()) &&
                condition.apply(criteria.getShowCancelledEvents()) &&
                condition.apply(criteria.getDefaultStartHour()) &&
                condition.apply(criteria.getDefaultEndHour()) &&
                condition.apply(criteria.getSlotDurationMinutes()) &&
                condition.apply(criteria.getColorProgramBooking()) &&
                condition.apply(criteria.getColorAnandKaraj()) &&
                condition.apply(criteria.getColorRosterDuty()) &&
                condition.apply(criteria.getColorVolunteerDuty()) &&
                condition.apply(criteria.getColorPalkiDispatch()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CalendarViewSettingCriteria> copyFiltersAre(
        CalendarViewSettingCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getViewName(), copy.getViewName()) &&
                condition.apply(criteria.getViewType(), copy.getViewType()) &&
                condition.apply(criteria.getIsDefault(), copy.getIsDefault()) &&
                condition.apply(criteria.getShowProgramBookings(), copy.getShowProgramBookings()) &&
                condition.apply(criteria.getShowAnandKarajBookings(), copy.getShowAnandKarajBookings()) &&
                condition.apply(criteria.getShowRosterDuties(), copy.getShowRosterDuties()) &&
                condition.apply(criteria.getShowVolunteerDuties(), copy.getShowVolunteerDuties()) &&
                condition.apply(criteria.getShowPalkiDispatch(), copy.getShowPalkiDispatch()) &&
                condition.apply(criteria.getShowCancelledEvents(), copy.getShowCancelledEvents()) &&
                condition.apply(criteria.getDefaultStartHour(), copy.getDefaultStartHour()) &&
                condition.apply(criteria.getDefaultEndHour(), copy.getDefaultEndHour()) &&
                condition.apply(criteria.getSlotDurationMinutes(), copy.getSlotDurationMinutes()) &&
                condition.apply(criteria.getColorProgramBooking(), copy.getColorProgramBooking()) &&
                condition.apply(criteria.getColorAnandKaraj(), copy.getColorAnandKaraj()) &&
                condition.apply(criteria.getColorRosterDuty(), copy.getColorRosterDuty()) &&
                condition.apply(criteria.getColorVolunteerDuty(), copy.getColorVolunteerDuty()) &&
                condition.apply(criteria.getColorPalkiDispatch(), copy.getColorPalkiDispatch()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
