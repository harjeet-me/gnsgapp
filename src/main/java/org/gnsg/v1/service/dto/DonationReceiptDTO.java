package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.DonationReceiptStatus;

/**
 * A DTO for the {@link org.gnsg.v1.domain.DonationReceipt} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class DonationReceiptDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 80)
    private String receiptNo;

    @NotNull
    @Size(max = 150)
    private String donorName;

    @Size(max = 30)
    private String donorPhone;

    @Size(max = 120)
    private String donorEmail;

    @Lob
    private String donorAddress;

    @NotNull
    private LocalDate donationDate;

    @NotNull
    @DecimalMin(value = "0")
    private BigDecimal amount;

    @Size(max = 100)
    private String donationCategory;

    @Size(max = 80)
    private String paymentMethod;

    @Size(max = 80)
    private String referenceType;

    @Size(max = 80)
    private String referenceNo;

    @NotNull
    private DonationReceiptStatus status;

    @Lob
    private String receiptText;

    private Instant emailedAt;

    @Size(max = 100)
    private String issuedBy;

    @Lob
    private String notes;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getDonorPhone() {
        return donorPhone;
    }

    public void setDonorPhone(String donorPhone) {
        this.donorPhone = donorPhone;
    }

    public String getDonorEmail() {
        return donorEmail;
    }

    public void setDonorEmail(String donorEmail) {
        this.donorEmail = donorEmail;
    }

    public String getDonorAddress() {
        return donorAddress;
    }

    public void setDonorAddress(String donorAddress) {
        this.donorAddress = donorAddress;
    }

    public LocalDate getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(LocalDate donationDate) {
        this.donationDate = donationDate;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDonationCategory() {
        return donationCategory;
    }

    public void setDonationCategory(String donationCategory) {
        this.donationCategory = donationCategory;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getReferenceType() {
        return referenceType;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return referenceNo;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public DonationReceiptStatus getStatus() {
        return status;
    }

    public void setStatus(DonationReceiptStatus status) {
        this.status = status;
    }

    public String getReceiptText() {
        return receiptText;
    }

    public void setReceiptText(String receiptText) {
        this.receiptText = receiptText;
    }

    public Instant getEmailedAt() {
        return emailedAt;
    }

    public void setEmailedAt(Instant emailedAt) {
        this.emailedAt = emailedAt;
    }

    public String getIssuedBy() {
        return issuedBy;
    }

    public void setIssuedBy(String issuedBy) {
        this.issuedBy = issuedBy;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DonationReceiptDTO)) {
            return false;
        }

        DonationReceiptDTO donationReceiptDTO = (DonationReceiptDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, donationReceiptDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "DonationReceiptDTO{" +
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
