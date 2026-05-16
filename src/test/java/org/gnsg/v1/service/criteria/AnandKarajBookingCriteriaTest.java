package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AnandKarajBookingCriteriaTest {

    @Test
    void newAnandKarajBookingCriteriaHasAllFiltersNullTest() {
        var anandKarajBookingCriteria = new AnandKarajBookingCriteria();
        assertThat(anandKarajBookingCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void anandKarajBookingCriteriaFluentMethodsCreatesFiltersTest() {
        var anandKarajBookingCriteria = new AnandKarajBookingCriteria();

        setAllFilters(anandKarajBookingCriteria);

        assertThat(anandKarajBookingCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void anandKarajBookingCriteriaCopyCreatesNullFilterTest() {
        var anandKarajBookingCriteria = new AnandKarajBookingCriteria();
        var copy = anandKarajBookingCriteria.copy();

        assertThat(anandKarajBookingCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(anandKarajBookingCriteria)
        );
    }

    @Test
    void anandKarajBookingCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var anandKarajBookingCriteria = new AnandKarajBookingCriteria();
        setAllFilters(anandKarajBookingCriteria);

        var copy = anandKarajBookingCriteria.copy();

        assertThat(anandKarajBookingCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(anandKarajBookingCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var anandKarajBookingCriteria = new AnandKarajBookingCriteria();

        assertThat(anandKarajBookingCriteria).hasToString("AnandKarajBookingCriteria{}");
    }

    private static void setAllFilters(AnandKarajBookingCriteria anandKarajBookingCriteria) {
        anandKarajBookingCriteria.id();
        anandKarajBookingCriteria.referenceNo();
        anandKarajBookingCriteria.externalRefNo();
        anandKarajBookingCriteria.title();
        anandKarajBookingCriteria.anandKarajDate();
        anandKarajBookingCriteria.startTime();
        anandKarajBookingCriteria.endTime();
        anandKarajBookingCriteria.durationMinutes();
        anandKarajBookingCriteria.status();
        anandKarajBookingCriteria.contactPerson();
        anandKarajBookingCriteria.phone();
        anandKarajBookingCriteria.email();
        anandKarajBookingCriteria.locationText();
        anandKarajBookingCriteria.groomName();
        anandKarajBookingCriteria.groomFatherName();
        anandKarajBookingCriteria.groomMotherName();
        anandKarajBookingCriteria.brideName();
        anandKarajBookingCriteria.brideFatherName();
        anandKarajBookingCriteria.brideMotherName();
        anandKarajBookingCriteria.amount();
        anandKarajBookingCriteria.depositPaid();
        anandKarajBookingCriteria.balanceDue();
        anandKarajBookingCriteria.paymentStatus();
        anandKarajBookingCriteria.receiptNo();
        anandKarajBookingCriteria.sourceChannel();
        anandKarajBookingCriteria.createdDate();
        anandKarajBookingCriteria.createdBy();
        anandKarajBookingCriteria.lastModifiedDate();
        anandKarajBookingCriteria.lastModifiedBy();
        anandKarajBookingCriteria.archived();
        anandKarajBookingCriteria.locationId();
        anandKarajBookingCriteria.assignedGranthiId();
        anandKarajBookingCriteria.distinct();
    }

    private static Condition<AnandKarajBookingCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getExternalRefNo()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getAnandKarajDate()) &&
                condition.apply(criteria.getStartTime()) &&
                condition.apply(criteria.getEndTime()) &&
                condition.apply(criteria.getDurationMinutes()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getContactPerson()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getEmail()) &&
                condition.apply(criteria.getLocationText()) &&
                condition.apply(criteria.getGroomName()) &&
                condition.apply(criteria.getGroomFatherName()) &&
                condition.apply(criteria.getGroomMotherName()) &&
                condition.apply(criteria.getBrideName()) &&
                condition.apply(criteria.getBrideFatherName()) &&
                condition.apply(criteria.getBrideMotherName()) &&
                condition.apply(criteria.getAmount()) &&
                condition.apply(criteria.getDepositPaid()) &&
                condition.apply(criteria.getBalanceDue()) &&
                condition.apply(criteria.getPaymentStatus()) &&
                condition.apply(criteria.getReceiptNo()) &&
                condition.apply(criteria.getSourceChannel()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getArchived()) &&
                condition.apply(criteria.getLocationId()) &&
                condition.apply(criteria.getAssignedGranthiId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AnandKarajBookingCriteria> copyFiltersAre(
        AnandKarajBookingCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getExternalRefNo(), copy.getExternalRefNo()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getAnandKarajDate(), copy.getAnandKarajDate()) &&
                condition.apply(criteria.getStartTime(), copy.getStartTime()) &&
                condition.apply(criteria.getEndTime(), copy.getEndTime()) &&
                condition.apply(criteria.getDurationMinutes(), copy.getDurationMinutes()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getContactPerson(), copy.getContactPerson()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getEmail(), copy.getEmail()) &&
                condition.apply(criteria.getLocationText(), copy.getLocationText()) &&
                condition.apply(criteria.getGroomName(), copy.getGroomName()) &&
                condition.apply(criteria.getGroomFatherName(), copy.getGroomFatherName()) &&
                condition.apply(criteria.getGroomMotherName(), copy.getGroomMotherName()) &&
                condition.apply(criteria.getBrideName(), copy.getBrideName()) &&
                condition.apply(criteria.getBrideFatherName(), copy.getBrideFatherName()) &&
                condition.apply(criteria.getBrideMotherName(), copy.getBrideMotherName()) &&
                condition.apply(criteria.getAmount(), copy.getAmount()) &&
                condition.apply(criteria.getDepositPaid(), copy.getDepositPaid()) &&
                condition.apply(criteria.getBalanceDue(), copy.getBalanceDue()) &&
                condition.apply(criteria.getPaymentStatus(), copy.getPaymentStatus()) &&
                condition.apply(criteria.getReceiptNo(), copy.getReceiptNo()) &&
                condition.apply(criteria.getSourceChannel(), copy.getSourceChannel()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getArchived(), copy.getArchived()) &&
                condition.apply(criteria.getLocationId(), copy.getLocationId()) &&
                condition.apply(criteria.getAssignedGranthiId(), copy.getAssignedGranthiId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
