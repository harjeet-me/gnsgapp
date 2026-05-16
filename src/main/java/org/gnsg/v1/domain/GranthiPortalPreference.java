package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A GranthiPortalPreference.
 */
@Entity
@Table(name = "granthi_portal_preference")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GranthiPortalPreference implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @Size(max = 120)
    @Column(name = "login_email", length = 120)
    private String loginEmail;

    @Column(name = "allow_email_notification")
    private Boolean allowEmailNotification;

    @Column(name = "allow_sms_notification")
    private Boolean allowSmsNotification;

    @Column(name = "allow_whatsapp_notification")
    private Boolean allowWhatsappNotification;

    @Column(name = "show_upcoming_payments")
    private Boolean showUpcomingPayments;

    @Lob
    @Column(name = "notes")
    private String notes;

    @ManyToOne(optional = false)
    @NotNull
    private GranthiSingh granthi;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public GranthiPortalPreference id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLoginEmail() {
        return this.loginEmail;
    }

    public GranthiPortalPreference loginEmail(String loginEmail) {
        this.setLoginEmail(loginEmail);
        return this;
    }

    public void setLoginEmail(String loginEmail) {
        this.loginEmail = loginEmail;
    }

    public Boolean getAllowEmailNotification() {
        return this.allowEmailNotification;
    }

    public GranthiPortalPreference allowEmailNotification(Boolean allowEmailNotification) {
        this.setAllowEmailNotification(allowEmailNotification);
        return this;
    }

    public void setAllowEmailNotification(Boolean allowEmailNotification) {
        this.allowEmailNotification = allowEmailNotification;
    }

    public Boolean getAllowSmsNotification() {
        return this.allowSmsNotification;
    }

    public GranthiPortalPreference allowSmsNotification(Boolean allowSmsNotification) {
        this.setAllowSmsNotification(allowSmsNotification);
        return this;
    }

    public void setAllowSmsNotification(Boolean allowSmsNotification) {
        this.allowSmsNotification = allowSmsNotification;
    }

    public Boolean getAllowWhatsappNotification() {
        return this.allowWhatsappNotification;
    }

    public GranthiPortalPreference allowWhatsappNotification(Boolean allowWhatsappNotification) {
        this.setAllowWhatsappNotification(allowWhatsappNotification);
        return this;
    }

    public void setAllowWhatsappNotification(Boolean allowWhatsappNotification) {
        this.allowWhatsappNotification = allowWhatsappNotification;
    }

    public Boolean getShowUpcomingPayments() {
        return this.showUpcomingPayments;
    }

    public GranthiPortalPreference showUpcomingPayments(Boolean showUpcomingPayments) {
        this.setShowUpcomingPayments(showUpcomingPayments);
        return this;
    }

    public void setShowUpcomingPayments(Boolean showUpcomingPayments) {
        this.showUpcomingPayments = showUpcomingPayments;
    }

    public String getNotes() {
        return this.notes;
    }

    public GranthiPortalPreference notes(String notes) {
        this.setNotes(notes);
        return this;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public GranthiSingh getGranthi() {
        return this.granthi;
    }

    public void setGranthi(GranthiSingh granthiSingh) {
        this.granthi = granthiSingh;
    }

    public GranthiPortalPreference granthi(GranthiSingh granthiSingh) {
        this.setGranthi(granthiSingh);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GranthiPortalPreference)) {
            return false;
        }
        return getId() != null && getId().equals(((GranthiPortalPreference) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GranthiPortalPreference{" +
            "id=" + getId() +
            ", loginEmail='" + getLoginEmail() + "'" +
            ", allowEmailNotification='" + getAllowEmailNotification() + "'" +
            ", allowSmsNotification='" + getAllowSmsNotification() + "'" +
            ", allowWhatsappNotification='" + getAllowWhatsappNotification() + "'" +
            ", showUpcomingPayments='" + getShowUpcomingPayments() + "'" +
            ", notes='" + getNotes() + "'" +
            "}";
    }
}
