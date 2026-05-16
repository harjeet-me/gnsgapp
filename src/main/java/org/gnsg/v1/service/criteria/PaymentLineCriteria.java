package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.PaymentLineType;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.PaymentLine} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.PaymentLineResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /payment-lines?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentLineCriteria implements Serializable, Criteria {

    /**
     * Class for filtering PaymentLineType
     */
    public static class PaymentLineTypeFilter extends Filter<PaymentLineType> {

        public PaymentLineTypeFilter() {}

        public PaymentLineTypeFilter(PaymentLineTypeFilter filter) {
            super(filter);
        }

        @Override
        public PaymentLineTypeFilter copy() {
            return new PaymentLineTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private PaymentLineTypeFilter lineType;

    private LocalDateFilter lineDate;

    private StringFilter description;

    private BigDecimalFilter quantity;

    private BigDecimalFilter rate;

    private BigDecimalFilter amount;

    private BigDecimalFilter taxAmount;

    private BigDecimalFilter netAmount;

    private BooleanFilter visibleToGranthi;

    private LongFilter paymentBatchId;

    private LongFilter granthiId;

    private LongFilter rosterDutyId;

    private Boolean distinct;

    public PaymentLineCriteria() {}

    public PaymentLineCriteria(PaymentLineCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.lineType = other.optionalLineType().map(PaymentLineTypeFilter::copy).orElse(null);
        this.lineDate = other.optionalLineDate().map(LocalDateFilter::copy).orElse(null);
        this.description = other.optionalDescription().map(StringFilter::copy).orElse(null);
        this.quantity = other.optionalQuantity().map(BigDecimalFilter::copy).orElse(null);
        this.rate = other.optionalRate().map(BigDecimalFilter::copy).orElse(null);
        this.amount = other.optionalAmount().map(BigDecimalFilter::copy).orElse(null);
        this.taxAmount = other.optionalTaxAmount().map(BigDecimalFilter::copy).orElse(null);
        this.netAmount = other.optionalNetAmount().map(BigDecimalFilter::copy).orElse(null);
        this.visibleToGranthi = other.optionalVisibleToGranthi().map(BooleanFilter::copy).orElse(null);
        this.paymentBatchId = other.optionalPaymentBatchId().map(LongFilter::copy).orElse(null);
        this.granthiId = other.optionalGranthiId().map(LongFilter::copy).orElse(null);
        this.rosterDutyId = other.optionalRosterDutyId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public PaymentLineCriteria copy() {
        return new PaymentLineCriteria(this);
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

    public PaymentLineTypeFilter getLineType() {
        return lineType;
    }

    public Optional<PaymentLineTypeFilter> optionalLineType() {
        return Optional.ofNullable(lineType);
    }

    public PaymentLineTypeFilter lineType() {
        if (lineType == null) {
            setLineType(new PaymentLineTypeFilter());
        }
        return lineType;
    }

    public void setLineType(PaymentLineTypeFilter lineType) {
        this.lineType = lineType;
    }

    public LocalDateFilter getLineDate() {
        return lineDate;
    }

    public Optional<LocalDateFilter> optionalLineDate() {
        return Optional.ofNullable(lineDate);
    }

    public LocalDateFilter lineDate() {
        if (lineDate == null) {
            setLineDate(new LocalDateFilter());
        }
        return lineDate;
    }

    public void setLineDate(LocalDateFilter lineDate) {
        this.lineDate = lineDate;
    }

    public StringFilter getDescription() {
        return description;
    }

    public Optional<StringFilter> optionalDescription() {
        return Optional.ofNullable(description);
    }

    public StringFilter description() {
        if (description == null) {
            setDescription(new StringFilter());
        }
        return description;
    }

    public void setDescription(StringFilter description) {
        this.description = description;
    }

    public BigDecimalFilter getQuantity() {
        return quantity;
    }

    public Optional<BigDecimalFilter> optionalQuantity() {
        return Optional.ofNullable(quantity);
    }

    public BigDecimalFilter quantity() {
        if (quantity == null) {
            setQuantity(new BigDecimalFilter());
        }
        return quantity;
    }

    public void setQuantity(BigDecimalFilter quantity) {
        this.quantity = quantity;
    }

    public BigDecimalFilter getRate() {
        return rate;
    }

    public Optional<BigDecimalFilter> optionalRate() {
        return Optional.ofNullable(rate);
    }

    public BigDecimalFilter rate() {
        if (rate == null) {
            setRate(new BigDecimalFilter());
        }
        return rate;
    }

    public void setRate(BigDecimalFilter rate) {
        this.rate = rate;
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

    public BigDecimalFilter getTaxAmount() {
        return taxAmount;
    }

    public Optional<BigDecimalFilter> optionalTaxAmount() {
        return Optional.ofNullable(taxAmount);
    }

    public BigDecimalFilter taxAmount() {
        if (taxAmount == null) {
            setTaxAmount(new BigDecimalFilter());
        }
        return taxAmount;
    }

    public void setTaxAmount(BigDecimalFilter taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimalFilter getNetAmount() {
        return netAmount;
    }

    public Optional<BigDecimalFilter> optionalNetAmount() {
        return Optional.ofNullable(netAmount);
    }

    public BigDecimalFilter netAmount() {
        if (netAmount == null) {
            setNetAmount(new BigDecimalFilter());
        }
        return netAmount;
    }

    public void setNetAmount(BigDecimalFilter netAmount) {
        this.netAmount = netAmount;
    }

    public BooleanFilter getVisibleToGranthi() {
        return visibleToGranthi;
    }

    public Optional<BooleanFilter> optionalVisibleToGranthi() {
        return Optional.ofNullable(visibleToGranthi);
    }

    public BooleanFilter visibleToGranthi() {
        if (visibleToGranthi == null) {
            setVisibleToGranthi(new BooleanFilter());
        }
        return visibleToGranthi;
    }

    public void setVisibleToGranthi(BooleanFilter visibleToGranthi) {
        this.visibleToGranthi = visibleToGranthi;
    }

    public LongFilter getPaymentBatchId() {
        return paymentBatchId;
    }

    public Optional<LongFilter> optionalPaymentBatchId() {
        return Optional.ofNullable(paymentBatchId);
    }

    public LongFilter paymentBatchId() {
        if (paymentBatchId == null) {
            setPaymentBatchId(new LongFilter());
        }
        return paymentBatchId;
    }

    public void setPaymentBatchId(LongFilter paymentBatchId) {
        this.paymentBatchId = paymentBatchId;
    }

    public LongFilter getGranthiId() {
        return granthiId;
    }

    public Optional<LongFilter> optionalGranthiId() {
        return Optional.ofNullable(granthiId);
    }

    public LongFilter granthiId() {
        if (granthiId == null) {
            setGranthiId(new LongFilter());
        }
        return granthiId;
    }

    public void setGranthiId(LongFilter granthiId) {
        this.granthiId = granthiId;
    }

    public LongFilter getRosterDutyId() {
        return rosterDutyId;
    }

    public Optional<LongFilter> optionalRosterDutyId() {
        return Optional.ofNullable(rosterDutyId);
    }

    public LongFilter rosterDutyId() {
        if (rosterDutyId == null) {
            setRosterDutyId(new LongFilter());
        }
        return rosterDutyId;
    }

    public void setRosterDutyId(LongFilter rosterDutyId) {
        this.rosterDutyId = rosterDutyId;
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
        final PaymentLineCriteria that = (PaymentLineCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(lineType, that.lineType) &&
            Objects.equals(lineDate, that.lineDate) &&
            Objects.equals(description, that.description) &&
            Objects.equals(quantity, that.quantity) &&
            Objects.equals(rate, that.rate) &&
            Objects.equals(amount, that.amount) &&
            Objects.equals(taxAmount, that.taxAmount) &&
            Objects.equals(netAmount, that.netAmount) &&
            Objects.equals(visibleToGranthi, that.visibleToGranthi) &&
            Objects.equals(paymentBatchId, that.paymentBatchId) &&
            Objects.equals(granthiId, that.granthiId) &&
            Objects.equals(rosterDutyId, that.rosterDutyId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            lineType,
            lineDate,
            description,
            quantity,
            rate,
            amount,
            taxAmount,
            netAmount,
            visibleToGranthi,
            paymentBatchId,
            granthiId,
            rosterDutyId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaymentLineCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalLineType().map(f -> "lineType=" + f + ", ").orElse("") +
            optionalLineDate().map(f -> "lineDate=" + f + ", ").orElse("") +
            optionalDescription().map(f -> "description=" + f + ", ").orElse("") +
            optionalQuantity().map(f -> "quantity=" + f + ", ").orElse("") +
            optionalRate().map(f -> "rate=" + f + ", ").orElse("") +
            optionalAmount().map(f -> "amount=" + f + ", ").orElse("") +
            optionalTaxAmount().map(f -> "taxAmount=" + f + ", ").orElse("") +
            optionalNetAmount().map(f -> "netAmount=" + f + ", ").orElse("") +
            optionalVisibleToGranthi().map(f -> "visibleToGranthi=" + f + ", ").orElse("") +
            optionalPaymentBatchId().map(f -> "paymentBatchId=" + f + ", ").orElse("") +
            optionalGranthiId().map(f -> "granthiId=" + f + ", ").orElse("") +
            optionalRosterDutyId().map(f -> "rosterDutyId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
