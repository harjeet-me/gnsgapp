package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.ReportSnapshot} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.ReportSnapshotResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /report-snapshots?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportSnapshotCriteria implements Serializable, Criteria {

    /**
     * Class for filtering ReportType
     */
    public static class ReportTypeFilter extends Filter<ReportType> {

        public ReportTypeFilter() {}

        public ReportTypeFilter(ReportTypeFilter filter) {
            super(filter);
        }

        @Override
        public ReportTypeFilter copy() {
            return new ReportTypeFilter(this);
        }
    }

    /**
     * Class for filtering ExportFormat
     */
    public static class ExportFormatFilter extends Filter<ExportFormat> {

        public ExportFormatFilter() {}

        public ExportFormatFilter(ExportFormatFilter filter) {
            super(filter);
        }

        @Override
        public ExportFormatFilter copy() {
            return new ExportFormatFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private ReportTypeFilter reportType;

    private StringFilter reportName;

    private LocalDateFilter periodStartDate;

    private LocalDateFilter periodEndDate;

    private StringFilter generatedFor;

    private ExportFormatFilter exportFormat;

    private IntegerFilter totalBookings;

    private IntegerFilter totalDuties;

    private IntegerFilter totalCompletedDuties;

    private IntegerFilter totalDeclinedDuties;

    private IntegerFilter totalAbsentDuties;

    private BigDecimalFilter totalPaymentAmount;

    private InstantFilter generatedAt;

    private StringFilter generatedBy;

    private Boolean distinct;

    public ReportSnapshotCriteria() {}

    public ReportSnapshotCriteria(ReportSnapshotCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.reportType = other.optionalReportType().map(ReportTypeFilter::copy).orElse(null);
        this.reportName = other.optionalReportName().map(StringFilter::copy).orElse(null);
        this.periodStartDate = other.optionalPeriodStartDate().map(LocalDateFilter::copy).orElse(null);
        this.periodEndDate = other.optionalPeriodEndDate().map(LocalDateFilter::copy).orElse(null);
        this.generatedFor = other.optionalGeneratedFor().map(StringFilter::copy).orElse(null);
        this.exportFormat = other.optionalExportFormat().map(ExportFormatFilter::copy).orElse(null);
        this.totalBookings = other.optionalTotalBookings().map(IntegerFilter::copy).orElse(null);
        this.totalDuties = other.optionalTotalDuties().map(IntegerFilter::copy).orElse(null);
        this.totalCompletedDuties = other.optionalTotalCompletedDuties().map(IntegerFilter::copy).orElse(null);
        this.totalDeclinedDuties = other.optionalTotalDeclinedDuties().map(IntegerFilter::copy).orElse(null);
        this.totalAbsentDuties = other.optionalTotalAbsentDuties().map(IntegerFilter::copy).orElse(null);
        this.totalPaymentAmount = other.optionalTotalPaymentAmount().map(BigDecimalFilter::copy).orElse(null);
        this.generatedAt = other.optionalGeneratedAt().map(InstantFilter::copy).orElse(null);
        this.generatedBy = other.optionalGeneratedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ReportSnapshotCriteria copy() {
        return new ReportSnapshotCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public ReportTypeFilter getReportType() {
        return reportType;
    }

    public Optional<ReportTypeFilter> optionalReportType() {
        return Optional.ofNullable(reportType);
    }

    public ReportTypeFilter reportType() {
        if (reportType == null) {
            setReportType(new ReportTypeFilter());
        }
        return reportType;
    }

    public void setReportType(ReportTypeFilter reportType) {
        this.reportType = reportType;
    }

    public StringFilter getReportName() {
        return reportName;
    }

    public Optional<StringFilter> optionalReportName() {
        return Optional.ofNullable(reportName);
    }

    public StringFilter reportName() {
        if (reportName == null) {
            setReportName(new StringFilter());
        }
        return reportName;
    }

    public void setReportName(StringFilter reportName) {
        this.reportName = reportName;
    }

    public LocalDateFilter getPeriodStartDate() {
        return periodStartDate;
    }

    public Optional<LocalDateFilter> optionalPeriodStartDate() {
        return Optional.ofNullable(periodStartDate);
    }

    public LocalDateFilter periodStartDate() {
        if (periodStartDate == null) {
            setPeriodStartDate(new LocalDateFilter());
        }
        return periodStartDate;
    }

    public void setPeriodStartDate(LocalDateFilter periodStartDate) {
        this.periodStartDate = periodStartDate;
    }

    public LocalDateFilter getPeriodEndDate() {
        return periodEndDate;
    }

    public Optional<LocalDateFilter> optionalPeriodEndDate() {
        return Optional.ofNullable(periodEndDate);
    }

    public LocalDateFilter periodEndDate() {
        if (periodEndDate == null) {
            setPeriodEndDate(new LocalDateFilter());
        }
        return periodEndDate;
    }

    public void setPeriodEndDate(LocalDateFilter periodEndDate) {
        this.periodEndDate = periodEndDate;
    }

    public StringFilter getGeneratedFor() {
        return generatedFor;
    }

    public Optional<StringFilter> optionalGeneratedFor() {
        return Optional.ofNullable(generatedFor);
    }

    public StringFilter generatedFor() {
        if (generatedFor == null) {
            setGeneratedFor(new StringFilter());
        }
        return generatedFor;
    }

    public void setGeneratedFor(StringFilter generatedFor) {
        this.generatedFor = generatedFor;
    }

    public ExportFormatFilter getExportFormat() {
        return exportFormat;
    }

    public Optional<ExportFormatFilter> optionalExportFormat() {
        return Optional.ofNullable(exportFormat);
    }

    public ExportFormatFilter exportFormat() {
        if (exportFormat == null) {
            setExportFormat(new ExportFormatFilter());
        }
        return exportFormat;
    }

    public void setExportFormat(ExportFormatFilter exportFormat) {
        this.exportFormat = exportFormat;
    }

    public IntegerFilter getTotalBookings() {
        return totalBookings;
    }

    public Optional<IntegerFilter> optionalTotalBookings() {
        return Optional.ofNullable(totalBookings);
    }

    public IntegerFilter totalBookings() {
        if (totalBookings == null) {
            setTotalBookings(new IntegerFilter());
        }
        return totalBookings;
    }

    public void setTotalBookings(IntegerFilter totalBookings) {
        this.totalBookings = totalBookings;
    }

    public IntegerFilter getTotalDuties() {
        return totalDuties;
    }

    public Optional<IntegerFilter> optionalTotalDuties() {
        return Optional.ofNullable(totalDuties);
    }

    public IntegerFilter totalDuties() {
        if (totalDuties == null) {
            setTotalDuties(new IntegerFilter());
        }
        return totalDuties;
    }

    public void setTotalDuties(IntegerFilter totalDuties) {
        this.totalDuties = totalDuties;
    }

    public IntegerFilter getTotalCompletedDuties() {
        return totalCompletedDuties;
    }

    public Optional<IntegerFilter> optionalTotalCompletedDuties() {
        return Optional.ofNullable(totalCompletedDuties);
    }

    public IntegerFilter totalCompletedDuties() {
        if (totalCompletedDuties == null) {
            setTotalCompletedDuties(new IntegerFilter());
        }
        return totalCompletedDuties;
    }

    public void setTotalCompletedDuties(IntegerFilter totalCompletedDuties) {
        this.totalCompletedDuties = totalCompletedDuties;
    }

    public IntegerFilter getTotalDeclinedDuties() {
        return totalDeclinedDuties;
    }

    public Optional<IntegerFilter> optionalTotalDeclinedDuties() {
        return Optional.ofNullable(totalDeclinedDuties);
    }

    public IntegerFilter totalDeclinedDuties() {
        if (totalDeclinedDuties == null) {
            setTotalDeclinedDuties(new IntegerFilter());
        }
        return totalDeclinedDuties;
    }

    public void setTotalDeclinedDuties(IntegerFilter totalDeclinedDuties) {
        this.totalDeclinedDuties = totalDeclinedDuties;
    }

    public IntegerFilter getTotalAbsentDuties() {
        return totalAbsentDuties;
    }

    public Optional<IntegerFilter> optionalTotalAbsentDuties() {
        return Optional.ofNullable(totalAbsentDuties);
    }

    public IntegerFilter totalAbsentDuties() {
        if (totalAbsentDuties == null) {
            setTotalAbsentDuties(new IntegerFilter());
        }
        return totalAbsentDuties;
    }

    public void setTotalAbsentDuties(IntegerFilter totalAbsentDuties) {
        this.totalAbsentDuties = totalAbsentDuties;
    }

    public BigDecimalFilter getTotalPaymentAmount() {
        return totalPaymentAmount;
    }

    public Optional<BigDecimalFilter> optionalTotalPaymentAmount() {
        return Optional.ofNullable(totalPaymentAmount);
    }

    public BigDecimalFilter totalPaymentAmount() {
        if (totalPaymentAmount == null) {
            setTotalPaymentAmount(new BigDecimalFilter());
        }
        return totalPaymentAmount;
    }

    public void setTotalPaymentAmount(BigDecimalFilter totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
    }

    public InstantFilter getGeneratedAt() {
        return generatedAt;
    }

    public Optional<InstantFilter> optionalGeneratedAt() {
        return Optional.ofNullable(generatedAt);
    }

    public InstantFilter generatedAt() {
        if (generatedAt == null) {
            setGeneratedAt(new InstantFilter());
        }
        return generatedAt;
    }

    public void setGeneratedAt(InstantFilter generatedAt) {
        this.generatedAt = generatedAt;
    }

    public StringFilter getGeneratedBy() {
        return generatedBy;
    }

    public Optional<StringFilter> optionalGeneratedBy() {
        return Optional.ofNullable(generatedBy);
    }

    public StringFilter generatedBy() {
        if (generatedBy == null) {
            setGeneratedBy(new StringFilter());
        }
        return generatedBy;
    }

    public void setGeneratedBy(StringFilter generatedBy) {
        this.generatedBy = generatedBy;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final ReportSnapshotCriteria that = (ReportSnapshotCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(reportType, that.reportType) &&
            Objects.equals(reportName, that.reportName) &&
            Objects.equals(periodStartDate, that.periodStartDate) &&
            Objects.equals(periodEndDate, that.periodEndDate) &&
            Objects.equals(generatedFor, that.generatedFor) &&
            Objects.equals(exportFormat, that.exportFormat) &&
            Objects.equals(totalBookings, that.totalBookings) &&
            Objects.equals(totalDuties, that.totalDuties) &&
            Objects.equals(totalCompletedDuties, that.totalCompletedDuties) &&
            Objects.equals(totalDeclinedDuties, that.totalDeclinedDuties) &&
            Objects.equals(totalAbsentDuties, that.totalAbsentDuties) &&
            Objects.equals(totalPaymentAmount, that.totalPaymentAmount) &&
            Objects.equals(generatedAt, that.generatedAt) &&
            Objects.equals(generatedBy, that.generatedBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            reportType,
            reportName,
            periodStartDate,
            periodEndDate,
            generatedFor,
            exportFormat,
            totalBookings,
            totalDuties,
            totalCompletedDuties,
            totalDeclinedDuties,
            totalAbsentDuties,
            totalPaymentAmount,
            generatedAt,
            generatedBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportSnapshotCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReportType().map(f -> "reportType=" + f + ", ").orElse("") +
            optionalReportName().map(f -> "reportName=" + f + ", ").orElse("") +
            optionalPeriodStartDate().map(f -> "periodStartDate=" + f + ", ").orElse("") +
            optionalPeriodEndDate().map(f -> "periodEndDate=" + f + ", ").orElse("") +
            optionalGeneratedFor().map(f -> "generatedFor=" + f + ", ").orElse("") +
            optionalExportFormat().map(f -> "exportFormat=" + f + ", ").orElse("") +
            optionalTotalBookings().map(f -> "totalBookings=" + f + ", ").orElse("") +
            optionalTotalDuties().map(f -> "totalDuties=" + f + ", ").orElse("") +
            optionalTotalCompletedDuties().map(f -> "totalCompletedDuties=" + f + ", ").orElse("") +
            optionalTotalDeclinedDuties().map(f -> "totalDeclinedDuties=" + f + ", ").orElse("") +
            optionalTotalAbsentDuties().map(f -> "totalAbsentDuties=" + f + ", ").orElse("") +
            optionalTotalPaymentAmount().map(f -> "totalPaymentAmount=" + f + ", ").orElse("") +
            optionalGeneratedAt().map(f -> "generatedAt=" + f + ", ").orElse("") +
            optionalGeneratedBy().map(f -> "generatedBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
