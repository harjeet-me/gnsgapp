package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.ExportFormat;
import org.gnsg.v1.domain.enumeration.ReportType;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ProgramListReport.
 */
@Entity
@Table(name = "program_list_report")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ProgramListReport implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "report_name", length = 150, nullable = false)
    private String reportName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "report_type", nullable = false)
    private ReportType reportType;

    @NotNull
    @Column(name = "period_start_date", nullable = false)
    private LocalDate periodStartDate;

    @NotNull
    @Column(name = "period_end_date", nullable = false)
    private LocalDate periodEndDate;

    @Column(name = "generated_at")
    private Instant generatedAt;

    @Size(max = 100)
    @Column(name = "generated_by", length = 100)
    private String generatedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "export_format")
    private ExportFormat exportFormat;

    @Min(value = 0)
    @Column(name = "total_programs")
    private Integer totalPrograms;

    @Min(value = 0)
    @Column(name = "total_anand_karaj")
    private Integer totalAnandKaraj;

    @Min(value = 0)
    @Column(name = "total_funeral")
    private Integer totalFuneral;

    @Min(value = 0)
    @Column(name = "total_akhand_path")
    private Integer totalAkhandPath;

    @Min(value = 0)
    @Column(name = "total_sehaj_path")
    private Integer totalSehajPath;

    @Size(max = 500)
    @Column(name = "included_categories", length = 500)
    private String includedCategories;

    @Size(max = 500)
    @Column(name = "included_locations", length = 500)
    private String includedLocations;

    @Size(max = 500)
    @Column(name = "included_granthis", length = 500)
    private String includedGranthis;

    @Lob
    @Column(name = "printable_text")
    private String printableText;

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

    public ProgramListReport id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReportName() {
        return this.reportName;
    }

    public ProgramListReport reportName(String reportName) {
        this.setReportName(reportName);
        return this;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public ReportType getReportType() {
        return this.reportType;
    }

    public ProgramListReport reportType(ReportType reportType) {
        this.setReportType(reportType);
        return this;
    }

    public void setReportType(ReportType reportType) {
        this.reportType = reportType;
    }

    public LocalDate getPeriodStartDate() {
        return this.periodStartDate;
    }

    public ProgramListReport periodStartDate(LocalDate periodStartDate) {
        this.setPeriodStartDate(periodStartDate);
        return this;
    }

    public void setPeriodStartDate(LocalDate periodStartDate) {
        this.periodStartDate = periodStartDate;
    }

    public LocalDate getPeriodEndDate() {
        return this.periodEndDate;
    }

    public ProgramListReport periodEndDate(LocalDate periodEndDate) {
        this.setPeriodEndDate(periodEndDate);
        return this;
    }

    public void setPeriodEndDate(LocalDate periodEndDate) {
        this.periodEndDate = periodEndDate;
    }

    public Instant getGeneratedAt() {
        return this.generatedAt;
    }

    public ProgramListReport generatedAt(Instant generatedAt) {
        this.setGeneratedAt(generatedAt);
        return this;
    }

    public void setGeneratedAt(Instant generatedAt) {
        this.generatedAt = generatedAt;
    }

    public String getGeneratedBy() {
        return this.generatedBy;
    }

    public ProgramListReport generatedBy(String generatedBy) {
        this.setGeneratedBy(generatedBy);
        return this;
    }

    public void setGeneratedBy(String generatedBy) {
        this.generatedBy = generatedBy;
    }

    public ExportFormat getExportFormat() {
        return this.exportFormat;
    }

    public ProgramListReport exportFormat(ExportFormat exportFormat) {
        this.setExportFormat(exportFormat);
        return this;
    }

    public void setExportFormat(ExportFormat exportFormat) {
        this.exportFormat = exportFormat;
    }

    public Integer getTotalPrograms() {
        return this.totalPrograms;
    }

    public ProgramListReport totalPrograms(Integer totalPrograms) {
        this.setTotalPrograms(totalPrograms);
        return this;
    }

    public void setTotalPrograms(Integer totalPrograms) {
        this.totalPrograms = totalPrograms;
    }

    public Integer getTotalAnandKaraj() {
        return this.totalAnandKaraj;
    }

    public ProgramListReport totalAnandKaraj(Integer totalAnandKaraj) {
        this.setTotalAnandKaraj(totalAnandKaraj);
        return this;
    }

    public void setTotalAnandKaraj(Integer totalAnandKaraj) {
        this.totalAnandKaraj = totalAnandKaraj;
    }

    public Integer getTotalFuneral() {
        return this.totalFuneral;
    }

    public ProgramListReport totalFuneral(Integer totalFuneral) {
        this.setTotalFuneral(totalFuneral);
        return this;
    }

    public void setTotalFuneral(Integer totalFuneral) {
        this.totalFuneral = totalFuneral;
    }

    public Integer getTotalAkhandPath() {
        return this.totalAkhandPath;
    }

    public ProgramListReport totalAkhandPath(Integer totalAkhandPath) {
        this.setTotalAkhandPath(totalAkhandPath);
        return this;
    }

    public void setTotalAkhandPath(Integer totalAkhandPath) {
        this.totalAkhandPath = totalAkhandPath;
    }

    public Integer getTotalSehajPath() {
        return this.totalSehajPath;
    }

    public ProgramListReport totalSehajPath(Integer totalSehajPath) {
        this.setTotalSehajPath(totalSehajPath);
        return this;
    }

    public void setTotalSehajPath(Integer totalSehajPath) {
        this.totalSehajPath = totalSehajPath;
    }

    public String getIncludedCategories() {
        return this.includedCategories;
    }

    public ProgramListReport includedCategories(String includedCategories) {
        this.setIncludedCategories(includedCategories);
        return this;
    }

    public void setIncludedCategories(String includedCategories) {
        this.includedCategories = includedCategories;
    }

    public String getIncludedLocations() {
        return this.includedLocations;
    }

    public ProgramListReport includedLocations(String includedLocations) {
        this.setIncludedLocations(includedLocations);
        return this;
    }

    public void setIncludedLocations(String includedLocations) {
        this.includedLocations = includedLocations;
    }

    public String getIncludedGranthis() {
        return this.includedGranthis;
    }

    public ProgramListReport includedGranthis(String includedGranthis) {
        this.setIncludedGranthis(includedGranthis);
        return this;
    }

    public void setIncludedGranthis(String includedGranthis) {
        this.includedGranthis = includedGranthis;
    }

    public String getPrintableText() {
        return this.printableText;
    }

    public ProgramListReport printableText(String printableText) {
        this.setPrintableText(printableText);
        return this;
    }

    public void setPrintableText(String printableText) {
        this.printableText = printableText;
    }

    public String getReportData() {
        return this.reportData;
    }

    public ProgramListReport reportData(String reportData) {
        this.setReportData(reportData);
        return this;
    }

    public void setReportData(String reportData) {
        this.reportData = reportData;
    }

    public String getNotes() {
        return this.notes;
    }

    public ProgramListReport notes(String notes) {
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
        if (!(o instanceof ProgramListReport)) {
            return false;
        }
        return getId() != null && getId().equals(((ProgramListReport) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ProgramListReport{" +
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
