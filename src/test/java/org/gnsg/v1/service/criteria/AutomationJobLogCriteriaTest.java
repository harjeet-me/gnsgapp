package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class AutomationJobLogCriteriaTest {

    @Test
    void newAutomationJobLogCriteriaHasAllFiltersNullTest() {
        var automationJobLogCriteria = new AutomationJobLogCriteria();
        assertThat(automationJobLogCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void automationJobLogCriteriaFluentMethodsCreatesFiltersTest() {
        var automationJobLogCriteria = new AutomationJobLogCriteria();

        setAllFilters(automationJobLogCriteria);

        assertThat(automationJobLogCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void automationJobLogCriteriaCopyCreatesNullFilterTest() {
        var automationJobLogCriteria = new AutomationJobLogCriteria();
        var copy = automationJobLogCriteria.copy();

        assertThat(automationJobLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(automationJobLogCriteria)
        );
    }

    @Test
    void automationJobLogCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var automationJobLogCriteria = new AutomationJobLogCriteria();
        setAllFilters(automationJobLogCriteria);

        var copy = automationJobLogCriteria.copy();

        assertThat(automationJobLogCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(automationJobLogCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var automationJobLogCriteria = new AutomationJobLogCriteria();

        assertThat(automationJobLogCriteria).hasToString("AutomationJobLogCriteria{}");
    }

    private static void setAllFilters(AutomationJobLogCriteria automationJobLogCriteria) {
        automationJobLogCriteria.id();
        automationJobLogCriteria.jobName();
        automationJobLogCriteria.jobType();
        automationJobLogCriteria.referenceType();
        automationJobLogCriteria.referenceNo();
        automationJobLogCriteria.status();
        automationJobLogCriteria.startedAt();
        automationJobLogCriteria.finishedAt();
        automationJobLogCriteria.recordsProcessed();
        automationJobLogCriteria.successCount();
        automationJobLogCriteria.failureCount();
        automationJobLogCriteria.createdDate();
        automationJobLogCriteria.createdBy();
        automationJobLogCriteria.distinct();
    }

    private static Condition<AutomationJobLogCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getJobName()) &&
                condition.apply(criteria.getJobType()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getStartedAt()) &&
                condition.apply(criteria.getFinishedAt()) &&
                condition.apply(criteria.getRecordsProcessed()) &&
                condition.apply(criteria.getSuccessCount()) &&
                condition.apply(criteria.getFailureCount()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<AutomationJobLogCriteria> copyFiltersAre(
        AutomationJobLogCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getJobName(), copy.getJobName()) &&
                condition.apply(criteria.getJobType(), copy.getJobType()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getStartedAt(), copy.getStartedAt()) &&
                condition.apply(criteria.getFinishedAt(), copy.getFinishedAt()) &&
                condition.apply(criteria.getRecordsProcessed(), copy.getRecordsProcessed()) &&
                condition.apply(criteria.getSuccessCount(), copy.getSuccessCount()) &&
                condition.apply(criteria.getFailureCount(), copy.getFailureCount()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
