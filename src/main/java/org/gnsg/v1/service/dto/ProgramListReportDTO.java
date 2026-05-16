package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;

/**
 * A DTO for the {@link org.gnsg.v1.domain.ProgramListReport} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProgramListReportDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 150)
    private String reportName;

    @NotNull
    private ReportType reportType;

    @NotNull
    private LocalDate periodStartDate;

    @NotNull
    private LocalDate periodEndDate;

    private Instant generatedAt;

    @Size(max = 100)
    private String generatedBy;

    private ExportFormat exportFormat;

    @Min(value = 0)
    private Integer totalPrograms;

    @Min(value = 0)
    private Integer totalAnandKaraj;

    @Min(value = 0)
    private Integer totalFuneral;

    @Min(value = 0)
    private Integer totalAkhandPath;

    @Min(value = 0)
    private Integer totalSehajPath;

    @Size(max = 500)
    private String includedCategories;

    @Size(max = 500)
    private String includedLocations;

    @Size(max = 500)
    private String includedGranthis;

    @Lob
    private String printableText;

    @Lob
    private String reportData;

    @Lob
    private String notes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public ReportType getReportType() {
        return reportType;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public LocalDate getPeriodStartDate() {
        return periodStartDate;
    }

    public void setPeriodStartDate(LocalDate periodStartDate) {
        this.periodStartDate = periodStartDate;
    }

    public LocalDate getPeriodEndDate() {
        return periodEndDate;
    }

    public void setPeriodEndDate(LocalDate periodEndDate) {
        this.periodEndDate = periodEndDate;
    }

    public Instant getGeneratedAt() {
        return generatedAt;
    }

    public void setGeneratedAt(Instant generatedAt) {
        this.generatedAt = generatedAt;
    }

    public String getGeneratedBy() {
        return generatedBy;
    }

    public void setGeneratedBy(String generatedBy) {
        this.generatedBy = generatedBy;
    }

    public ExportFormat getExportFormat() {
        return exportFormat;
    }

    public void setExportFormat(ExportFormat exportFormat) {
        this.exportFormat = exportFormat;
    }

    public Integer getTotalPrograms() {
        return totalPrograms;
    }

    public void setTotalPrograms(Integer totalPrograms) {
        this.totalPrograms = totalPrograms;
    }

    public Integer getTotalAnandKaraj() {
        return totalAnandKaraj;
    }

    public void setTotalAnandKaraj(Integer totalAnandKaraj) {
        this.totalAnandKaraj = totalAnandKaraj;
    }

    public Integer getTotalFuneral() {
        return totalFuneral;
    }

    public void setTotalFuneral(Integer totalFuneral) {
        this.totalFuneral = totalFuneral;
    }

    public Integer getTotalAkhandPath() {
        return totalAkhandPath;
    }

    public void setTotalAkhandPath(Integer totalAkhandPath) {
        this.totalAkhandPath = totalAkhandPath;
    }

    public Integer getTotalSehajPath() {
        return totalSehajPath;
    }

    public void setTotalSehajPath(Integer totalSehajPath) {
        this.totalSehajPath = totalSehajPath;
    }

    public String getIncludedCategories() {
        return includedCategories;
    }

    public void setIncludedCategories(String includedCategories) {
        this.includedCategories = includedCategories;
    }

    public String getIncludedLocations() {
        return includedLocations;
    }

    public void setIncludedLocations(String includedLocations) {
        this.includedLocations = includedLocations;
    }

    public String getIncludedGranthis() {
        return includedGranthis;
    }

    public void setIncludedGranthis(String includedGranthis) {
        this.includedGranthis = includedGranthis;
    }

    public String getPrintableText() {
        return printableText;
    }

    public void setPrintableText(String printableText) {
        this.printableText = printableText;
    }

    public String getReportData() {
        return reportData;
    }

    public void setReportData(String reportData) {
        this.reportData = reportData;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProgramListReportDTO)) {
            return false;
        }

        ProgramListReportDTO programListReportDTO = (ProgramListReportDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, programListReportDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProgramListReportDTO{" +
            "id=" + getId() +
            ", reportName='" + getReportName() + "'" +
            ", reportType='" + getReportType() + "'" +
            ", periodStartDate='" + getPeriodStartDate() + "'" +
            ", periodEndDate='" + getPeriodEndDate() + "'" +
            ", generatedAt='" + getGeneratedAt() + "'" +
            ", generatedBy='" + getGeneratedBy() + "'" +
            ", exportFormat='" + getExportFormat() + "'" +
            ", totalPrograms=" + getTotalPrograms() +
            ", totalAnandKaraj=" + getTotalAnandKaraj() +
            ", totalFuneral=" + getTotalFuneral() +
            ", totalAkhandPath=" + getTotalAkhandPath() +
            ", totalSehajPath=" + getTotalSehajPath() +
            ", includedCategories='" + getIncludedCategories() + "'" +
            ", includedLocations='" + getIncludedLocations() + "'" +
            ", includedGranthis='" + getIncludedGranthis() + "'" +
            ", printableText='" + getPrintableText() + "'" +
            ", reportData='" + getReportData() + "'" +
            ", notes='" + getNotes() + "'" +
            "}";
    }
}
