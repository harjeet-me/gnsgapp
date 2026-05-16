package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class DonationReceiptCriteriaTest {

    @Test
    void newDonationReceiptCriteriaHasAllFiltersNullTest() {
        var donationReceiptCriteria = new DonationReceiptCriteria();
        assertThat(donationReceiptCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void donationReceiptCriteriaFluentMethodsCreatesFiltersTest() {
        var donationReceiptCriteria = new DonationReceiptCriteria();

        setAllFilters(donationReceiptCriteria);

        assertThat(donationReceiptCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void donationReceiptCriteriaCopyCreatesNullFilterTest() {
        var donationReceiptCriteria = new DonationReceiptCriteria();
        var copy = donationReceiptCriteria.copy();

        assertThat(donationReceiptCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(donationReceiptCriteria)
        );
    }

    @Test
    void donationReceiptCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var donationReceiptCriteria = new DonationReceiptCriteria();
        setAllFilters(donationReceiptCriteria);

        var copy = donationReceiptCriteria.copy();

        assertThat(donationReceiptCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(donationReceiptCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var donationReceiptCriteria = new DonationReceiptCriteria();

        assertThat(donationReceiptCriteria).hasToString("DonationReceiptCriteria{}");
    }

    private static void setAllFilters(DonationReceiptCriteria donationReceiptCriteria) {
        donationReceiptCriteria.id();
        donationReceiptCriteria.receiptNo();
        donationReceiptCriteria.donorName();
        donationReceiptCriteria.donorPhone();
        donationReceiptCriteria.donorEmail();
        donationReceiptCriteria.donationDate();
        donationReceiptCriteria.amount();
        donationReceiptCriteria.donationCategory();
        donationReceiptCriteria.paymentMethod();
        donationReceiptCriteria.referenceType();
        donationReceiptCriteria.referenceNo();
        donationReceiptCriteria.status();
        donationReceiptCriteria.emailedAt();
        donationReceiptCriteria.issuedBy();
        donationReceiptCriteria.createdDate();
        donationReceiptCriteria.createdBy();
        donationReceiptCriteria.distinct();
    }

    private static Condition<DonationReceiptCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReceiptNo()) &&
                condition.apply(criteria.getDonorName()) &&
                condition.apply(criteria.getDonorPhone()) &&
                condition.apply(criteria.getDonorEmail()) &&
                condition.apply(criteria.getDonationDate()) &&
                condition.apply(criteria.getAmount()) &&
                condition.apply(criteria.getDonationCategory()) &&
                condition.apply(criteria.getPaymentMethod()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getEmailedAt()) &&
                condition.apply(criteria.getIssuedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<DonationReceiptCriteria> copyFiltersAre(
        DonationReceiptCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReceiptNo(), copy.getReceiptNo()) &&
                condition.apply(criteria.getDonorName(), copy.getDonorName()) &&
                condition.apply(criteria.getDonorPhone(), copy.getDonorPhone()) &&
                condition.apply(criteria.getDonorEmail(), copy.getDonorEmail()) &&
                condition.apply(criteria.getDonationDate(), copy.getDonationDate()) &&
                condition.apply(criteria.getAmount(), copy.getAmount()) &&
                condition.apply(criteria.getDonationCategory(), copy.getDonationCategory()) &&
                condition.apply(criteria.getPaymentMethod(), copy.getPaymentMethod()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getEmailedAt(), copy.getEmailedAt()) &&
                condition.apply(criteria.getIssuedBy(), copy.getIssuedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
