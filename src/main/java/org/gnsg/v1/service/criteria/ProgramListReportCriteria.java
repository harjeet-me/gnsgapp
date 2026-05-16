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
 * Criteria class for the {@link org.gnsg.v1.domain.ProgramListReport} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.ProgramListReportResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /program-list-reports?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProgramListReportCriteria implements Serializable, Criteria {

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

    private StringFilter reportName;

    private ReportTypeFilter reportType;

    private LocalDateFilter periodStartDate;

    private LocalDateFilter periodEndDate;

    private InstantFilter generatedAt;

    private StringFilter generatedBy;

    private ExportFormatFilter exportFormat;

    private IntegerFilter totalPrograms;

    private IntegerFilter totalAnandKaraj;

    private IntegerFilter totalFuneral;

    private IntegerFilter totalAkhandPath;

    private IntegerFilter totalSehajPath;

    private StringFilter includedCategories;

    private StringFilter includedLocations;

    private StringFilter includedGranthis;

    private Boolean distinct;

    public ProgramListReportCriteria() {}

    public ProgramListReportCriteria(ProgramListReportCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.reportName = other.optionalReportName().map(StringFilter::copy).orElse(null);
        this.reportType = other.optionalReportType().map(ReportTypeFilter::copy).orElse(null);
        this.periodStartDate = other.optionalPeriodStartDate().map(LocalDateFilter::copy).orElse(null);
        this.periodEndDate = other.optionalPeriodEndDate().map(LocalDateFilter::copy).orElse(null);
        this.generatedAt = other.optionalGeneratedAt().map(InstantFilter::copy).orElse(null);
        this.generatedBy = other.optionalGeneratedBy().map(StringFilter::copy).orElse(null);
        this.exportFormat = other.optionalExportFormat().map(ExportFormatFilter::copy).orElse(null);
        this.totalPrograms = other.optionalTotalPrograms().map(IntegerFilter::copy).orElse(null);
        this.totalAnandKaraj = other.optionalTotalAnandKaraj().map(IntegerFilter::copy).orElse(null);
        this.totalFuneral = other.optionalTotalFuneral().map(IntegerFilter::copy).orElse(null);
        this.totalAkhandPath = other.optionalTotalAkhandPath().map(IntegerFilter::copy).orElse(null);
        this.totalSehajPath = other.optionalTotalSehajPath().map(IntegerFilter::copy).orElse(null);
        this.includedCategories = other.optionalIncludedCategories().map(StringFilter::copy).orElse(null);
        this.includedLocations = other.optionalIncludedLocations().map(StringFilter::copy).orElse(null);
        this.includedGranthis = other.optionalIncludedGranthis().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public ProgramListReportCriteria copy() {
        return new ProgramListReportCriteria(this);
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

    public IntegerFilter getTotalPrograms() {
        return totalPrograms;
    }

    public Optional<IntegerFilter> optionalTotalPrograms() {
        return Optional.ofNullable(totalPrograms);
    }

    public IntegerFilter totalPrograms() {
        if (totalPrograms == null) {
            setTotalPrograms(new IntegerFilter());
        }
        return totalPrograms;
    }

    public void setTotalPrograms(IntegerFilter totalPrograms) {
        this.totalPrograms = totalPrograms;
    }

    public IntegerFilter getTotalAnandKaraj() {
        return totalAnandKaraj;
    }

    public Optional<IntegerFilter> optionalTotalAnandKaraj() {
        return Optional.ofNullable(totalAnandKaraj);
    }

    public IntegerFilter totalAnandKaraj() {
        if (totalAnandKaraj == null) {
            setTotalAnandKaraj(new IntegerFilter());
        }
        return totalAnandKaraj;
    }

    public void setTotalAnandKaraj(IntegerFilter totalAnandKaraj) {
        this.totalAnandKaraj = totalAnandKaraj;
    }

    public IntegerFilter getTotalFuneral() {
        return totalFuneral;
    }

    public Optional<IntegerFilter> optionalTotalFuneral() {
        return Optional.ofNullable(totalFuneral);
    }

    public IntegerFilter totalFuneral() {
        if (totalFuneral == null) {
            setTotalFuneral(new IntegerFilter());
        }
        return totalFuneral;
    }

    public void setTotalFuneral(IntegerFilter totalFuneral) {
        this.totalFuneral = totalFuneral;
    }

    public IntegerFilter getTotalAkhandPath() {
        return totalAkhandPath;
    }

    public Optional<IntegerFilter> optionalTotalAkhandPath() {
        return Optional.ofNullable(totalAkhandPath);
    }

    public IntegerFilter totalAkhandPath() {
        if (totalAkhandPath == null) {
            setTotalAkhandPath(new IntegerFilter());
        }
        return totalAkhandPath;
    }

    public void setTotalAkhandPath(IntegerFilter totalAkhandPath) {
        this.totalAkhandPath = totalAkhandPath;
    }

    public IntegerFilter getTotalSehajPath() {
        return totalSehajPath;
    }

    public Optional<IntegerFilter> optionalTotalSehajPath() {
        return Optional.ofNullable(totalSehajPath);
    }

    public IntegerFilter totalSehajPath() {
        if (totalSehajPath == null) {
            setTotalSehajPath(new IntegerFilter());
        }
        return totalSehajPath;
    }

    public void setTotalSehajPath(IntegerFilter totalSehajPath) {
        this.totalSehajPath = totalSehajPath;
    }

    public StringFilter getIncludedCategories() {
        return includedCategories;
    }

    public Optional<StringFilter> optionalIncludedCategories() {
        return Optional.ofNullable(includedCategories);
    }

    public StringFilter includedCategories() {
        if (includedCategories == null) {
            setIncludedCategories(new StringFilter());
        }
        return includedCategories;
    }

    public void setIncludedCategories(StringFilter includedCategories) {
        this.includedCategories = includedCategories;
    }

    public StringFilter getIncludedLocations() {
        return includedLocations;
    }

    public Optional<StringFilter> optionalIncludedLocations() {
        return Optional.ofNullable(includedLocations);
    }

    public StringFilter includedLocations() {
        if (includedLocations == null) {
            setIncludedLocations(new StringFilter());
        }
        return includedLocations;
    }

    public void setIncludedLocations(StringFilter includedLocations) {
        this.includedLocations = includedLocations;
    }

    public StringFilter getIncludedGranthis() {
        return includedGranthis;
    }

    public Optional<StringFilter> optionalIncludedGranthis() {
        return Optional.ofNullable(includedGranthis);
    }

    public StringFilter includedGranthis() {
        if (includedGranthis == null) {
            setIncludedGranthis(new StringFilter());
        }
        return includedGranthis;
    }

    public void setIncludedGranthis(StringFilter includedGranthis) {
        this.includedGranthis = includedGranthis;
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
        final ProgramListReportCriteria that = (ProgramListReportCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(reportName, that.reportName) &&
            Objects.equals(reportType, that.reportType) &&
            Objects.equals(periodStartDate, that.periodStartDate) &&
            Objects.equals(periodEndDate, that.periodEndDate) &&
            Objects.equals(generatedAt, that.generatedAt) &&
            Objects.equals(generatedBy, that.generatedBy) &&
            Objects.equals(exportFormat, that.exportFormat) &&
            Objects.equals(totalPrograms, that.totalPrograms) &&
            Objects.equals(totalAnandKaraj, that.totalAnandKaraj) &&
            Objects.equals(totalFuneral, that.totalFuneral) &&
            Objects.equals(totalAkhandPath, that.totalAkhandPath) &&
            Objects.equals(totalSehajPath, that.totalSehajPath) &&
            Objects.equals(includedCategories, that.includedCategories) &&
            Objects.equals(includedLocations, that.includedLocations) &&
            Objects.equals(includedGranthis, that.includedGranthis) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            reportName,
            reportType,
            periodStartDate,
            periodEndDate,
            generatedAt,
            generatedBy,
            exportFormat,
            totalPrograms,
            totalAnandKaraj,
            totalFuneral,
            totalAkhandPath,
            totalSehajPath,
            includedCategories,
            includedLocations,
            includedGranthis,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProgramListReportCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReportName().map(f -> "reportName=" + f + ", ").orElse("") +
            optionalReportType().map(f -> "reportType=" + f + ", ").orElse("") +
            optionalPeriodStartDate().map(f -> "periodStartDate=" + f + ", ").orElse("") +
            optionalPeriodEndDate().map(f -> "periodEndDate=" + f + ", ").orElse("") +
            optionalGeneratedAt().map(f -> "generatedAt=" + f + ", ").orElse("") +
            optionalGeneratedBy().map(f -> "generatedBy=" + f + ", ").orElse("") +
            optionalExportFormat().map(f -> "exportFormat=" + f + ", ").orElse("") +
            optionalTotalPrograms().map(f -> "totalPrograms=" + f + ", ").orElse("") +
            optionalTotalAnandKaraj().map(f -> "totalAnandKaraj=" + f + ", ").orElse("") +
            optionalTotalFuneral().map(f -> "totalFuneral=" + f + ", ").orElse("") +
            optionalTotalAkhandPath().map(f -> "totalAkhandPath=" + f + ", ").orElse("") +
            optionalTotalSehajPath().map(f -> "totalSehajPath=" + f + ", ").orElse("") +
            optionalIncludedCategories().map(f -> "includedCategories=" + f + ", ").orElse("") +
            optionalIncludedLocations().map(f -> "includedLocations=" + f + ", ").orElse("") +
            optionalIncludedGranthis().map(f -> "includedGranthis=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
