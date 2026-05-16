package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.GranthiSinghType;
import org.gnsg.v1.domain.enumeration.RecordStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.GranthiSingh} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GranthiSinghDTO implements Serializable {

    private Long id;

    @NotNull
    private GranthiSinghType granthiType;

    @Size(max = 80)
    private String employeeNo;

    @NotNull
    @Size(max = 150)
    private String fullName;

    @Size(max = 100)
    private String displayName;

    @Size(max = 30)
    private String phone;

    @Size(max = 120)
    private String email;

    @Size(max = 150)
    private String emergencyContactName;

    @Size(max = 30)
    private String emergencyContactPhone;

    @Lob
    private String address;

    @Lob
    private String skills;

    @DecimalMin(value = "0")
    private BigDecimal defaultHourlyRate;

    @DecimalMin(value = "0")
    private BigDecimal defaultProgramRate;

    @Size(max = 80)
    private String paymentMethod;

    @Size(max = 255)
    private String bankOrPaymentNote;

    @Lob
    private String notes;

    @NotNull
    private RecordStatus status;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    private Instant lastModifiedDate;

    @Size(max = 100)
    private String lastModifiedBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public GranthiSinghType getGranthiType() {
        return granthiType;
    }

    public void setGranthiType(GranthiSinghType granthiType) {
        this.granthiType = granthiType;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmergencyContactName() {
        return emergencyContactName;
    }

    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public String getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public BigDecimal getDefaultHourlyRate() {
        return defaultHourlyRate;
    }

    public void setDefaultHourlyRate(BigDecimal defaultHourlyRate) {
        this.defaultHourlyRate = defaultHourlyRate;
    }

    public BigDecimal getDefaultProgramRate() {
        return defaultProgramRate;
    }

    public void setDefaultProgramRate(BigDecimal defaultProgramRate) {
        this.defaultProgramRate = defaultProgramRate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getBankOrPaymentNote() {
        return bankOrPaymentNote;
    }

    public void setBankOrPaymentNote(String bankOrPaymentNote) {
        this.bankOrPaymentNote = bankOrPaymentNote;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }

    public Instant getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getLastModifiedDate() {
        return lastModifiedDate;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GranthiSinghDTO)) {
            return false;
        }

        GranthiSinghDTO granthiSinghDTO = (GranthiSinghDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, granthiSinghDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GranthiSinghDTO{" +
            "id=" + getId() +
            ", granthiType='" + getGranthiType() + "'" +
            ", employeeNo='" + getEmployeeNo() + "'" +
            ", fullName='" + getFullName() + "'" +
            ", displayName='" + getDisplayName() + "'" +
            ", phone='" + getPhone() + "'" +
            ", email='" + getEmail() + "'" +
            ", emergencyContactName='" + getEmergencyContactName() + "'" +
            ", emergencyContactPhone='" + getEmergencyContactPhone() + "'" +
            ", address='" + getAddress() + "'" +
            ", skills='" + getSkills() + "'" +
            ", defaultHourlyRate=" + getDefaultHourlyRate() +
            ", defaultProgramRate=" + getDefaultProgramRate() +
            ", paymentMethod='" + getPaymentMethod() + "'" +
            ", bankOrPaymentNote='" + getBankOrPaymentNote() + "'" +
            ", notes='" + getNotes() + "'" +
            ", status='" + getStatus() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            ", lastModifiedDate='" + getLastModifiedDate() + "'" +
            ", lastModifiedBy='" + getLastModifiedBy() + "'" +
            "}";
    }
}
