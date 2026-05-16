package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PalkiDispatchCriteriaTest {

    @Test
    void newPalkiDispatchCriteriaHasAllFiltersNullTest() {
        var palkiDispatchCriteria = new PalkiDispatchCriteria();
        assertThat(palkiDispatchCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void palkiDispatchCriteriaFluentMethodsCreatesFiltersTest() {
        var palkiDispatchCriteria = new PalkiDispatchCriteria();

        setAllFilters(palkiDispatchCriteria);

        assertThat(palkiDispatchCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void palkiDispatchCriteriaCopyCreatesNullFilterTest() {
        var palkiDispatchCriteria = new PalkiDispatchCriteria();
        var copy = palkiDispatchCriteria.copy();

        assertThat(palkiDispatchCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(palkiDispatchCriteria)
        );
    }

    @Test
    void palkiDispatchCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var palkiDispatchCriteria = new PalkiDispatchCriteria();
        setAllFilters(palkiDispatchCriteria);

        var copy = palkiDispatchCriteria.copy();

        assertThat(palkiDispatchCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(palkiDispatchCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var palkiDispatchCriteria = new PalkiDispatchCriteria();

        assertThat(palkiDispatchCriteria).hasToString("PalkiDispatchCriteria{}");
    }

    private static void setAllFilters(PalkiDispatchCriteria palkiDispatchCriteria) {
        palkiDispatchCriteria.id();
        palkiDispatchCriteria.dispatchNo();
        palkiDispatchCriteria.dispatchDate();
        palkiDispatchCriteria.pickupTime();
        palkiDispatchCriteria.returnTime();
        palkiDispatchCriteria.status();
        palkiDispatchCriteria.requesterName();
        palkiDispatchCriteria.phone();
        palkiDispatchCriteria.transportType();
        palkiDispatchCriteria.vehicleNo();
        palkiDispatchCriteria.driverName();
        palkiDispatchCriteria.driverPhone();
        palkiDispatchCriteria.dispatchedBy();
        palkiDispatchCriteria.receivedBy();
        palkiDispatchCriteria.returnedReceivedBy();
        palkiDispatchCriteria.rumaleCount();
        palkiDispatchCriteria.securityDeposit();
        palkiDispatchCriteria.damageCharge();
        palkiDispatchCriteria.createdDate();
        palkiDispatchCriteria.createdBy();
        palkiDispatchCriteria.bookingId();
        palkiDispatchCriteria.distinct();
    }

    private static Condition<PalkiDispatchCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getDispatchNo()) &&
                condition.apply(criteria.getDispatchDate()) &&
                condition.apply(criteria.getPickupTime()) &&
                condition.apply(criteria.getReturnTime()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getRequesterName()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getTransportType()) &&
                condition.apply(criteria.getVehicleNo()) &&
                condition.apply(criteria.getDriverName()) &&
                condition.apply(criteria.getDriverPhone()) &&
                condition.apply(criteria.getDispatchedBy()) &&
                condition.apply(criteria.getReceivedBy()) &&
                condition.apply(criteria.getReturnedReceivedBy()) &&
                condition.apply(criteria.getRumaleCount()) &&
                condition.apply(criteria.getSecurityDeposit()) &&
                condition.apply(criteria.getDamageCharge()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getBookingId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PalkiDispatchCriteria> copyFiltersAre(
        PalkiDispatchCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getDispatchNo(), copy.getDispatchNo()) &&
                condition.apply(criteria.getDispatchDate(), copy.getDispatchDate()) &&
                condition.apply(criteria.getPickupTime(), copy.getPickupTime()) &&
                condition.apply(criteria.getReturnTime(), copy.getReturnTime()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getRequesterName(), copy.getRequesterName()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getTransportType(), copy.getTransportType()) &&
                condition.apply(criteria.getVehicleNo(), copy.getVehicleNo()) &&
                condition.apply(criteria.getDriverName(), copy.getDriverName()) &&
                condition.apply(criteria.getDriverPhone(), copy.getDriverPhone()) &&
                condition.apply(criteria.getDispatchedBy(), copy.getDispatchedBy()) &&
                condition.apply(criteria.getReceivedBy(), copy.getReceivedBy()) &&
                condition.apply(criteria.getReturnedReceivedBy(), copy.getReturnedReceivedBy()) &&
                condition.apply(criteria.getRumaleCount(), copy.getRumaleCount()) &&
                condition.apply(criteria.getSecurityDeposit(), copy.getSecurityDeposit()) &&
                condition.apply(criteria.getDamageCharge(), copy.getDamageCharge()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getBookingId(), copy.getBookingId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
