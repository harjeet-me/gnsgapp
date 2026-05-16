package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class RosterDutyCriteriaTest {

    @Test
    void newRosterDutyCriteriaHasAllFiltersNullTest() {
        var rosterDutyCriteria = new RosterDutyCriteria();
        assertThat(rosterDutyCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void rosterDutyCriteriaFluentMethodsCreatesFiltersTest() {
        var rosterDutyCriteria = new RosterDutyCriteria();

        setAllFilters(rosterDutyCriteria);

        assertThat(rosterDutyCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void rosterDutyCriteriaCopyCreatesNullFilterTest() {
        var rosterDutyCriteria = new RosterDutyCriteria();
        var copy = rosterDutyCriteria.copy();

        assertThat(rosterDutyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(rosterDutyCriteria)
        );
    }

    @Test
    void rosterDutyCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var rosterDutyCriteria = new RosterDutyCriteria();
        setAllFilters(rosterDutyCriteria);

        var copy = rosterDutyCriteria.copy();

        assertThat(rosterDutyCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(rosterDutyCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var rosterDutyCriteria = new RosterDutyCriteria();

        assertThat(rosterDutyCriteria).hasToString("RosterDutyCriteria{}");
    }

    private static void setAllFilters(RosterDutyCriteria rosterDutyCriteria) {
        rosterDutyCriteria.id();
        rosterDutyCriteria.dutyDate();
        rosterDutyCriteria.startTime();
        rosterDutyCriteria.endTime();
        rosterDutyCriteria.dutyName();
        rosterDutyCriteria.dutyCategory();
        rosterDutyCriteria.locationText();
        rosterDutyCriteria.status();
        rosterDutyCriteria.attendanceStatus();
        rosterDutyCriteria.assignedAt();
        rosterDutyCriteria.respondedAt();
        rosterDutyCriteria.declineReason();
        rosterDutyCriteria.rateAmount();
        rosterDutyCriteria.calculatedAmount();
        rosterDutyCriteria.paymentEligible();
        rosterDutyCriteria.paymentGenerated();
        rosterDutyCriteria.createdDate();
        rosterDutyCriteria.createdBy();
        rosterDutyCriteria.lastModifiedDate();
        rosterDutyCriteria.lastModifiedBy();
        rosterDutyCriteria.archived();
        rosterDutyCriteria.assignedGranthiId();
        rosterDutyCriteria.bookingId();
        rosterDutyCriteria.anandKarajBookingId();
        rosterDutyCriteria.distinct();
    }

    private static Condition<RosterDutyCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDutyDate()) &&
                condition.apply(criteria.getStartTime()) &&
                condition.apply(criteria.getEndTime()) &&
                condition.apply(criteria.getDutyName()) &&
                condition.apply(criteria.getDutyCategory()) &&
                condition.apply(criteria.getLocationText()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getAttendanceStatus()) &&
                condition.apply(criteria.getAssignedAt()) &&
                condition.apply(criteria.getRespondedAt()) &&
                condition.apply(criteria.getDeclineReason()) &&
                condition.apply(criteria.getRateAmount()) &&
                condition.apply(criteria.getCalculatedAmount()) &&
                condition.apply(criteria.getPaymentEligible()) &&
                condition.apply(criteria.getPaymentGenerated()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getArchived()) &&
                condition.apply(criteria.getAssignedGranthiId()) &&
                condition.apply(criteria.getBookingId()) &&
                condition.apply(criteria.getAnandKarajBookingId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<RosterDutyCriteria> copyFiltersAre(RosterDutyCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDutyDate(), copy.getDutyDate()) &&
                condition.apply(criteria.getStartTime(), copy.getStartTime()) &&
                condition.apply(criteria.getEndTime(), copy.getEndTime()) &&
                condition.apply(criteria.getDutyName(), copy.getDutyName()) &&
                condition.apply(criteria.getDutyCategory(), copy.getDutyCategory()) &&
                condition.apply(criteria.getLocationText(), copy.getLocationText()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getAttendanceStatus(), copy.getAttendanceStatus()) &&
                condition.apply(criteria.getAssignedAt(), copy.getAssignedAt()) &&
                condition.apply(criteria.getRespondedAt(), copy.getRespondedAt()) &&
                condition.apply(criteria.getDeclineReason(), copy.getDeclineReason()) &&
                condition.apply(criteria.getRateAmount(), copy.getRateAmount()) &&
                condition.apply(criteria.getCalculatedAmount(), copy.getCalculatedAmount()) &&
                condition.apply(criteria.getPaymentEligible(), copy.getPaymentEligible()) &&
                condition.apply(criteria.getPaymentGenerated(), copy.getPaymentGenerated()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getArchived(), copy.getArchived()) &&
                condition.apply(criteria.getAssignedGranthiId(), copy.getAssignedGranthiId()) &&
                condition.apply(criteria.getBookingId(), copy.getBookingId()) &&
                condition.apply(criteria.getAnandKarajBookingId(), copy.getAnandKarajBookingId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
