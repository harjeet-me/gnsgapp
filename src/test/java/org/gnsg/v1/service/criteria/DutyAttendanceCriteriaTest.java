package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DutyAttendanceCriteriaTest {

    @Test
    void newDutyAttendanceCriteriaHasAllFiltersNullTest() {
        var dutyAttendanceCriteria = new DutyAttendanceCriteria();
        assertThat(dutyAttendanceCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void dutyAttendanceCriteriaFluentMethodsCreatesFiltersTest() {
        var dutyAttendanceCriteria = new DutyAttendanceCriteria();

        setAllFilters(dutyAttendanceCriteria);

        assertThat(dutyAttendanceCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void dutyAttendanceCriteriaCopyCreatesNullFilterTest() {
        var dutyAttendanceCriteria = new DutyAttendanceCriteria();
        var copy = dutyAttendanceCriteria.copy();

        assertThat(dutyAttendanceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(dutyAttendanceCriteria)
        );
    }

    @Test
    void dutyAttendanceCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var dutyAttendanceCriteria = new DutyAttendanceCriteria();
        setAllFilters(dutyAttendanceCriteria);

        var copy = dutyAttendanceCriteria.copy();

        assertThat(dutyAttendanceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(dutyAttendanceCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var dutyAttendanceCriteria = new DutyAttendanceCriteria();

        assertThat(dutyAttendanceCriteria).hasToString("DutyAttendanceCriteria{}");
    }

    private static void setAllFilters(DutyAttendanceCriteria dutyAttendanceCriteria) {
        dutyAttendanceCriteria.id();
        dutyAttendanceCriteria.attendanceDate();
        dutyAttendanceCriteria.checkInTime();
        dutyAttendanceCriteria.checkOutTime();
        dutyAttendanceCriteria.status();
        dutyAttendanceCriteria.markedBy();
        dutyAttendanceCriteria.gpsLocation();
        dutyAttendanceCriteria.createdDate();
        dutyAttendanceCriteria.createdBy();
        dutyAttendanceCriteria.rosterDutyId();
        dutyAttendanceCriteria.granthiId();
        dutyAttendanceCriteria.distinct();
    }

    private static Condition<DutyAttendanceCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getAttendanceDate()) &&
                condition.apply(criteria.getCheckInTime()) &&
                condition.apply(criteria.getCheckOutTime()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getMarkedBy()) &&
                condition.apply(criteria.getGpsLocation()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getRosterDutyId()) &&
                condition.apply(criteria.getGranthiId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DutyAttendanceCriteria> copyFiltersAre(
        DutyAttendanceCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getAttendanceDate(), copy.getAttendanceDate()) &&
                condition.apply(criteria.getCheckInTime(), copy.getCheckInTime()) &&
                condition.apply(criteria.getCheckOutTime(), copy.getCheckOutTime()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getMarkedBy(), copy.getMarkedBy()) &&
                condition.apply(criteria.getGpsLocation(), copy.getGpsLocation()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getRosterDutyId(), copy.getRosterDutyId()) &&
                condition.apply(criteria.getGranthiId(), copy.getGranthiId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
