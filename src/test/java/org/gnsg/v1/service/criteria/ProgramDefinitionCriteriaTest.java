package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProgramDefinitionCriteriaTest {

    @Test
    void newProgramDefinitionCriteriaHasAllFiltersNullTest() {
        var programDefinitionCriteria = new ProgramDefinitionCriteria();
        assertThat(programDefinitionCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void programDefinitionCriteriaFluentMethodsCreatesFiltersTest() {
        var programDefinitionCriteria = new ProgramDefinitionCriteria();

        setAllFilters(programDefinitionCriteria);

        assertThat(programDefinitionCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void programDefinitionCriteriaCopyCreatesNullFilterTest() {
        var programDefinitionCriteria = new ProgramDefinitionCriteria();
        var copy = programDefinitionCriteria.copy();

        assertThat(programDefinitionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(programDefinitionCriteria)
        );
    }

    @Test
    void programDefinitionCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var programDefinitionCriteria = new ProgramDefinitionCriteria();
        setAllFilters(programDefinitionCriteria);

        var copy = programDefinitionCriteria.copy();

        assertThat(programDefinitionCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(programDefinitionCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var programDefinitionCriteria = new ProgramDefinitionCriteria();

        assertThat(programDefinitionCriteria).hasToString("ProgramDefinitionCriteria{}");
    }

    private static void setAllFilters(ProgramDefinitionCriteria programDefinitionCriteria) {
        programDefinitionCriteria.id();
        programDefinitionCriteria.category();
        programDefinitionCriteria.nameEnglish();
        programDefinitionCriteria.namePunjabi();
        programDefinitionCriteria.defaultDurationMinutes();
        programDefinitionCriteria.defaultRate();
        programDefinitionCriteria.active();
        programDefinitionCriteria.distinct();
    }

    private static Condition<ProgramDefinitionCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCategory()) &&
                condition.apply(criteria.getNameEnglish()) &&
                condition.apply(criteria.getNamePunjabi()) &&
                condition.apply(criteria.getDefaultDurationMinutes()) &&
                condition.apply(criteria.getDefaultRate()) &&
                condition.apply(criteria.getActive()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProgramDefinitionCriteria> copyFiltersAre(
        ProgramDefinitionCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCategory(), copy.getCategory()) &&
                condition.apply(criteria.getNameEnglish(), copy.getNameEnglish()) &&
                condition.apply(criteria.getNamePunjabi(), copy.getNamePunjabi()) &&
                condition.apply(criteria.getDefaultDurationMinutes(), copy.getDefaultDurationMinutes()) &&
                condition.apply(criteria.getDefaultRate(), copy.getDefaultRate()) &&
                condition.apply(criteria.getActive(), copy.getActive()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
