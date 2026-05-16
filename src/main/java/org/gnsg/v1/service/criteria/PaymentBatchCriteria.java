package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.PaymentStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.PaymentBatch} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.PaymentBatchResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /payment-batches?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentBatchCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PaymentStatus
     */
    public static class PaymentStatusFilter extends Filter<PaymentStatus> {

        public PaymentStatusFilter() {}

        public PaymentStatusFilter(PaymentStatusFilter filter) {
            super(filter);
        }

        @Override
        public PaymentStatusFilter copy() {
            return new PaymentStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter batchNo;

    private LocalDateFilter periodStartDate;

    private LocalDateFilter periodEndDate;

    private IntegerFilter totalLines;

    private IntegerFilter totalDuties;

    private BigDecimalFilter totalAmount;

    private PaymentStatusFilter status;

    private StringFilter approvedBy;

    private InstantFilter approvedDate;

    private InstantFilter paidDate;

    private StringFilter paymentMethod;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private InstantFilter lastModifiedDate;

    private StringFilter lastModifiedBy;

    private BooleanFilter archived;

    private Boolean distinct;

    public PaymentBatchCriteria() {}

    public PaymentBatchCriteria(PaymentBatchCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.batchNo = other.optionalBatchNo().map(StringFilter::copy).orElse(null);
        this.periodStartDate = other.optionalPeriodStartDate().map(LocalDateFilter::copy).orElse(null);
        this.periodEndDate = other.optionalPeriodEndDate().map(LocalDateFilter::copy).orElse(null);
        this.totalLines = other.optionalTotalLines().map(IntegerFilter::copy).orElse(null);
        this.totalDuties = other.optionalTotalDuties().map(IntegerFilter::copy).orElse(null);
        this.totalAmount = other.optionalTotalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(PaymentStatusFilter::copy).orElse(null);
        this.approvedBy = other.optionalApprovedBy().map(StringFilter::copy).orElse(null);
        this.approvedDate = other.optionalApprovedDate().map(InstantFilter::copy).orElse(null);
        this.paidDate = other.optionalPaidDate().map(InstantFilter::copy).orElse(null);
        this.paymentMethod = other.optionalPaymentMethod().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.lastModifiedDate = other.optionalLastModifiedDate().map(InstantFilter::copy).orElse(null);
        this.lastModifiedBy = other.optionalLastModifiedBy().map(StringFilter::copy).orElse(null);
        this.archived = other.optionalArchived().map(BooleanFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PaymentBatchCriteria copy() {
        return new PaymentBatchCriteria(this);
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

    public StringFilter getBatchNo() {
        return batchNo;
    }

    public Optional<StringFilter> optionalBatchNo() {
        return Optional.ofNullable(batchNo);
    }

    public StringFilter batchNo() {
        if (batchNo == null) {
            setBatchNo(new StringFilter());
        }
        return batchNo;
    }

    public void setBatchNo(StringFilter batchNo) {
        this.batchNo = batchNo;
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

    public IntegerFilter getTotalLines() {
        return totalLines;
    }

    public Optional<IntegerFilter> optionalTotalLines() {
        return Optional.ofNullable(totalLines);
    }

    public IntegerFilter totalLines() {
        if (totalLines == null) {
            setTotalLines(new IntegerFilter());
        }
        return totalLines;
    }

    public void setTotalLines(IntegerFilter totalLines) {
        this.totalLines = totalLines;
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

    public BigDecimalFilter getTotalAmount() {
        return totalAmount;
    }

    public Optional<BigDecimalFilter> optionalTotalAmount() {
        return Optional.ofNullable(totalAmount);
    }

    public BigDecimalFilter totalAmount() {
        if (totalAmount == null) {
            setTotalAmount(new BigDecimalFilter());
        }
        return totalAmount;
    }

    public void setTotalAmount(BigDecimalFilter totalAmount) {
        this.totalAmount = totalAmount;
    }

    public PaymentStatusFilter getStatus() {
        return status;
    }

    public Optional<PaymentStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public PaymentStatusFilter status() {
        if (status == null) {
            setStatus(new PaymentStatusFilter());
        }
        return status;
    }

    public void setStatus(PaymentStatusFilter status) {
        this.status = status;
    }

    public StringFilter getApprovedBy() {
        return approvedBy;
    }

    public Optional<StringFilter> optionalApprovedBy() {
        return Optional.ofNullable(approvedBy);
    }

    public StringFilter approvedBy() {
        if (approvedBy == null) {
            setApprovedBy(new StringFilter());
        }
        return approvedBy;
    }

    public void setApprovedBy(StringFilter approvedBy) {
        this.approvedBy = approvedBy;
    }

    public InstantFilter getApprovedDate() {
        return approvedDate;
    }

    public Optional<InstantFilter> optionalApprovedDate() {
        return Optional.ofNullable(approvedDate);
    }

    public InstantFilter approvedDate() {
        if (approvedDate == null) {
            setApprovedDate(new InstantFilter());
        }
        return approvedDate;
    }

    public void setApprovedDate(InstantFilter approvedDate) {
        this.approvedDate = approvedDate;
    }

    public InstantFilter getPaidDate() {
        return paidDate;
    }

    public Optional<InstantFilter> optionalPaidDate() {
        return Optional.ofNullable(paidDate);
    }

    public InstantFilter paidDate() {
        if (paidDate == null) {
            setPaidDate(new InstantFilter());
        }
        return paidDate;
    }

    public void setPaidDate(InstantFilter paidDate) {
        this.paidDate = paidDate;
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

    public BooleanFilter getArchived() {
        return archived;
    }

    public Optional<BooleanFilter> optionalArchived() {
        return Optional.ofNullable(archived);
    }

    public BooleanFilter archived() {
        if (archived == null) {
            setArchived(new BooleanFilter());
        }
        return archived;
    }

    public void setArchived(BooleanFilter archived) {
        this.archived = archived;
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
        final PaymentBatchCriteria that = (PaymentBatchCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(batchNo, that.batchNo) &&
            Objects.equals(periodStartDate, that.periodStartDate) &&
            Objects.equals(periodEndDate, that.periodEndDate) &&
            Objects.equals(totalLines, that.totalLines) &&
            Objects.equals(totalDuties, that.totalDuties) &&
            Objects.equals(totalAmount, that.totalAmount) &&
            Objects.equals(status, that.status) &&
            Objects.equals(approvedBy, that.approvedBy) &&
            Objects.equals(approvedDate, that.approvedDate) &&
            Objects.equals(paidDate, that.paidDate) &&
            Objects.equals(paymentMethod, that.paymentMethod) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(lastModifiedDate, that.lastModifiedDate) &&
            Objects.equals(lastModifiedBy, that.lastModifiedBy) &&
            Objects.equals(archived, that.archived) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            batchNo,
            periodStartDate,
            periodEndDate,
            totalLines,
            totalDuties,
            totalAmount,
            status,
            approvedBy,
            approvedDate,
            paidDate,
            paymentMethod,
            createdDate,
            createdBy,
            lastModifiedDate,
            lastModifiedBy,
            archived,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaymentBatchCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalBatchNo().map(f -> "batchNo=" + f + ", ").orElse("") +
            optionalPeriodStartDate().map(f -> "periodStartDate=" + f + ", ").orElse("") +
            optionalPeriodEndDate().map(f -> "periodEndDate=" + f + ", ").orElse("") +
            optionalTotalLines().map(f -> "totalLines=" + f + ", ").orElse("") +
            optionalTotalDuties().map(f -> "totalDuties=" + f + ", ").orElse("") +
            optionalTotalAmount().map(f -> "totalAmount=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalApprovedBy().map(f -> "approvedBy=" + f + ", ").orElse("") +
            optionalApprovedDate().map(f -> "approvedDate=" + f + ", ").orElse("") +
            optionalPaidDate().map(f -> "paidDate=" + f + ", ").orElse("") +
            optionalPaymentMethod().map(f -> "paymentMethod=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalLastModifiedDate().map(f -> "lastModifiedDate=" + f + ", ").orElse("") +
            optionalLastModifiedBy().map(f -> "lastModifiedBy=" + f + ", ").orElse("") +
            optionalArchived().map(f -> "archived=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
