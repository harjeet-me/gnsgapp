package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class GranthiPortalPreferenceCriteriaTest {

    @Test
    void newGranthiPortalPreferenceCriteriaHasAllFiltersNullTest() {
        var granthiPortalPreferenceCriteria = new GranthiPortalPreferenceCriteria();
        assertThat(granthiPortalPreferenceCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void granthiPortalPreferenceCriteriaFluentMethodsCreatesFiltersTest() {
        var granthiPortalPreferenceCriteria = new GranthiPortalPreferenceCriteria();

        setAllFilters(granthiPortalPreferenceCriteria);

        assertThat(granthiPortalPreferenceCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void granthiPortalPreferenceCriteriaCopyCreatesNullFilterTest() {
        var granthiPortalPreferenceCriteria = new GranthiPortalPreferenceCriteria();
        var copy = granthiPortalPreferenceCriteria.copy();

        assertThat(granthiPortalPreferenceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(granthiPortalPreferenceCriteria)
        );
    }

    @Test
    void granthiPortalPreferenceCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var granthiPortalPreferenceCriteria = new GranthiPortalPreferenceCriteria();
        setAllFilters(granthiPortalPreferenceCriteria);

        var copy = granthiPortalPreferenceCriteria.copy();

        assertThat(granthiPortalPreferenceCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(granthiPortalPreferenceCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var granthiPortalPreferenceCriteria = new GranthiPortalPreferenceCriteria();

        assertThat(granthiPortalPreferenceCriteria).hasToString("GranthiPortalPreferenceCriteria{}");
    }

    private static void setAllFilters(GranthiPortalPreferenceCriteria granthiPortalPreferenceCriteria) {
        granthiPortalPreferenceCriteria.id();
        granthiPortalPreferenceCriteria.loginEmail();
        granthiPortalPreferenceCriteria.allowEmailNotification();
        granthiPortalPreferenceCriteria.allowSmsNotification();
        granthiPortalPreferenceCriteria.allowWhatsappNotification();
        granthiPortalPreferenceCriteria.showUpcomingPayments();
        granthiPortalPreferenceCriteria.granthiId();
        granthiPortalPreferenceCriteria.distinct();
    }

    private static Condition<GranthiPortalPreferenceCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getLoginEmail()) &&
                condition.apply(criteria.getAllowEmailNotification()) &&
                condition.apply(criteria.getAllowSmsNotification()) &&
                condition.apply(criteria.getAllowWhatsappNotification()) &&
                condition.apply(criteria.getShowUpcomingPayments()) &&
                condition.apply(criteria.getGranthiId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<GranthiPortalPreferenceCriteria> copyFiltersAre(
        GranthiPortalPreferenceCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getLoginEmail(), copy.getLoginEmail()) &&
                condition.apply(criteria.getAllowEmailNotification(), copy.getAllowEmailNotification()) &&
                condition.apply(criteria.getAllowSmsNotification(), copy.getAllowSmsNotification()) &&
                condition.apply(criteria.getAllowWhatsappNotification(), copy.getAllowWhatsappNotification()) &&
                condition.apply(criteria.getShowUpcomingPayments(), copy.getShowUpcomingPayments()) &&
                condition.apply(criteria.getGranthiId(), copy.getGranthiId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
