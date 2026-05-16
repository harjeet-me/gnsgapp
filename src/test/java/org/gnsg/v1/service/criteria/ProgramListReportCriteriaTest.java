package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ProgramListReportCriteriaTest {

    @Test
    void newProgramListReportCriteriaHasAllFiltersNullTest() {
        var programListReportCriteria = new ProgramListReportCriteria();
        assertThat(programListReportCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void programListReportCriteriaFluentMethodsCreatesFiltersTest() {
        var programListReportCriteria = new ProgramListReportCriteria();

        setAllFilters(programListReportCriteria);

        assertThat(programListReportCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void programListReportCriteriaCopyCreatesNullFilterTest() {
        var programListReportCriteria = new ProgramListReportCriteria();
        var copy = programListReportCriteria.copy();

        assertThat(programListReportCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(programListReportCriteria)
        );
    }

    @Test
    void programListReportCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var programListReportCriteria = new ProgramListReportCriteria();
        setAllFilters(programListReportCriteria);

        var copy = programListReportCriteria.copy();

        assertThat(programListReportCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(programListReportCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var programListReportCriteria = new ProgramListReportCriteria();

        assertThat(programListReportCriteria).hasToString("ProgramListReportCriteria{}");
    }

    private static void setAllFilters(ProgramListReportCriteria programListReportCriteria) {
        programListReportCriteria.id();
        programListReportCriteria.reportName();
        programListReportCriteria.reportType();
        programListReportCriteria.periodStartDate();
        programListReportCriteria.periodEndDate();
        programListReportCriteria.generatedAt();
        programListReportCriteria.generatedBy();
        programListReportCriteria.exportFormat();
        programListReportCriteria.totalPrograms();
        programListReportCriteria.totalAnandKaraj();
        programListReportCriteria.totalFuneral();
        programListReportCriteria.totalAkhandPath();
        programListReportCriteria.totalSehajPath();
        programListReportCriteria.includedCategories();
        programListReportCriteria.includedLocations();
        programListReportCriteria.includedGranthis();
        programListReportCriteria.distinct();
    }

    private static Condition<ProgramListReportCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReportName()) &&
                condition.apply(criteria.getReportType()) &&
                condition.apply(criteria.getPeriodStartDate()) &&
                condition.apply(criteria.getPeriodEndDate()) &&
                condition.apply(criteria.getGeneratedAt()) &&
                condition.apply(criteria.getGeneratedBy()) &&
                condition.apply(criteria.getExportFormat()) &&
                condition.apply(criteria.getTotalPrograms()) &&
                condition.apply(criteria.getTotalAnandKaraj()) &&
                condition.apply(criteria.getTotalFuneral()) &&
                condition.apply(criteria.getTotalAkhandPath()) &&
                condition.apply(criteria.getTotalSehajPath()) &&
                condition.apply(criteria.getIncludedCategories()) &&
                condition.apply(criteria.getIncludedLocations()) &&
                condition.apply(criteria.getIncludedGranthis()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ProgramListReportCriteria> copyFiltersAre(
        ProgramListReportCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReportName(), copy.getReportName()) &&
                condition.apply(criteria.getReportType(), copy.getReportType()) &&
                condition.apply(criteria.getPeriodStartDate(), copy.getPeriodStartDate()) &&
                condition.apply(criteria.getPeriodEndDate(), copy.getPeriodEndDate()) &&
                condition.apply(criteria.getGeneratedAt(), copy.getGeneratedAt()) &&
                condition.apply(criteria.getGeneratedBy(), copy.getGeneratedBy()) &&
                condition.apply(criteria.getExportFormat(), copy.getExportFormat()) &&
                condition.apply(criteria.getTotalPrograms(), copy.getTotalPrograms()) &&
                condition.apply(criteria.getTotalAnandKaraj(), copy.getTotalAnandKaraj()) &&
                condition.apply(criteria.getTotalFuneral(), copy.getTotalFuneral()) &&
                condition.apply(criteria.getTotalAkhandPath(), copy.getTotalAkhandPath()) &&
                condition.apply(criteria.getTotalSehajPath(), copy.getTotalSehajPath()) &&
                condition.apply(criteria.getIncludedCategories(), copy.getIncludedCategories()) &&
                condition.apply(criteria.getIncludedLocations(), copy.getIncludedLocations()) &&
                condition.apply(criteria.getIncludedGranthis(), copy.getIncludedGranthis()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
