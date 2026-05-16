package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class TaskChecklistCriteriaTest {

    @Test
    void newTaskChecklistCriteriaHasAllFiltersNullTest() {
        var taskChecklistCriteria = new TaskChecklistCriteria();
        assertThat(taskChecklistCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void taskChecklistCriteriaFluentMethodsCreatesFiltersTest() {
        var taskChecklistCriteria = new TaskChecklistCriteria();

        setAllFilters(taskChecklistCriteria);

        assertThat(taskChecklistCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void taskChecklistCriteriaCopyCreatesNullFilterTest() {
        var taskChecklistCriteria = new TaskChecklistCriteria();
        var copy = taskChecklistCriteria.copy();

        assertThat(taskChecklistCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(taskChecklistCriteria)
        );
    }

    @Test
    void taskChecklistCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var taskChecklistCriteria = new TaskChecklistCriteria();
        setAllFilters(taskChecklistCriteria);

        var copy = taskChecklistCriteria.copy();

        assertThat(taskChecklistCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(taskChecklistCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var taskChecklistCriteria = new TaskChecklistCriteria();

        assertThat(taskChecklistCriteria).hasToString("TaskChecklistCriteria{}");
    }

    private static void setAllFilters(TaskChecklistCriteria taskChecklistCriteria) {
        taskChecklistCriteria.id();
        taskChecklistCriteria.referenceType();
        taskChecklistCriteria.referenceNo();
        taskChecklistCriteria.taskName();
        taskChecklistCriteria.taskCategory();
        taskChecklistCriteria.dueDate();
        taskChecklistCriteria.dueTime();
        taskChecklistCriteria.assignedTo();
        taskChecklistCriteria.status();
        taskChecklistCriteria.completedAt();
        taskChecklistCriteria.completedBy();
        taskChecklistCriteria.createdDate();
        taskChecklistCriteria.createdBy();
        taskChecklistCriteria.distinct();
    }

    private static Condition<TaskChecklistCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo()) &&
                condition.apply(criteria.getTaskName()) &&
                condition.apply(criteria.getTaskCategory()) &&
                condition.apply(criteria.getDueDate()) &&
                condition.apply(criteria.getDueTime()) &&
                condition.apply(criteria.getAssignedTo()) &&
                condition.apply(criteria.getStatus()) &&
                condition.apply(criteria.getCompletedAt()) &&
                condition.apply(criteria.getCompletedBy()) &&
                condition.apply(criteria.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<TaskChecklistCriteria> copyFiltersAre(
        TaskChecklistCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReferenceType(), copy.getReferenceType()) &&
                condition.apply(criteria.getReferenceNo(), copy.getReferenceNo()) &&
                condition.apply(criteria.getTaskName(), copy.getTaskName()) &&
                condition.apply(criteria.getTaskCategory(), copy.getTaskCategory()) &&
                condition.apply(criteria.getDueDate(), copy.getDueDate()) &&
                condition.apply(criteria.getDueTime(), copy.getDueTime()) &&
                condition.apply(criteria.getAssignedTo(), copy.getAssignedTo()) &&
                condition.apply(criteria.getStatus(), copy.getStatus()) &&
                condition.apply(criteria.getCompletedAt(), copy.getCompletedAt()) &&
                condition.apply(criteria.getCompletedBy(), copy.getCompletedBy()) &&
                condition.apply(criteria.getCreatedDate(), copy.getCreatedDate()) &&
                condition.apply(criteria.getCreatedBy(), copy.getCreatedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
