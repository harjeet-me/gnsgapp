package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;

/**
 * A DTO for the {@link org.gnsg.v1.domain.ReportSnapshot} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportSnapshotDTO implements Serializable {

    private Long id;

    @NotNull
    private ReportType reportType;

    @NotNull
    @Size(max = 150)
    private String reportName;

    private LocalDate periodStartDate;

    private LocalDate periodEndDate;

    @Size(max = 100)
    private String generatedFor;

    private ExportFormat exportFormat;

    @Min(value = 0)
    private Integer totalBookings;

    @Min(value = 0)
    private Integer totalDuties;

    @Min(value = 0)
    private Integer totalCompletedDuties;

    @Min(value = 0)
    private Integer totalDeclinedDuties;

    @Min(value = 0)
    private Integer totalAbsentDuties;

    @DecimalMin(value = "0")
    private BigDecimal totalPaymentAmount;

    private Instant generatedAt;

    @Size(max = 100)
    private String generatedBy;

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

    public ReportType getReportType() {
        return reportType;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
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

    public String getGeneratedFor() {
        return generatedFor;
    }

    public void setGeneratedFor(String generatedFor) {
        this.generatedFor = generatedFor;
    }

    public ExportFormat getExportFormat() {
        return exportFormat;
    }

    public void setExportFormat(ExportFormat exportFormat) {
        this.exportFormat = exportFormat;
    }

    public Integer getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(Integer totalBookings) {
        this.totalBookings = totalBookings;
    }

    public Integer getTotalDuties() {
        return totalDuties;
    }

    public void setTotalDuties(Integer totalDuties) {
        this.totalDuties = totalDuties;
    }

    public Integer getTotalCompletedDuties() {
        return totalCompletedDuties;
    }

    public void setTotalCompletedDuties(Integer totalCompletedDuties) {
        this.totalCompletedDuties = totalCompletedDuties;
    }

    public Integer getTotalDeclinedDuties() {
        return totalDeclinedDuties;
    }

    public void setTotalDeclinedDuties(Integer totalDeclinedDuties) {
        this.totalDeclinedDuties = totalDeclinedDuties;
    }

    public Integer getTotalAbsentDuties() {
        return totalAbsentDuties;
    }

    public void setTotalAbsentDuties(Integer totalAbsentDuties) {
        this.totalAbsentDuties = totalAbsentDuties;
    }

    public BigDecimal getTotalPaymentAmount() {
        return totalPaymentAmount;
    }

    public void setTotalPaymentAmount(BigDecimal totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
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
        if (!(o instanceof ReportSnapshotDTO)) {
            return false;
        }

        ReportSnapshotDTO reportSnapshotDTO = (ReportSnapshotDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, reportSnapshotDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportSnapshotDTO{" +
            "id=" + getId() +
            ", reportType='" + getReportType() + "'" +
            ", reportName='" + getReportName() + "'" +
            ", periodStartDate='" + getPeriodStartDate() + "'" +
            ", periodEndDate='" + getPeriodEndDate() + "'" +
            ", generatedFor='" + getGeneratedFor() + "'" +
            ", exportFormat='" + getExportFormat() + "'" +
            ", totalBookings=" + getTotalBookings() +
            ", totalDuties=" + getTotalDuties() +
            ", totalCompletedDuties=" + getTotalCompletedDuties() +
            ", totalDeclinedDuties=" + getTotalDeclinedDuties() +
            ", totalAbsentDuties=" + getTotalAbsentDuties() +
            ", totalPaymentAmount=" + getTotalPaymentAmount() +
            ", generatedAt='" + getGeneratedAt() + "'" +
            ", generatedBy='" + getGeneratedBy() + "'" +
            ", reportData='" + getReportData() + "'" +
            ", notes='" + getNotes() + "'" +
            "}";
    }
}
