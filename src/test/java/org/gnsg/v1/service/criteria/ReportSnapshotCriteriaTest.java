package org.gnsg.v1.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class ReportSnapshotCriteriaTest {

    @Test
    void newReportSnapshotCriteriaHasAllFiltersNullTest() {
        var reportSnapshotCriteria = new ReportSnapshotCriteria();
        assertThat(reportSnapshotCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void reportSnapshotCriteriaFluentMethodsCreatesFiltersTest() {
        var reportSnapshotCriteria = new ReportSnapshotCriteria();

        setAllFilters(reportSnapshotCriteria);

        assertThat(reportSnapshotCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void reportSnapshotCriteriaCopyCreatesNullFilterTest() {
        var reportSnapshotCriteria = new ReportSnapshotCriteria();
        var copy = reportSnapshotCriteria.copy();

        assertThat(reportSnapshotCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(reportSnapshotCriteria)
        );
    }

    @Test
    void reportSnapshotCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var reportSnapshotCriteria = new ReportSnapshotCriteria();
        setAllFilters(reportSnapshotCriteria);

        var copy = reportSnapshotCriteria.copy();

        assertThat(reportSnapshotCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(
                    copyFiltersAre(copy, (a, b) -> (a == null || a instanceof Boolean) ? a == b : (a != b && a.equals(b)))
                ),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(reportSnapshotCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var reportSnapshotCriteria = new ReportSnapshotCriteria();

        assertThat(reportSnapshotCriteria).hasToString("ReportSnapshotCriteria{}");
    }

    private static void setAllFilters(ReportSnapshotCriteria reportSnapshotCriteria) {
        reportSnapshotCriteria.id();
        reportSnapshotCriteria.reportType();
        reportSnapshotCriteria.reportName();
        reportSnapshotCriteria.periodStartDate();
        reportSnapshotCriteria.periodEndDate();
        reportSnapshotCriteria.generatedFor();
        reportSnapshotCriteria.exportFormat();
        reportSnapshotCriteria.totalBookings();
        reportSnapshotCriteria.totalDuties();
        reportSnapshotCriteria.totalCompletedDuties();
        reportSnapshotCriteria.totalDeclinedDuties();
        reportSnapshotCriteria.totalAbsentDuties();
        reportSnapshotCriteria.totalPaymentAmount();
        reportSnapshotCriteria.generatedAt();
        reportSnapshotCriteria.generatedBy();
        reportSnapshotCriteria.distinct();
    }

    private static Condition<ReportSnapshotCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getReportType()) &&
                condition.apply(criteria.getReportName()) &&
                condition.apply(criteria.getPeriodStartDate()) &&
                condition.apply(criteria.getPeriodEndDate()) &&
                condition.apply(criteria.getGeneratedFor()) &&
                condition.apply(criteria.getExportFormat()) &&
                condition.apply(criteria.getTotalBookings()) &&
                condition.apply(criteria.getTotalDuties()) &&
                condition.apply(criteria.getTotalCompletedDuties()) &&
                condition.apply(criteria.getTotalDeclinedDuties()) &&
                condition.apply(criteria.getTotalAbsentDuties()) &&
                condition.apply(criteria.getTotalPaymentAmount()) &&
                condition.apply(criteria.getGeneratedAt()) &&
                condition.apply(criteria.getGeneratedBy()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<ReportSnapshotCriteria> copyFiltersAre(
        ReportSnapshotCriteria copy,
        BiFunction<Object, Object, Boolean> condition
    ) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getReportType(), copy.getReportType()) &&
                condition.apply(criteria.getReportName(), copy.getReportName()) &&
                condition.apply(criteria.getPeriodStartDate(), copy.getPeriodStartDate()) &&
                condition.apply(criteria.getPeriodEndDate(), copy.getPeriodEndDate()) &&
                condition.apply(criteria.getGeneratedFor(), copy.getGeneratedFor()) &&
                condition.apply(criteria.getExportFormat(), copy.getExportFormat()) &&
                condition.apply(criteria.getTotalBookings(), copy.getTotalBookings()) &&
                condition.apply(criteria.getTotalDuties(), copy.getTotalDuties()) &&
                condition.apply(criteria.getTotalCompletedDuties(), copy.getTotalCompletedDuties()) &&
                condition.apply(criteria.getTotalDeclinedDuties(), copy.getTotalDeclinedDuties()) &&
                condition.apply(criteria.getTotalAbsentDuties(), copy.getTotalAbsentDuties()) &&
                condition.apply(criteria.getTotalPaymentAmount(), copy.getTotalPaymentAmount()) &&
                condition.apply(criteria.getGeneratedAt(), copy.getGeneratedAt()) &&
                condition.apply(criteria.getGeneratedBy(), copy.getGeneratedBy()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
