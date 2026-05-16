package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class BookingCriteriaTest {

    @Test
    void newBookingCriteriaHasAllFiltersNullTest() {
        var bookingCriteria = new BookingCriteria();
        assertThat(bookingCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void bookingCriteriaFluentMethodsCreatesFiltersTest() {
        var bookingCriteria = new BookingCriteria();

        setAllFilters(bookingCriteria);

        assertThat(bookingCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void bookingCriteriaCopyCreatesNullFilterTest() {
        var bookingCriteria = new BookingCriteria();
        var copy = bookingCriteria.copy();

        assertThat(bookingCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(bookingCriteria)
        );
    }

    @Test
    void bookingCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var bookingCriteria = new BookingCriteria();
        setAllFilters(bookingCriteria);

        var copy = bookingCriteria.copy();

        assertThat(bookingCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(bookingCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var bookingCriteria = new BookingCriteria();

        assertThat(bookingCriteria).hasToString("BookingCriteria{}");
    }

    private static void setAllFilters(BookingCriteria bookingCriteria) {
        bookingCriteria.id();
        bookingCriteria.referenceNo();
        bookingCriteria.externalRefNo();
        bookingCriteria.category();
        bookingCriteria.title();
        bookingCriteria.requesterName();
        bookingCriteria.contactPerson();
        bookingCriteria.phone();
        bookingCriteria.email();
        bookingCriteria.bookingDate();
        bookingCriteria.startTime();
        bookingCriteria.endTime();
        bookingCriteria.durationMinutes();
        bookingCriteria.status();
        bookingCriteria.locationText();
        bookingCriteria.amount();
        bookingCriteria.depositPaid();
        bookingCriteria.balanceDue();
        bookingCriteria.paymentStatus();
        bookingCriteria.receiptNo();
        bookingCriteria.sourceChannel();
        bookingCriteria.createdDate();
        bookingCriteria.createdBy();
        bookingCriteria.lastModifiedDate();
        bookingCriteria.lastModifiedBy();
        bookingCriteria.archived();
        bookingCriteria.programDefinitionId();
        bookingCriteria.locationId();
        bookingCriteria.assignedGranthiId();
        bookingCriteria.distinct();
    }

    private static Condition<BookingCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getExternalRefNo()) &&
                condition.apply(criteria.getCategory()) &&
                condition.apply(criteria.getTitle()) &&
                condition.apply(criteria.getRequesterName()) &&
                condition.apply(criteria.getContactPerson()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getEmail()) &&
                condition.apply(criteria.getBookingDate()) &&
                condition.apply(criteria.getStartTime()) &&
                condition.apply(criteria.getEndTime()) &&
                condition.apply(criteria.getDurationMinutes()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getLocationText()) &&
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
                condition.apply(criteria.getProgramDefinitionId()) &&
                condition.apply(criteria.getLocationId()) &&
                condition.apply(criteria.getAssignedGranthiId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<BookingCriteria> copyFiltersAre(BookingCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getExternalRefNo(), copy.getExternalRefNo()) &&
                condition.apply(criteria.getCategory(), copy.getCategory()) &&
                condition.apply(criteria.getTitle(), copy.getTitle()) &&
                condition.apply(criteria.getRequesterName(), copy.getRequesterName()) &&
                condition.apply(criteria.getContactPerson(), copy.getContactPerson()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getEmail(), copy.getEmail()) &&
                condition.apply(criteria.getBookingDate(), copy.getBookingDate()) &&
                condition.apply(criteria.getStartTime(), copy.getStartTime()) &&
                condition.apply(criteria.getEndTime(), copy.getEndTime()) &&
                condition.apply(criteria.getDurationMinutes(), copy.getDurationMinutes()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getLocationText(), copy.getLocationText()) &&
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
                condition.apply(criteria.getProgramDefinitionId(), copy.getProgramDefinitionId()) &&
                condition.apply(criteria.getLocationId(), copy.getLocationId()) &&
                condition.apply(criteria.getAssignedGranthiId(), copy.getAssignedGranthiId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
