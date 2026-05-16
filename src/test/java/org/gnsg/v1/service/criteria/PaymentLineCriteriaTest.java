package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class PaymentLineCriteriaTest {

    @Test
    void newPaymentLineCriteriaHasAllFiltersNullTest() {
        var paymentLineCriteria = new PaymentLineCriteria();
        assertThat(paymentLineCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void paymentLineCriteriaFluentMethodsCreatesFiltersTest() {
        var paymentLineCriteria = new PaymentLineCriteria();

        setAllFilters(paymentLineCriteria);

        assertThat(paymentLineCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void paymentLineCriteriaCopyCreatesNullFilterTest() {
        var paymentLineCriteria = new PaymentLineCriteria();
        var copy = paymentLineCriteria.copy();

        assertThat(paymentLineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(paymentLineCriteria)
        );
    }

    @Test
    void paymentLineCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var paymentLineCriteria = new PaymentLineCriteria();
        setAllFilters(paymentLineCriteria);

        var copy = paymentLineCriteria.copy();

        assertThat(paymentLineCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(paymentLineCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var paymentLineCriteria = new PaymentLineCriteria();

        assertThat(paymentLineCriteria).hasToString("PaymentLineCriteria{}");
    }

    private static void setAllFilters(PaymentLineCriteria paymentLineCriteria) {
        paymentLineCriteria.id();
        paymentLineCriteria.lineType();
        paymentLineCriteria.lineDate();
        paymentLineCriteria.description();
        paymentLineCriteria.quantity();
        paymentLineCriteria.rate();
        paymentLineCriteria.amount();
        paymentLineCriteria.taxAmount();
        paymentLineCriteria.netAmount();
        paymentLineCriteria.visibleToGranthi();
        paymentLineCriteria.paymentBatchId();
        paymentLineCriteria.granthiId();
        paymentLineCriteria.rosterDutyId();
        paymentLineCriteria.distinct();
    }

    private static Condition<PaymentLineCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getLineType()) &&
                condition.apply(criteria.getLineDate()) &&
                condition.apply(criteria.getDescription()) &&
                condition.apply(criteria.getQuantity()) &&
                condition.apply(criteria.getRate()) &&
                condition.apply(criteria.getAmount()) &&
                condition.apply(criteria.getTaxAmount()) &&
                condition.apply(criteria.getNetAmount()) &&
                condition.apply(criteria.getVisibleToGranthi()) &&
                condition.apply(criteria.getPaymentBatchId()) &&
                condition.apply(criteria.getGranthiId()) &&
                condition.apply(criteria.getRosterDutyId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<PaymentLineCriteria> copyFiltersAre(PaymentLineCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getLineType(), copy.getLineType()) &&
                condition.apply(criteria.getLineDate(), copy.getLineDate()) &&
                condition.apply(criteria.getDescription(), copy.getDescription()) &&
                condition.apply(criteria.getQuantity(), copy.getQuantity()) &&
                condition.apply(criteria.getRate(), copy.getRate()) &&
                condition.apply(criteria.getAmount(), copy.getAmount()) &&
                condition.apply(criteria.getTaxAmount(), copy.getTaxAmount()) &&
                condition.apply(criteria.getNetAmount(), copy.getNetAmount()) &&
                condition.apply(criteria.getVisibleToGranthi(), copy.getVisibleToGranthi()) &&
                condition.apply(criteria.getPaymentBatchId(), copy.getPaymentBatchId()) &&
                condition.apply(criteria.getGranthiId(), copy.getGranthiId()) &&
                condition.apply(criteria.getRosterDutyId(), copy.getRosterDutyId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
