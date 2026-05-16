package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class RecurringProgramCriteriaTest {

    @Test
    void newRecurringProgramCriteriaHasAllFiltersNullTest() {
        var recurringProgramCriteria = new RecurringProgramCriteria();
        assertThat(recurringProgramCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void recurringProgramCriteriaFluentMethodsCreatesFiltersTest() {
        var recurringProgramCriteria = new RecurringProgramCriteria();

        setAllFilters(recurringProgramCriteria);

        assertThat(recurringProgramCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void recurringProgramCriteriaCopyCreatesNullFilterTest() {
        var recurringProgramCriteria = new RecurringProgramCriteria();
        var copy = recurringProgramCriteria.copy();

        assertThat(recurringProgramCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(recurringProgramCriteria)
        );
    }

    @Test
    void recurringProgramCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var recurringProgramCriteria = new RecurringProgramCriteria();
        setAllFilters(recurringProgramCriteria);

        var copy = recurringProgramCriteria.copy();

        assertThat(recurringProgramCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(recurringProgramCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var recurringProgramCriteria = new RecurringProgramCriteria();

        assertThat(recurringProgramCriteria).hasToString("RecurringProgramCriteria{}");
    }

    private static void setAllFilters(RecurringProgramCriteria recurringProgramCriteria) {
        recurringProgramCriteria.id();
        recurringProgramCriteria.name();
        recurringProgramCriteria.category();
        recurringProgramCriteria.frequency();
        recurringProgramCriteria.startDate();
        recurringProgramCriteria.endDate();
        recurringProgramCriteria.startTime();
        recurringProgramCriteria.endTime();
        recurringProgramCriteria.locationText();
        recurringProgramCriteria.autoCreateBooking();
        recurringProgramCriteria.nextRunDate();
        recurringProgramCriteria.active();
        recurringProgramCriteria.createdDate();
        recurringProgramCriteria.createdBy();
        recurringProgramCriteria.programDefinitionId();
        recurringProgramCriteria.locationId();
        recurringProgramCriteria.distinct();
    }

    private static Condition<RecurringProgramCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getName()) &&
                condition.apply(criteria.getCategory()) &&
                condition.apply(criteria.getFrequency()) &&
                condition.apply(criteria.getStartDate()) &&
                condition.apply(criteria.getEndDate()) &&
                condition.apply(criteria.getStartTime()) &&
                condition.apply(criteria.getEndTime()) &&
                condition.apply(criteria.getLocationText()) &&
                condition.apply(criteria.getAutoCreateBooking()) &&
                condition.apply(criteria.getNextRunDate()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getProgramDefinitionId()) &&
                condition.apply(criteria.getLocationId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<RecurringProgramCriteria> copyFiltersAre(
        RecurringProgramCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getName(), copy.getName()) &&
                condition.apply(criteria.getCategory(), copy.getCategory()) &&
                condition.apply(criteria.getFrequency(), copy.getFrequency()) &&
                condition.apply(criteria.getStartDate(), copy.getStartDate()) &&
                condition.apply(criteria.getEndDate(), copy.getEndDate()) &&
                condition.apply(criteria.getStartTime(), copy.getStartTime()) &&
                condition.apply(criteria.getEndTime(), copy.getEndTime()) &&
                condition.apply(criteria.getLocationText(), copy.getLocationText()) &&
                condition.apply(criteria.getAutoCreateBooking(), copy.getAutoCreateBooking()) &&
                condition.apply(criteria.getNextRunDate(), copy.getNextRunDate()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getProgramDefinitionId(), copy.getProgramDefinitionId()) &&
                condition.apply(criteria.getLocationId(), copy.getLocationId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
