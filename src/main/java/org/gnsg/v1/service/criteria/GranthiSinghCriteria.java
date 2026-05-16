package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.GranthiSinghType;
import org.gnsg.v1.domain.enumeration.RecordStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.GranthiSingh} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.GranthiSinghResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /granthi-singhs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GranthiSinghCriteria implements Serializable, Criteria {

    /**
     * Class for filtering GranthiSinghType
     */
    public static class GranthiSinghTypeFilter extends Filter<GranthiSinghType> {

        public GranthiSinghTypeFilter() {}

        public GranthiSinghTypeFilter(GranthiSinghTypeFilter filter) {
            super(filter);
        }

        @Override
        public GranthiSinghTypeFilter copy() {
            return new GranthiSinghTypeFilter(this);
        }
    }

    /**
     * Class for filtering RecordStatus
     */
    public static class RecordStatusFilter extends Filter<RecordStatus> {

        public RecordStatusFilter() {}

        public RecordStatusFilter(RecordStatusFilter filter) {
            super(filter);
        }

        @Override
        public RecordStatusFilter copy() {
            return new RecordStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private GranthiSinghTypeFilter granthiType;

    private StringFilter employeeNo;

    private StringFilter fullName;

    private StringFilter displayName;

    private StringFilter phone;

    private StringFilter email;

    private StringFilter emergencyContactName;

    private StringFilter emergencyContactPhone;

    private BigDecimalFilter defaultHourlyRate;

    private BigDecimalFilter defaultProgramRate;

    private StringFilter paymentMethod;

    private StringFilter bankOrPaymentNote;

    private RecordStatusFilter status;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private InstantFilter lastModifiedDate;

    private StringFilter lastModifiedBy;

    private Boolean distinct;

    public GranthiSinghCriteria() {}

    public GranthiSinghCriteria(GranthiSinghCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.granthiType = other.optionalGranthiType().map(GranthiSinghTypeFilter::copy).orElse(null);
        this.employeeNo = other.optionalEmployeeNo().map(StringFilter::copy).orElse(null);
        this.fullName = other.optionalFullName().map(StringFilter::copy).orElse(null);
        this.displayName = other.optionalDisplayName().map(StringFilter::copy).orElse(null);
        this.phone = other.optionalPhone().map(StringFilter::copy).orElse(null);
        this.email = other.optionalEmail().map(StringFilter::copy).orElse(null);
        this.emergencyContactName = other.optionalEmergencyContactName().map(StringFilter::copy).orElse(null);
        this.emergencyContactPhone = other.optionalEmergencyContactPhone().map(StringFilter::copy).orElse(null);
        this.defaultHourlyRate = other.optionalDefaultHourlyRate().map(BigDecimalFilter::copy).orElse(null);
        this.defaultProgramRate = other.optionalDefaultProgramRate().map(BigDecimalFilter::copy).orElse(null);
        this.paymentMethod = other.optionalPaymentMethod().map(StringFilter::copy).orElse(null);
        this.bankOrPaymentNote = other.optionalBankOrPaymentNote().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(RecordStatusFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public GranthiSinghCriteria copy() {
        return new GranthiSinghCriteria(this);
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

    public GranthiSinghTypeFilter getGranthiType() {
        return granthiType;
    }

    public Optional<GranthiSinghTypeFilter> optionalGranthiType() {
        return Optional.ofNullable(granthiType);
    }

    public GranthiSinghTypeFilter granthiType() {
        if (granthiType == null) {
            setGranthiType(new GranthiSinghTypeFilter());
        }
        return granthiType;
    }

    public void setGranthiType(GranthiSinghTypeFilter granthiType) {
        this.granthiType = granthiType;
    }

    public StringFilter getEmployeeNo() {
        return employeeNo;
    }

    public Optional<StringFilter> optionalEmployeeNo() {
        return Optional.ofNullable(employeeNo);
    }

    public StringFilter employeeNo() {
        if (employeeNo == null) {
            setEmployeeNo(new StringFilter());
        }
        return employeeNo;
    }

    public void setEmployeeNo(StringFilter employeeNo) {
        this.employeeNo = employeeNo;
    }

    public StringFilter getFullName() {
        return fullName;
    }

    public Optional<StringFilter> optionalFullName() {
        return Optional.ofNullable(fullName);
    }

    public StringFilter fullName() {
        if (fullName == null) {
            setFullName(new StringFilter());
        }
        return fullName;
    }

    public void setFullName(StringFilter fullName) {
        this.fullName = fullName;
    }

    public StringFilter getDisplayName() {
        return displayName;
    }

    public Optional<StringFilter> optionalDisplayName() {
        return Optional.ofNullable(displayName);
    }

    public StringFilter displayName() {
        if (displayName == null) {
            setDisplayName(new StringFilter());
        }
        return displayName;
    }

    public void setDisplayName(StringFilter displayName) {
        this.displayName = displayName;
    }

    public StringFilter getPhone() {
        return phone;
    }

    public Optional<StringFilter> optionalPhone() {
        return Optional.ofNullable(phone);
    }

    public StringFilter phone() {
        if (phone == null) {
            setPhone(new StringFilter());
        }
        return phone;
    }

    public void setPhone(StringFilter phone) {
        this.phone = phone;
    }

    public StringFilter getEmail() {
        return email;
    }

    public Optional<StringFilter> optionalEmail() {
        return Optional.ofNullable(email);
    }

    public StringFilter email() {
        if (email == null) {
            setEmail(new StringFilter());
        }
        return email;
    }

    public void setEmail(StringFilter email) {
        this.email = email;
    }

    public StringFilter getEmergencyContactName() {
        return emergencyContactName;
    }

    public Optional<StringFilter> optionalEmergencyContactName() {
        return Optional.ofNullable(emergencyContactName);
    }

    public StringFilter emergencyContactName() {
        if (emergencyContactName == null) {
            setEmergencyContactName(new StringFilter());
        }
        return emergencyContactName;
    }

    public void setEmergencyContactName(StringFilter emergencyContactName) {
        this.emergencyContactName = emergencyContactName;
    }

    public StringFilter getEmergencyContactPhone() {
        return emergencyContactPhone;
    }

    public Optional<StringFilter> optionalEmergencyContactPhone() {
        return Optional.ofNullable(emergencyContactPhone);
    }

    public StringFilter emergencyContactPhone() {
        if (emergencyContactPhone == null) {
            setEmergencyContactPhone(new StringFilter());
        }
        return emergencyContactPhone;
    }

    public void setEmergencyContactPhone(StringFilter emergencyContactPhone) {
        this.emergencyContactPhone = emergencyContactPhone;
    }

    public BigDecimalFilter getDefaultHourlyRate() {
        return defaultHourlyRate;
    }

    public Optional<BigDecimalFilter> optionalDefaultHourlyRate() {
        return Optional.ofNullable(defaultHourlyRate);
    }

    public BigDecimalFilter defaultHourlyRate() {
        if (defaultHourlyRate == null) {
            setDefaultHourlyRate(new BigDecimalFilter());
        }
        return defaultHourlyRate;
    }

    public void setDefaultHourlyRate(BigDecimalFilter defaultHourlyRate) {
        this.defaultHourlyRate = defaultHourlyRate;
    }

    public BigDecimalFilter getDefaultProgramRate() {
        return defaultProgramRate;
    }

    public Optional<BigDecimalFilter> optionalDefaultProgramRate() {
        return Optional.ofNullable(defaultProgramRate);
    }

    public BigDecimalFilter defaultProgramRate() {
        if (defaultProgramRate == null) {
            setDefaultProgramRate(new BigDecimalFilter());
        }
        return defaultProgramRate;
    }

    public void setDefaultProgramRate(BigDecimalFilter defaultProgramRate) {
        this.defaultProgramRate = defaultProgramRate;
    }

    public StringFilter getPaymentMethod() {
        return paymentMethod;
    }

    public Optional<StringFilter> optionalPaymentMethod() {
        return Optional.ofNullable(paymentMethod);
    }

    public StringFilter paymentMethod() {
        if (paymentMethod == null) {
            setPaymentMethod(new StringFilter());
        }
        return paymentMethod;
    }

    public void setPaymentMethod(StringFilter paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public StringFilter getBankOrPaymentNote() {
        return bankOrPaymentNote;
    }

    public Optional<StringFilter> optionalBankOrPaymentNote() {
        return Optional.ofNullable(bankOrPaymentNote);
    }

    public StringFilter bankOrPaymentNote() {
        if (bankOrPaymentNote == null) {
            setBankOrPaymentNote(new StringFilter());
        }
        return bankOrPaymentNote;
    }

    public void setBankOrPaymentNote(StringFilter bankOrPaymentNote) {
        this.bankOrPaymentNote = bankOrPaymentNote;
    }

    public RecordStatusFilter getStatus() {
        return status;
    }

    public Optional<RecordStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public RecordStatusFilter status() {
        if (status == null) {
            setStatus(new RecordStatusFilter());
        }
        return status;
    }

    public void setStatus(RecordStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getCreatedDate() {
        return createdDate;
    }

    public Optional<InstantFilter> optionalCreatedDate() {
        return Optional.ofNullable(createdDate);
    }

    public InstantFilter createdDate() {
        if (createdDate == null) {
            setCreatedDate(new InstantFilter());
        }
        return createdDate;
    }

    public void setCreatedDate(InstantFilter createdDate) {
        this.createdDate = createdDate;
    }

    public StringFilter getCreatedBy() {
        return createdBy;
    }

    public Optional<StringFilter> optionalCreatedBy() {
        return Optional.ofNullable(createdBy);
    }

    public StringFilter createdBy() {
        if (createdBy == null) {
            setCreatedBy(new StringFilter());
        }
        return createdBy;
    }

    public void setCreatedBy(StringFilter createdBy) {
        this.createdBy = createdBy;
    }

    public InstantFilter getLastModifiedDate() {
        return lastModifiedDate;
    }

    public Optional<InstantFilter> optionalLastModifiedDate() {
        return Optional.ofNullable(lastModifiedDate);
    }

    public InstantFilter lastModifiedDate() {
        if (lastModifiedDate == null) {
            setLastModifiedDate(new InstantFilter());
        }
        return lastModifiedDate;
    }

    public void setLastModifiedDate(InstantFilter lastModifiedDate) {
        this.lastModifiedDate = lastModifiedDate;
    }

    public StringFilter getLastModifiedBy() {
        return lastModifiedBy;
    }

    public Optional<StringFilter> optionalLastModifiedBy() {
        return Optional.ofNullable(lastModifiedBy);
    }

    public StringFilter lastModifiedBy() {
        if (lastModifiedBy == null) {
            setLastModifiedBy(new StringFilter());
        }
        return lastModifiedBy;
    }

    public void setLastModifiedBy(StringFilter lastModifiedBy) {
        this.lastModifiedBy = lastModifiedBy;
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
        final GranthiSinghCriteria that = (GranthiSinghCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(granthiType, that.granthiType) &&
            Objects.equals(employeeNo, that.employeeNo) &&
            Objects.equals(fullName, that.fullName) &&
            Objects.equals(displayName, that.displayName) &&
            Objects.equals(phone, that.phone) &&
            Objects.equals(email, that.email) &&
            Objects.equals(emergencyContactName, that.emergencyContactName) &&
            Objects.equals(emergencyContactPhone, that.emergencyContactPhone) &&
            Objects.equals(defaultHourlyRate, that.defaultHourlyRate) &&
            Objects.equals(defaultProgramRate, that.defaultProgramRate) &&
            Objects.equals(paymentMethod, that.paymentMethod) &&
            Objects.equals(bankOrPaymentNote, that.bankOrPaymentNote) &&
            Objects.equals(status, that.status) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            granthiType,
            employeeNo,
            fullName,
            displayName,
            phone,
            email,
            emergencyContactName,
            emergencyContactPhone,
            defaultHourlyRate,
            defaultProgramRate,
            paymentMethod,
            bankOrPaymentNote,
            status,
            createdDate,
            createdBy,
            lastModifiedDate,
            lastModifiedBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GranthiSinghCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalGranthiType().map(f -> "granthiType=" + f + ", ").orElse("") +
            optionalEmployeeNo().map(f -> "employeeNo=" + f + ", ").orElse("") +
            optionalFullName().map(f -> "fullName=" + f + ", ").orElse("") +
            optionalDisplayName().map(f -> "displayName=" + f + ", ").orElse("") +
            optionalPhone().map(f -> "phone=" + f + ", ").orElse("") +
            optionalEmail().map(f -> "email=" + f + ", ").orElse("") +
            optionalEmergencyContactName().map(f -> "emergencyContactName=" + f + ", ").orElse("") +
            optionalEmergencyContactPhone().map(f -> "emergencyContactPhone=" + f + ", ").orElse("") +
            optionalDefaultHourlyRate().map(f -> "defaultHourlyRate=" + f + ", ").orElse("") +
            optionalDefaultProgramRate().map(f -> "defaultProgramRate=" + f + ", ").orElse("") +
            optionalPaymentMethod().map(f -> "paymentMethod=" + f + ", ").orElse("") +
            optionalBankOrPaymentNote().map(f -> "bankOrPaymentNote=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
