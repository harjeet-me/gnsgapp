package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.gnsg.v1.domain.enumeration.GranthiSinghType;
import org.gnsg.v1.domain.enumeration.RecordStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A GranthiSingh.
 */
@Entity
@Table(name = "granthi_singh")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GranthiSingh implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "granthi_type", nullable = false)
    private GranthiSinghType granthiType;

    @Size(max = 80)
    @Column(name = "employee_no", length = 80, unique = true)
    private String employeeNo;

    @NotNull
    @Size(max = 150)
    @Column(name = "full_name", length = 150, nullable = false)
    private String fullName;

    @Size(max = 100)
    @Column(name = "display_name", length = 100)
    private String displayName;

    @Size(max = 30)
    @Column(name = "phone", length = 30)
    private String phone;

    @Size(max = 120)
    @Column(name = "email", length = 120)
    private String email;

    @Size(max = 150)
    @Column(name = "emergency_contact_name", length = 150)
    private String emergencyContactName;

    @Size(max = 30)
    @Column(name = "emergency_contact_phone", length = 30)
    private String emergencyContactPhone;

    @Lob
    @Column(name = "address")
    private String address;

    @Lob
    @Column(name = "skills")
    private String skills;

    @DecimalMin(value = "0")
    @Column(name = "default_hourly_rate", precision = 21, scale = 2)
    private BigDecimal defaultHourlyRate;

    @DecimalMin(value = "0")
    @Column(name = "default_program_rate", precision = 21, scale = 2)
    private BigDecimal defaultProgramRate;

    @Size(max = 80)
    @Column(name = "payment_method", length = 80)
    private String paymentMethod;

    @Size(max = 255)
    @Column(name = "bank_or_payment_note", length = 255)
    private String bankOrPaymentNote;

    @Lob
    @Column(name = "notes")
    private String notes;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private RecordStatus status;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "last_modified_date")
    private Instant lastModifiedDate;

    @Size(max = 100)
    @Column(name = "last_modified_by", length = 100)
    private String lastModifiedBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public GranthiSingh id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public GranthiSinghType getGranthiType() {
        return this.granthiType;
    }

    public GranthiSingh granthiType(GranthiSinghType granthiType) {
        this.setGranthiType(granthiType);
        return this;
    }

    public void setGranthiType(GranthiSinghType granthiType) {
        this.granthiType = granthiType;
    }

    public String getEmployeeNo() {
        return this.employeeNo;
    }

    public GranthiSingh employeeNo(String employeeNo) {
        this.setEmployeeNo(employeeNo);
        return this;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getFullName() {
        return this.fullName;
    }

    public GranthiSingh fullName(String fullName) {
        this.setFullName(fullName);
        return this;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public GranthiSingh displayName(String displayName) {
        this.setDisplayName(displayName);
        return this;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getPhone() {
        return this.phone;
    }

    public GranthiSingh phone(String phone) {
        this.setPhone(phone);
        return this;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return this.email;
    }

    public GranthiSingh email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmergencyContactName() {
        return this.emergencyContactName;
    }

    public GranthiSingh emergencyContactName(String emergencyContactName) {
        this.setEmergencyContactName(emergencyContactName);
        return this;
    }

    public void setEmergencyContactName(String emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public String getEmergencyContactPhone() {
        return this.emergencyContactPhone;
    }

    public GranthiSingh emergencyContactPhone(String emergencyContactPhone) {
        this.setEmergencyContactPhone(emergencyContactPhone);
        return this;
    }

    public void setEmergencyContactPhone(String emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    public String getAddress() {
        return this.address;
    }

    public GranthiSingh address(String address) {
        this.setAddress(address);
        return this;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSkills() {
        return this.skills;
    }

    public GranthiSingh skills(String skills) {
        this.setSkills(skills);
        return this;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public BigDecimal getDefaultHourlyRate() {
        return this.defaultHourlyRate;
    }

    public GranthiSingh defaultHourlyRate(BigDecimal defaultHourlyRate) {
        this.setDefaultHourlyRate(defaultHourlyRate);
        return this;
    }

    public void setDefaultHourlyRate(BigDecimal defaultHourlyRate) {
        this.defaultHourlyRate = defaultHourlyRate;
    }

    public BigDecimal getDefaultProgramRate() {
        return this.defaultProgramRate;
    }

    public GranthiSingh defaultProgramRate(BigDecimal defaultProgramRate) {
        this.setDefaultProgramRate(defaultProgramRate);
        return this;
    }

    public void setDefaultProgramRate(BigDecimal defaultProgramRate) {
        this.defaultProgramRate = defaultProgramRate;
    }

    public String getPaymentMethod() {
        return this.paymentMethod;
    }

    public GranthiSingh paymentMethod(String paymentMethod) {
        this.setPaymentMethod(paymentMethod);
        return this;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getBankOrPaymentNote() {
        return this.bankOrPaymentNote;
    }

    public GranthiSingh bankOrPaymentNote(String bankOrPaymentNote) {
        this.setBankOrPaymentNote(bankOrPaymentNote);
        return this;
    }

    public void setBankOrPaymentNote(String bankOrPaymentNote) {
        this.bankOrPaymentNote = bankOrPaymentNote;
    }

    public String getNotes() {
        return this.notes;
    }

    public GranthiSingh notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public RecordStatus getStatus() {
        return this.status;
    }

    public GranthiSingh status(RecordStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public GranthiSingh createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public GranthiSingh createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Instant getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public GranthiSingh lastModifiedDate(Instant lastModifiedDate) {
        this.setLastModifiedDate(lastModifiedDate);
        return this;
    }

    public void setLastModifiedDate(Instant lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public GranthiSingh lastModifiedBy(String lastModifiedBy) {
        this.setLastModifiedBy(lastModifiedBy);
        return this;
    }

    public void setLastModifiedBy(String lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GranthiSingh)) {
            return false;
        }
        return getId() != null && getId().equals(((GranthiSingh) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GranthiSingh{" +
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
