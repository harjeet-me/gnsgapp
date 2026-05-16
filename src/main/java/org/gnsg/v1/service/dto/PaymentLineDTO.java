package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.PaymentLineType;

/**
 * A DTO for the {@link org.gnsg.v1.domain.PaymentLine} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentLineDTO implements Serializable {

    private Long id;

    @NotNull
    private PaymentLineType lineType;

    @NotNull
    private LocalDate lineDate;

    @Size(max = 255)
    private String description;

    @DecimalMin(value = "0")
    private BigDecimal quantity;

    @DecimalMin(value = "0")
    private BigDecimal rate;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal amount;

    @DecimalMin(value = "0")
    private BigDecimal taxAmount;

    @DecimalMin(value = "0")
    private BigDecimal netAmount;

    private Boolean visibleToGranthi;

    @Lob
    private String notes;

    @NotNull
    private PaymentBatchDTO paymentBatch;

    @NotNull
    private GranthiSinghDTO granthi;

    private RosterDutyDTO rosterDuty;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PaymentLineType getLineType() {
        return lineType;
    }

    public void setLineType(PaymentLineType lineType) {
        this.lineType = lineType;
    }

    public LocalDate getLineDate() {
        return lineDate;
    }

    public void setLineDate(LocalDate lineDate) {
        this.lineDate = lineDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getNetAmount() {
        return netAmount;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public Boolean getVisibleToGranthi() {
        return visibleToGranthi;
    }

    public void setVisibleToGranthi(Boolean visibleToGranthi) {
        this.visibleToGranthi = visibleToGranthi;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public PaymentBatchDTO getPaymentBatch() {
        return paymentBatch;
    }

    public void setPaymentBatch(PaymentBatchDTO paymentBatch) {
        this.paymentBatch = paymentBatch;
    }

    public GranthiSinghDTO getGranthi() {
        return granthi;
    }

    public void setGranthi(GranthiSinghDTO granthi) {
        this.granthi = granthi;
    }

    public RosterDutyDTO getRosterDuty() {
        return rosterDuty;
    }

    public void setRosterDuty(RosterDutyDTO rosterDuty) {
        this.rosterDuty = rosterDuty;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentLineDTO)) {
            return false;
        }

        PaymentLineDTO paymentLineDTO = (PaymentLineDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, paymentLineDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaymentLineDTO{" +
            "id=" + getId() +
            ", lineType='" + getLineType() + "'" +
            ", lineDate='" + getLineDate() + "'" +
            ", description='" + getDescription() + "'" +
            ", quantity=" + getQuantity() +
            ", rate=" + getRate() +
            ", amount=" + getAmount() +
            ", taxAmount=" + getTaxAmount() +
            ", netAmount=" + getNetAmount() +
            ", visibleToGranthi='" + getVisibleToGranthi() + "'" +
            ", notes='" + getNotes() + "'" +
            ", paymentBatch=" + getPaymentBatch() +
            ", granthi=" + getGranthi() +
            ", rosterDuty=" + getRosterDuty() +
            "}";
    }
}
