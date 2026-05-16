package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.DonationReceiptStatus;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A DonationReceipt.
 */
@Entity
@Table(name = "donation_receipt")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DonationReceipt implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 80)
    @Column(name = "receipt_no", length = 80, nullable = false, unique = true)
    private String receiptNo;

    @NotNull
    @Size(max = 150)
    @Column(name = "donor_name", length = 150, nullable = false)
    private String donorName;

    @Size(max = 30)
    @Column(name = "donor_phone", length = 30)
    private String donorPhone;

    @Size(max = 120)
    @Column(name = "donor_email", length = 120)
    private String donorEmail;

    @Lob
    @Column(name = "donor_address")
    private String donorAddress;

    @NotNull
    @Column(name = "donation_date", nullable = false)
    private LocalDate donationDate;

    @NotNull
    @DecimalMin(value = "0")
    @Column(name = "amount", precision = 21, scale = 2, nullable = false)
    private BigDecimal amount;

    @Size(max = 100)
    @Column(name = "donation_category", length = 100)
    private String donationCategory;

    @Size(max = 80)
    @Column(name = "payment_method", length = 80)
    private String paymentMethod;

    @Size(max = 80)
    @Column(name = "reference_type", length = 80)
    private String referenceType;

    @Size(max = 80)
    @Column(name = "reference_no", length = 80)
    private String referenceNo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private DonationReceiptStatus status;

    @Lob
    @Column(name = "receipt_text")
    private String receiptText;

    @Column(name = "emailed_at")
    private Instant emailedAt;

    @Size(max = 100)
    @Column(name = "issued_by", length = 100)
    private String issuedBy;

    @Lob
    @Column(name = "notes")
    private String notes;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public DonationReceipt id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReceiptNo() {
        return this.receiptNo;
    }

    public DonationReceipt receiptNo(String receiptNo) {
        this.setReceiptNo(receiptNo);
        return this;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getDonorName() {
        return this.donorName;
    }

    public DonationReceipt donorName(String donorName) {
        this.setDonorName(donorName);
        return this;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getDonorPhone() {
        return this.donorPhone;
    }

    public DonationReceipt donorPhone(String donorPhone) {
        this.setDonorPhone(donorPhone);
        return this;
    }

    public void setDonorPhone(String donorPhone) {
        this.donorPhone = donorPhone;
    }

    public String getDonorEmail() {
        return this.donorEmail;
    }

    public DonationReceipt donorEmail(String donorEmail) {
        this.setDonorEmail(donorEmail);
        return this;
    }

    public void setDonorEmail(String donorEmail) {
        this.donorEmail = donorEmail;
    }

    public String getDonorAddress() {
        return this.donorAddress;
    }

    public DonationReceipt donorAddress(String donorAddress) {
        this.setDonorAddress(donorAddress);
        return this;
    }

    public void setDonorAddress(String donorAddress) {
        this.donorAddress = donorAddress;
    }

    public LocalDate getDonationDate() {
        return this.donationDate;
    }

    public DonationReceipt donationDate(LocalDate donationDate) {
        this.setDonationDate(donationDate);
        return this;
    }

    public void setDonationDate(LocalDate donationDate) {
        this.donationDate = donationDate;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public DonationReceipt amount(BigDecimal amount) {
        this.setAmount(amount);
        return this;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDonationCategory() {
        return this.donationCategory;
    }

    public DonationReceipt donationCategory(String donationCategory) {
        this.setDonationCategory(donationCategory);
        return this;
    }

    public void setDonationCategory(String donationCategory) {
        this.donationCategory = donationCategory;
    }

    public String getPaymentMethod() {
        return this.paymentMethod;
    }

    public DonationReceipt paymentMethod(String paymentMethod) {
        this.setPaymentMethod(paymentMethod);
        return this;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getReferenceType() {
        return this.referenceType;
    }

    public DonationReceipt referenceType(String referenceType) {
        this.setReferenceType(referenceType);
        return this;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return this.referenceNo;
    }

    public DonationReceipt referenceNo(String referenceNo) {
        this.setReferenceNo(referenceNo);
        return this;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public DonationReceiptStatus getStatus() {
        return this.status;
    }

    public DonationReceipt status(DonationReceiptStatus status) {
        this.setStatus(status);
        return this;
    }

    public void setStatus(DonationReceiptStatus status) {
        this.status = status;
    }

    public String getReceiptText() {
        return this.receiptText;
    }

    public DonationReceipt receiptText(String receiptText) {
        this.setReceiptText(receiptText);
        return this;
    }

    public void setReceiptText(String receiptText) {
        this.receiptText = receiptText;
    }

    public Instant getEmailedAt() {
        return this.emailedAt;
    }

    public DonationReceipt emailedAt(Instant emailedAt) {
        this.setEmailedAt(emailedAt);
        return this;
    }

    public void setEmailedAt(Instant emailedAt) {
        this.emailedAt = emailedAt;
    }

    public String getIssuedBy() {
        return this.issuedBy;
    }

    public DonationReceipt issuedBy(String issuedBy) {
        this.setIssuedBy(issuedBy);
        return this;
    }

    public void setIssuedBy(String issuedBy) {
        this.issuedBy = issuedBy;
    }

    public String getNotes() {
        return this.notes;
    }

    public DonationReceipt notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public DonationReceipt createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public DonationReceipt createdBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DonationReceipt)) {
            return false;
        }
        return getId() != null && getId().equals(((DonationReceipt) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DonationReceipt{" +
            "id=" + getId() +
            ", receiptNo='" + getReceiptNo() + "'" +
            ", donorName='" + getDonorName() + "'" +
            ", donorPhone='" + getDonorPhone() + "'" +
            ", donorEmail='" + getDonorEmail() + "'" +
            ", donorAddress='" + getDonorAddress() + "'" +
            ", donationDate='" + getDonationDate() + "'" +
            ", amount=" + getAmount() +
            ", donationCategory='" + getDonationCategory() + "'" +
            ", paymentMethod='" + getPaymentMethod() + "'" +
            ", referenceType='" + getReferenceType() + "'" +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", status='" + getStatus() + "'" +
            ", receiptText='" + getReceiptText() + "'" +
            ", emailedAt='" + getEmailedAt() + "'" +
            ", issuedBy='" + getIssuedBy() + "'" +
            ", notes='" + getNotes() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            "}";
    }
}
