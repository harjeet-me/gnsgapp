package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class VolunteerDutyCriteriaTest {

    @Test
    void newVolunteerDutyCriteriaHasAllFiltersNullTest() {
        var volunteerDutyCriteria = new VolunteerDutyCriteria();
        assertThat(volunteerDutyCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void volunteerDutyCriteriaFluentMethodsCreatesFiltersTest() {
        var volunteerDutyCriteria = new VolunteerDutyCriteria();

        setAllFilters(volunteerDutyCriteria);

        assertThat(volunteerDutyCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void volunteerDutyCriteriaCopyCreatesNullFilterTest() {
        var volunteerDutyCriteria = new VolunteerDutyCriteria();
        var copy = volunteerDutyCriteria.copy();

        assertThat(volunteerDutyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(volunteerDutyCriteria)
        );
    }

    @Test
    void volunteerDutyCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var volunteerDutyCriteria = new VolunteerDutyCriteria();
        setAllFilters(volunteerDutyCriteria);

        var copy = volunteerDutyCriteria.copy();

        assertThat(volunteerDutyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(volunteerDutyCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var volunteerDutyCriteria = new VolunteerDutyCriteria();

        assertThat(volunteerDutyCriteria).hasToString("VolunteerDutyCriteria{}");
    }

    private static void setAllFilters(VolunteerDutyCriteria volunteerDutyCriteria) {
        volunteerDutyCriteria.id();
        volunteerDutyCriteria.dutyDate();
        volunteerDutyCriteria.startTime();
        volunteerDutyCriteria.endTime();
        volunteerDutyCriteria.volunteerName();
        volunteerDutyCriteria.phone();
        volunteerDutyCriteria.email();
        volunteerDutyCriteria.dutyName();
        volunteerDutyCriteria.dutyArea();
        volunteerDutyCriteria.status();
        volunteerDutyCriteria.createdDate();
        volunteerDutyCriteria.createdBy();
        volunteerDutyCriteria.bookingId();
        volunteerDutyCriteria.anandKarajBookingId();
        volunteerDutyCriteria.distinct();
    }

    private static Condition<VolunteerDutyCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDutyDate()) &&
                condition.apply(criteria.getStartTime()) &&
                condition.apply(criteria.getEndTime()) &&
                condition.apply(criteria.getVolunteerName()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getEmail()) &&
                condition.apply(criteria.getDutyName()) &&
                condition.apply(criteria.getDutyArea()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getBookingId()) &&
                condition.apply(criteria.getAnandKarajBookingId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<VolunteerDutyCriteria> copyFiltersAre(
        VolunteerDutyCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDutyDate(), copy.getDutyDate()) &&
                condition.apply(criteria.getStartTime(), copy.getStartTime()) &&
                condition.apply(criteria.getEndTime(), copy.getEndTime()) &&
                condition.apply(criteria.getVolunteerName(), copy.getVolunteerName()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getEmail(), copy.getEmail()) &&
                condition.apply(criteria.getDutyName(), copy.getDutyName()) &&
                condition.apply(criteria.getDutyArea(), copy.getDutyArea()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getBookingId(), copy.getBookingId()) &&
                condition.apply(criteria.getAnandKarajBookingId(), copy.getAnandKarajBookingId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
