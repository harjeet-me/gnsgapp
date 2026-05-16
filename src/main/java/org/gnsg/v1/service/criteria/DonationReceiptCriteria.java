package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.DonationReceiptStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.DonationReceipt} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.DonationReceiptResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /donation-receipts?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DonationReceiptCriteria implements Serializable, Criteria {

    /**
     * Class for filtering DonationReceiptStatus
     */
    public static class DonationReceiptStatusFilter extends Filter<DonationReceiptStatus> {

        public DonationReceiptStatusFilter() {}

        public DonationReceiptStatusFilter(DonationReceiptStatusFilter filter) {
            super(filter);
        }

        @Override
        public DonationReceiptStatusFilter copy() {
            return new DonationReceiptStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter receiptNo;

    private StringFilter donorName;

    private StringFilter donorPhone;

    private StringFilter donorEmail;

    private LocalDateFilter donationDate;

    private BigDecimalFilter amount;

    private StringFilter donationCategory;

    private StringFilter paymentMethod;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private DonationReceiptStatusFilter status;

    private InstantFilter emailedAt;

    private StringFilter issuedBy;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public DonationReceiptCriteria() {}

    public DonationReceiptCriteria(DonationReceiptCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.receiptNo = other.optionalReceiptNo().map(StringFilter::copy).orElse(null);
        this.donorName = other.optionalDonorName().map(StringFilter::copy).orElse(null);
        this.donorPhone = other.optionalDonorPhone().map(StringFilter::copy).orElse(null);
        this.donorEmail = other.optionalDonorEmail().map(StringFilter::copy).orElse(null);
        this.donationDate = other.optionalDonationDate().map(LocalDateFilter::copy).orElse(null);
        this.amount = other.optionalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.donationCategory = other.optionalDonationCategory().map(StringFilter::copy).orElse(null);
        this.paymentMethod = other.optionalPaymentMethod().map(StringFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(DonationReceiptStatusFilter::copy).orElse(null);
        this.emailedAt = other.optionalEmailedAt().map(InstantFilter::copy).orElse(null);
        this.issuedBy = other.optionalIssuedBy().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public DonationReceiptCriteria copy() {
        return new DonationReceiptCriteria(this);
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

    public StringFilter getReceiptNo() {
        return receiptNo;
    }

    public Optional<StringFilter> optionalReceiptNo() {
        return Optional.ofNullable(receiptNo);
    }

    public StringFilter receiptNo() {
        if (receiptNo == null) {
            setReceiptNo(new StringFilter());
        }
        return receiptNo;
    }

    public void setReceiptNo(StringFilter receiptNo) {
        this.receiptNo = receiptNo;
    }

    public StringFilter getDonorName() {
        return donorName;
    }

    public Optional<StringFilter> optionalDonorName() {
        return Optional.ofNullable(donorName);
    }

    public StringFilter donorName() {
        if (donorName == null) {
            setDonorName(new StringFilter());
        }
        return donorName;
    }

    public void setDonorName(StringFilter donorName) {
        this.donorName = donorName;
    }

    public StringFilter getDonorPhone() {
        return donorPhone;
    }

    public Optional<StringFilter> optionalDonorPhone() {
        return Optional.ofNullable(donorPhone);
    }

    public StringFilter donorPhone() {
        if (donorPhone == null) {
            setDonorPhone(new StringFilter());
        }
        return donorPhone;
    }

    public void setDonorPhone(StringFilter donorPhone) {
        this.donorPhone = donorPhone;
    }

    public StringFilter getDonorEmail() {
        return donorEmail;
    }

    public Optional<StringFilter> optionalDonorEmail() {
        return Optional.ofNullable(donorEmail);
    }

    public StringFilter donorEmail() {
        if (donorEmail == null) {
            setDonorEmail(new StringFilter());
        }
        return donorEmail;
    }

    public void setDonorEmail(StringFilter donorEmail) {
        this.donorEmail = donorEmail;
    }

    public LocalDateFilter getDonationDate() {
        return donationDate;
    }

    public Optional<LocalDateFilter> optionalDonationDate() {
        return Optional.ofNullable(donationDate);
    }

    public LocalDateFilter donationDate() {
        if (donationDate == null) {
            setDonationDate(new LocalDateFilter());
        }
        return donationDate;
    }

    public void setDonationDate(LocalDateFilter donationDate) {
        this.donationDate = donationDate;
    }

    public BigDecimalFilter getAmount() {
        return amount;
    }

    public Optional<BigDecimalFilter> optionalAmount() {
        return Optional.ofNullable(amount);
    }

    public BigDecimalFilter amount() {
        if (amount == null) {
            setAmount(new BigDecimalFilter());
        }
        return amount;
    }

    public void setAmount(BigDecimalFilter amount) {
        this.amount = amount;
    }

    public StringFilter getDonationCategory() {
        return donationCategory;
    }

    public Optional<StringFilter> optionalDonationCategory() {
        return Optional.ofNullable(donationCategory);
    }

    public StringFilter donationCategory() {
        if (donationCategory == null) {
            setDonationCategory(new StringFilter());
        }
        return donationCategory;
    }

    public void setDonationCategory(StringFilter donationCategory) {
        this.donationCategory = donationCategory;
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

    public StringFilter getReferenceType() {
        return referenceType;
    }

    public Optional<StringFilter> optionalReferenceType() {
        return Optional.ofNullable(referenceType);
    }

    public StringFilter referenceType() {
        if (referenceType == null) {
            setReferenceType(new StringFilter());
        }
        return referenceType;
    }

    public void setReferenceType(StringFilter referenceType) {
        this.referenceType = referenceType;
    }

    public StringFilter getReferenceNo() {
        return referenceNo;
    }

    public Optional<StringFilter> optionalReferenceNo() {
        return Optional.ofNullable(referenceNo);
    }

    public StringFilter referenceNo() {
        if (referenceNo == null) {
            setReferenceNo(new StringFilter());
        }
        return referenceNo;
    }

    public void setReferenceNo(StringFilter referenceNo) {
        this.referenceNo = referenceNo;
    }

    public DonationReceiptStatusFilter getStatus() {
        return status;
    }

    public Optional<DonationReceiptStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public DonationReceiptStatusFilter status() {
        if (status == null) {
            setStatus(new DonationReceiptStatusFilter());
        }
        return status;
    }

    public void setStatus(DonationReceiptStatusFilter status) {
        this.status = status;
    }

    public InstantFilter getEmailedAt() {
        return emailedAt;
    }

    public Optional<InstantFilter> optionalEmailedAt() {
        return Optional.ofNullable(emailedAt);
    }

    public InstantFilter emailedAt() {
        if (emailedAt == null) {
            setEmailedAt(new InstantFilter());
        }
        return emailedAt;
    }

    public void setEmailedAt(InstantFilter emailedAt) {
        this.emailedAt = emailedAt;
    }

    public StringFilter getIssuedBy() {
        return issuedBy;
    }

    public Optional<StringFilter> optionalIssuedBy() {
        return Optional.ofNullable(issuedBy);
    }

    public StringFilter issuedBy() {
        if (issuedBy == null) {
            setIssuedBy(new StringFilter());
        }
        return issuedBy;
    }

    public void setIssuedBy(StringFilter issuedBy) {
        this.issuedBy = issuedBy;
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
        final DonationReceiptCriteria that = (DonationReceiptCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(receiptNo, that.receiptNo) &&
            Objects.equals(donorName, that.donorName) &&
            Objects.equals(donorPhone, that.donorPhone) &&
            Objects.equals(donorEmail, that.donorEmail) &&
            Objects.equals(donationDate, that.donationDate) &&
            Objects.equals(amount, that.amount) &&
            Objects.equals(donationCategory, that.donationCategory) &&
            Objects.equals(paymentMethod, that.paymentMethod) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(status, that.status) &&
            Objects.equals(emailedAt, that.emailedAt) &&
            Objects.equals(issuedBy, that.issuedBy) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            receiptNo,
            donorName,
            donorPhone,
            donorEmail,
            donationDate,
            amount,
            donationCategory,
            paymentMethod,
            referenceType,
            referenceNo,
            status,
            emailedAt,
            issuedBy,
            createdDate,
            createdBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DonationReceiptCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReceiptNo().map(f -> "receiptNo=" + f + ", ").orElse("") +
            optionalDonorName().map(f -> "donorName=" + f + ", ").orElse("") +
            optionalDonorPhone().map(f -> "donorPhone=" + f + ", ").orElse("") +
            optionalDonorEmail().map(f -> "donorEmail=" + f + ", ").orElse("") +
            optionalDonationDate().map(f -> "donationDate=" + f + ", ").orElse("") +
            optionalAmount().map(f -> "amount=" + f + ", ").orElse("") +
            optionalDonationCategory().map(f -> "donationCategory=" + f + ", ").orElse("") +
            optionalPaymentMethod().map(f -> "paymentMethod=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalEmailedAt().map(f -> "emailedAt=" + f + ", ").orElse("") +
            optionalIssuedBy().map(f -> "issuedBy=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
