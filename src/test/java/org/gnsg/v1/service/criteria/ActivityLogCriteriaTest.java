package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ActivityLogCriteriaTest {

    @Test
    void newActivityLogCriteriaHasAllFiltersNullTest() {
        var activityLogCriteria = new ActivityLogCriteria();
        assertThat(activityLogCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void activityLogCriteriaFluentMethodsCreatesFiltersTest() {
        var activityLogCriteria = new ActivityLogCriteria();

        setAllFilters(activityLogCriteria);

        assertThat(activityLogCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void activityLogCriteriaCopyCreatesNullFilterTest() {
        var activityLogCriteria = new ActivityLogCriteria();
        var copy = activityLogCriteria.copy();

        assertThat(activityLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(activityLogCriteria)
        );
    }

    @Test
    void activityLogCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var activityLogCriteria = new ActivityLogCriteria();
        setAllFilters(activityLogCriteria);

        var copy = activityLogCriteria.copy();

        assertThat(activityLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(activityLogCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var activityLogCriteria = new ActivityLogCriteria();

        assertThat(activityLogCriteria).hasToString("ActivityLogCriteria{}");
    }

    private static void setAllFilters(ActivityLogCriteria activityLogCriteria) {
        activityLogCriteria.id();
        activityLogCriteria.referenceType();
        activityLogCriteria.referenceNo();
        activityLogCriteria.activityType();
        activityLogCriteria.performedBy();
        activityLogCriteria.performedAt();
        activityLogCriteria.createdDate();
        activityLogCriteria.distinct();
    }

    private static Condition<ActivityLogCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getActivityType()) &&
                condition.apply(criteria.getPerformedBy()) &&
                condition.apply(criteria.getPerformedAt()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ActivityLogCriteria> copyFiltersAre(ActivityLogCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getActivityType(), copy.getActivityType()) &&
                condition.apply(criteria.getPerformedBy(), copy.getPerformedBy()) &&
                condition.apply(criteria.getPerformedAt(), copy.getPerformedAt()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
