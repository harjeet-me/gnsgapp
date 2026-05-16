package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PaymentBatchCriteriaTest {

    @Test
    void newPaymentBatchCriteriaHasAllFiltersNullTest() {
        var paymentBatchCriteria = new PaymentBatchCriteria();
        assertThat(paymentBatchCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void paymentBatchCriteriaFluentMethodsCreatesFiltersTest() {
        var paymentBatchCriteria = new PaymentBatchCriteria();

        setAllFilters(paymentBatchCriteria);

        assertThat(paymentBatchCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void paymentBatchCriteriaCopyCreatesNullFilterTest() {
        var paymentBatchCriteria = new PaymentBatchCriteria();
        var copy = paymentBatchCriteria.copy();

        assertThat(paymentBatchCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(paymentBatchCriteria)
        );
    }

    @Test
    void paymentBatchCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var paymentBatchCriteria = new PaymentBatchCriteria();
        setAllFilters(paymentBatchCriteria);

        var copy = paymentBatchCriteria.copy();

        assertThat(paymentBatchCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(paymentBatchCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var paymentBatchCriteria = new PaymentBatchCriteria();

        assertThat(paymentBatchCriteria).hasToString("PaymentBatchCriteria{}");
    }

    private static void setAllFilters(PaymentBatchCriteria paymentBatchCriteria) {
        paymentBatchCriteria.id();
        paymentBatchCriteria.batchNo();
        paymentBatchCriteria.periodStartDate();
        paymentBatchCriteria.periodEndDate();
        paymentBatchCriteria.totalLines();
        paymentBatchCriteria.totalDuties();
        paymentBatchCriteria.totalAmount();
        paymentBatchCriteria.status();
        paymentBatchCriteria.approvedBy();
        paymentBatchCriteria.approvedDate();
        paymentBatchCriteria.paidDate();
        paymentBatchCriteria.paymentMethod();
        paymentBatchCriteria.createdDate();
        paymentBatchCriteria.createdBy();
        paymentBatchCriteria.lastModifiedDate();
        paymentBatchCriteria.lastModifiedBy();
        paymentBatchCriteria.archived();
        paymentBatchCriteria.distinct();
    }

    private static Condition<PaymentBatchCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getBatchNo()) &&
                condition.apply(criteria.getPeriodStartDate()) &&
                condition.apply(criteria.getPeriodEndDate()) &&
                condition.apply(criteria.getTotalLines()) &&
                condition.apply(criteria.getTotalDuties()) &&
                condition.apply(criteria.getTotalAmount()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getApprovedBy()) &&
                condition.apply(criteria.getApprovedDate()) &&
                condition.apply(criteria.getPaidDate()) &&
                condition.apply(criteria.getPaymentMethod()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getArchived()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PaymentBatchCriteria> copyFiltersAre(
        PaymentBatchCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getBatchNo(), copy.getBatchNo()) &&
                condition.apply(criteria.getPeriodStartDate(), copy.getPeriodStartDate()) &&
                condition.apply(criteria.getPeriodEndDate(), copy.getPeriodEndDate()) &&
                condition.apply(criteria.getTotalLines(), copy.getTotalLines()) &&
                condition.apply(criteria.getTotalDuties(), copy.getTotalDuties()) &&
                condition.apply(criteria.getTotalAmount(), copy.getTotalAmount()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getApprovedBy(), copy.getApprovedBy()) &&
                condition.apply(criteria.getApprovedDate(), copy.getApprovedDate()) &&
                condition.apply(criteria.getPaidDate(), copy.getPaidDate()) &&
                condition.apply(criteria.getPaymentMethod(), copy.getPaymentMethod()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getArchived(), copy.getArchived()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
