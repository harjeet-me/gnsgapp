package org.gnsg.v1.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.PaymentLineType;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A PaymentLine.
 */
@Entity
@Table(name = "payment_line")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PaymentLine implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "line_type", nullable = false)
    private PaymentLineType lineType;

    @NotNull
    @Column(name = "line_date", nullable = false)
    private LocalDate lineDate;

    @Size(max = 255)
    @Column(name = "description", length = 255)
    private String description;

    @DecimalMin(value = "0")
    @Column(name = "quantity", precision = 21, scale = 2)
    private BigDecimal quantity;

    @DecimalMin(value = "0")
    @Column(name = "rate", precision = 21, scale = 2)
    private BigDecimal rate;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "amount", precision = 21, scale = 2, nullable = false)
    private BigDecimal amount;

    @DecimalMin(value = "0")
    @Column(name = "tax_amount", precision = 21, scale = 2)
    private BigDecimal taxAmount;

    @DecimalMin(value = "0")
    @Column(name = "net_amount", precision = 21, scale = 2)
    private BigDecimal netAmount;

    @Column(name = "visible_to_granthi")
    private Boolean visibleToGranthi;

    @Lob
    @Column(name = "notes")
    private String notes;

    @ManyToOne(optional = false)
    @NotNull
    private PaymentBatch paymentBatch;

    @ManyToOne(optional = false)
    @NotNull
    private GranthiSingh granthi;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "assignedGranthi", "booking", "anandKarajBooking" }, allowSetters = true)
    private RosterDuty rosterDuty;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public PaymentLine id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PaymentLineType getLineType() {
        return this.lineType;
    }

    public PaymentLine lineType(PaymentLineType lineType) {
        this.setLineType(lineType);
        return this;
    }

    public void setLineType(PaymentLineType lineType) {
        this.lineType = lineType;
    }

    public LocalDate getLineDate() {
        return this.lineDate;
    }

    public PaymentLine lineDate(LocalDate lineDate) {
        this.setLineDate(lineDate);
        return this;
    }

    public void setLineDate(LocalDate lineDate) {
        this.lineDate = lineDate;
    }

    public String getDescription() {
        return this.description;
    }

    public PaymentLine description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public PaymentLine quantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getRate() {
        return this.rate;
    }

    public PaymentLine rate(BigDecimal rate) {
        this.setRate(rate);
        return this;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public PaymentLine amount(BigDecimal amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getTaxAmount() {
        return this.taxAmount;
    }

    public PaymentLine taxAmount(BigDecimal taxAmount) {
        this.setTaxAmount(taxAmount);
        return this;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getNetAmount() {
        return this.netAmount;
    }

    public PaymentLine netAmount(BigDecimal netAmount) {
        this.setNetAmount(netAmount);
        return this;
    }

    public void setNetAmount(BigDecimal netAmount) {
        this.netAmount = netAmount;
    }

    public Boolean getVisibleToGranthi() {
        return this.visibleToGranthi;
    }

    public PaymentLine visibleToGranthi(Boolean visibleToGranthi) {
        this.setVisibleToGranthi(visibleToGranthi);
        return this;
    }

    public void setVisibleToGranthi(Boolean visibleToGranthi) {
        this.visibleToGranthi = visibleToGranthi;
    }

    public String getNotes() {
        return this.notes;
    }

    public PaymentLine notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public PaymentBatch getPaymentBatch() {
        return this.paymentBatch;
    }

    public void setPaymentBatch(PaymentBatch paymentBatch) {
        this.paymentBatch = paymentBatch;
    }

    public PaymentLine paymentBatch(PaymentBatch paymentBatch) {
        this.setPaymentBatch(paymentBatch);
        return this;
    }

    public GranthiSingh getGranthi() {
        return this.granthi;
    }

    public void setGranthi(GranthiSingh granthiSingh) {
        this.granthi = granthiSingh;
    }

    public PaymentLine granthi(GranthiSingh granthiSingh) {
        this.setGranthi(granthiSingh);
        return this;
    }

    public RosterDuty getRosterDuty() {
        return this.rosterDuty;
    }

    public void setRosterDuty(RosterDuty rosterDuty) {
        this.rosterDuty = rosterDuty;
    }

    public PaymentLine rosterDuty(RosterDuty rosterDuty) {
        this.setRosterDuty(rosterDuty);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PaymentLine)) {
            return false;
        }
        return getId() != null && getId().equals(((PaymentLine) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PaymentLine{" +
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
            "}";
    }
}
