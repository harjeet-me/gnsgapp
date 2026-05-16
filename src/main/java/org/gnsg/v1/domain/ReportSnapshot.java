package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ReportSnapshot.
 */
@Entity
@Table(name = "report_snapshot")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ReportSnapshot implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "report_type", nullable = false)
    private ReportType reportType;

    @NotNull
    @Size(max = 150)
    @Column(name = "report_name", length = 150, nullable = false)
    private String reportName;

    @Column(name = "period_start_date")
    private LocalDate periodStartDate;

    @Column(name = "period_end_date")
    private LocalDate periodEndDate;

    @Size(max = 100)
    @Column(name = "generated_for", length = 100)
    private String generatedFor;

    @Enumerated(EnumType.STRING)
    @Column(name = "export_format")
    private ExportFormat exportFormat;

    @Min(value = 0)
    @Column(name = "total_bookings")
    private Integer totalBookings;

    @Min(value = 0)
    @Column(name = "total_duties")
    private Integer totalDuties;

    @Min(value = 0)
    @Column(name = "total_completed_duties")
    private Integer totalCompletedDuties;

    @Min(value = 0)
    @Column(name = "total_declined_duties")
    private Integer totalDeclinedDuties;

    @Min(value = 0)
    @Column(name = "total_absent_duties")
    private Integer totalAbsentDuties;

    @DecimalMin(value = "0")
    @Column(name = "total_payment_amount", precision = 21, scale = 2)
    private BigDecimal totalPaymentAmount;

    @Column(name = "generated_at")
    private Instant generatedAt;

    @Size(max = 100)
    @Column(name = "generated_by", length = 100)
    private String generatedBy;

    @Lob
    @Column(name = "report_data")
    private String reportData;

    @Lob
    @Column(name = "notes")
    private String notes;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ReportSnapshot id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ReportType getReportType() {
        return this.reportType;
    }

    public ReportSnapshot reportType(ReportType reportType) {
        this.setReportType(reportType);
        return this;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public String getReportName() {
        return this.reportName;
    }

    public ReportSnapshot reportName(String reportName) {
        this.setReportName(reportName);
        return this;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public LocalDate getPeriodStartDate() {
        return this.periodStartDate;
    }

    public ReportSnapshot periodStartDate(LocalDate periodStartDate) {
        this.setPeriodStartDate(periodStartDate);
        return this;
    }

    public void setPeriodStartDate(LocalDate periodStartDate) {
        this.periodStartDate = periodStartDate;
    }

    public LocalDate getPeriodEndDate() {
        return this.periodEndDate;
    }

    public ReportSnapshot periodEndDate(LocalDate periodEndDate) {
        this.setPeriodEndDate(periodEndDate);
        return this;
    }

    public void setPeriodEndDate(LocalDate periodEndDate) {
        this.periodEndDate = periodEndDate;
    }

    public String getGeneratedFor() {
        return this.generatedFor;
    }

    public ReportSnapshot generatedFor(String generatedFor) {
        this.setGeneratedFor(generatedFor);
        return this;
    }

    public void setGeneratedFor(String generatedFor) {
        this.generatedFor = generatedFor;
    }

    public ExportFormat getExportFormat() {
        return this.exportFormat;
    }

    public ReportSnapshot exportFormat(ExportFormat exportFormat) {
        this.setExportFormat(exportFormat);
        return this;
    }

    public void setExportFormat(ExportFormat exportFormat) {
        this.exportFormat = exportFormat;
    }

    public Integer getTotalBookings() {
        return this.totalBookings;
    }

    public ReportSnapshot totalBookings(Integer totalBookings) {
        this.setTotalBookings(totalBookings);
        return this;
    }

    public void setTotalBookings(Integer totalBookings) {
        this.totalBookings = totalBookings;
    }

    public Integer getTotalDuties() {
        return this.totalDuties;
    }

    public ReportSnapshot totalDuties(Integer totalDuties) {
        this.setTotalDuties(totalDuties);
        return this;
    }

    public void setTotalDuties(Integer totalDuties) {
        this.totalDuties = totalDuties;
    }

    public Integer getTotalCompletedDuties() {
        return this.totalCompletedDuties;
    }

    public ReportSnapshot totalCompletedDuties(Integer totalCompletedDuties) {
        this.setTotalCompletedDuties(totalCompletedDuties);
        return this;
    }

    public void setTotalCompletedDuties(Integer totalCompletedDuties) {
        this.totalCompletedDuties = totalCompletedDuties;
    }

    public Integer getTotalDeclinedDuties() {
        return this.totalDeclinedDuties;
    }

    public ReportSnapshot totalDeclinedDuties(Integer totalDeclinedDuties) {
        this.setTotalDeclinedDuties(totalDeclinedDuties);
        return this;
    }

    public void setTotalDeclinedDuties(Integer totalDeclinedDuties) {
        this.totalDeclinedDuties = totalDeclinedDuties;
    }

    public Integer getTotalAbsentDuties() {
        return this.totalAbsentDuties;
    }

    public ReportSnapshot totalAbsentDuties(Integer totalAbsentDuties) {
        this.setTotalAbsentDuties(totalAbsentDuties);
        return this;
    }

    public void setTotalAbsentDuties(Integer totalAbsentDuties) {
        this.totalAbsentDuties = totalAbsentDuties;
    }

    public BigDecimal getTotalPaymentAmount() {
        return this.totalPaymentAmount;
    }

    public ReportSnapshot totalPaymentAmount(BigDecimal totalPaymentAmount) {
        this.setTotalPaymentAmount(totalPaymentAmount);
        return this;
    }

    public void setTotalPaymentAmount(BigDecimal totalPaymentAmount) {
        this.totalPaymentAmount = totalPaymentAmount;
    }

    public Instant getGeneratedAt() {
        return this.generatedAt;
    }

    public ReportSnapshot generatedAt(Instant generatedAt) {
        this.setGeneratedAt(generatedAt);
        return this;
    }

    public void setGeneratedAt(Instant generatedAt) {
        this.generatedAt = generatedAt;
    }

    public String getGeneratedBy() {
        return this.generatedBy;
    }

    public ReportSnapshot generatedBy(String generatedBy) {
        this.setGeneratedBy(generatedBy);
        return this;
    }

    public void setGeneratedBy(String generatedBy) {
        this.generatedBy = generatedBy;
    }

    public String getReportData() {
        return this.reportData;
    }

    public ReportSnapshot reportData(String reportData) {
        this.setReportData(reportData);
        return this;
    }

    public void setReportData(String reportData) {
        this.reportData = reportData;
    }

    public String getNotes() {
        return this.notes;
    }

    public ReportSnapshot notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReportSnapshot)) {
            return false;
        }
        return getId() != null && getId().equals(((ReportSnapshot) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ReportSnapshot{" +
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
