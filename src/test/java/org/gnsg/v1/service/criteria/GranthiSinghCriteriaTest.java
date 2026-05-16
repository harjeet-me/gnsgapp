package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class GranthiSinghCriteriaTest {

    @Test
    void newGranthiSinghCriteriaHasAllFiltersNullTest() {
        var granthiSinghCriteria = new GranthiSinghCriteria();
        assertThat(granthiSinghCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void granthiSinghCriteriaFluentMethodsCreatesFiltersTest() {
        var granthiSinghCriteria = new GranthiSinghCriteria();

        setAllFilters(granthiSinghCriteria);

        assertThat(granthiSinghCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void granthiSinghCriteriaCopyCreatesNullFilterTest() {
        var granthiSinghCriteria = new GranthiSinghCriteria();
        var copy = granthiSinghCriteria.copy();

        assertThat(granthiSinghCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(granthiSinghCriteria)
        );
    }

    @Test
    void granthiSinghCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var granthiSinghCriteria = new GranthiSinghCriteria();
        setAllFilters(granthiSinghCriteria);

        var copy = granthiSinghCriteria.copy();

        assertThat(granthiSinghCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(granthiSinghCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var granthiSinghCriteria = new GranthiSinghCriteria();

        assertThat(granthiSinghCriteria).hasToString("GranthiSinghCriteria{}");
    }

    private static void setAllFilters(GranthiSinghCriteria granthiSinghCriteria) {
        granthiSinghCriteria.id();
        granthiSinghCriteria.granthiType();
        granthiSinghCriteria.employeeNo();
        granthiSinghCriteria.fullName();
        granthiSinghCriteria.displayName();
        granthiSinghCriteria.phone();
        granthiSinghCriteria.email();
        granthiSinghCriteria.emergencyContactName();
        granthiSinghCriteria.emergencyContactPhone();
        granthiSinghCriteria.defaultHourlyRate();
        granthiSinghCriteria.defaultProgramRate();
        granthiSinghCriteria.paymentMethod();
        granthiSinghCriteria.bankOrPaymentNote();
        granthiSinghCriteria.status();
        granthiSinghCriteria.createdDate();
        granthiSinghCriteria.createdBy();
        granthiSinghCriteria.lastModifiedDate();
        granthiSinghCriteria.lastModifiedBy();
        granthiSinghCriteria.distinct();
    }

    private static Condition<GranthiSinghCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getGranthiType()) &&
                condition.apply(criteria.getEmployeeNo()) &&
                condition.apply(criteria.getFullName()) &&
                condition.apply(criteria.getDisplayName()) &&
                condition.apply(criteria.getPhone()) &&
                condition.apply(criteria.getEmail()) &&
                condition.apply(criteria.getEmergencyContactName()) &&
                condition.apply(criteria.getEmergencyContactPhone()) &&
                condition.apply(criteria.getDefaultHourlyRate()) &&
                condition.apply(criteria.getDefaultProgramRate()) &&
                condition.apply(criteria.getPaymentMethod()) &&
                condition.apply(criteria.getBankOrPaymentNote()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<GranthiSinghCriteria> copyFiltersAre(
        GranthiSinghCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getGranthiType(), copy.getGranthiType()) &&
                condition.apply(criteria.getEmployeeNo(), copy.getEmployeeNo()) &&
                condition.apply(criteria.getFullName(), copy.getFullName()) &&
                condition.apply(criteria.getDisplayName(), copy.getDisplayName()) &&
                condition.apply(criteria.getPhone(), copy.getPhone()) &&
                condition.apply(criteria.getEmail(), copy.getEmail()) &&
                condition.apply(criteria.getEmergencyContactName(), copy.getEmergencyContactName()) &&
                condition.apply(criteria.getEmergencyContactPhone(), copy.getEmergencyContactPhone()) &&
                condition.apply(criteria.getDefaultHourlyRate(), copy.getDefaultHourlyRate()) &&
                condition.apply(criteria.getDefaultProgramRate(), copy.getDefaultProgramRate()) &&
                condition.apply(criteria.getPaymentMethod(), copy.getPaymentMethod()) &&
                condition.apply(criteria.getBankOrPaymentNote(), copy.getBankOrPaymentNote()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getLastModifiedDate(), copy.getLastModifiedDate()) &&
                condition.apply(criteria.getLastModifiedBy(), copy.getLastModifiedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
