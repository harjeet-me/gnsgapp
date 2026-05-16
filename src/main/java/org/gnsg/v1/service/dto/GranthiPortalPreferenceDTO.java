package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link org.gnsg.v1.domain.GranthiPortalPreference} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GranthiPortalPreferenceDTO implements Serializable {

    private Long id;

    @Size(max = 120)
    private String loginEmail;

    private Boolean allowEmailNotification;

    private Boolean allowSmsNotification;

    private Boolean allowWhatsappNotification;

    private Boolean showUpcomingPayments;

    @Lob
    private String notes;

    @NotNull
    private GranthiSinghDTO granthi;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLoginEmail() {
        return loginEmail;
    }

    public void setLoginEmail(String loginEmail) {
        this.loginEmail = loginEmail;
    }

    public Boolean getAllowEmailNotification() {
        return allowEmailNotification;
    }

    public void setAllowEmailNotification(Boolean allowEmailNotification) {
        this.allowEmailNotification = allowEmailNotification;
    }

    public Boolean getAllowSmsNotification() {
        return allowSmsNotification;
    }

    public void setAllowSmsNotification(Boolean allowSmsNotification) {
        this.allowSmsNotification = allowSmsNotification;
    }

    public Boolean getAllowWhatsappNotification() {
        return allowWhatsappNotification;
    }

    public void setAllowWhatsappNotification(Boolean allowWhatsappNotification) {
        this.allowWhatsappNotification = allowWhatsappNotification;
    }

    public Boolean getShowUpcomingPayments() {
        return showUpcomingPayments;
    }

    public void setShowUpcomingPayments(Boolean showUpcomingPayments) {
        this.showUpcomingPayments = showUpcomingPayments;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public GranthiSinghDTO getGranthi() {
        return granthi;
    }

    public void setGranthi(GranthiSinghDTO granthi) {
        this.granthi = granthi;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GranthiPortalPreferenceDTO)) {
            return false;
        }

        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = (GranthiPortalPreferenceDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, granthiPortalPreferenceDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GranthiPortalPreferenceDTO{" +
            "id=" + getId() +
            ", loginEmail='" + getLoginEmail() + "'" +
            ", allowEmailNotification='" + getAllowEmailNotification() + "'" +
            ", allowSmsNotification='" + getAllowSmsNotification() + "'" +
            ", allowWhatsappNotification='" + getAllowWhatsappNotification() + "'" +
            ", showUpcomingPayments='" + getShowUpcomingPayments() + "'" +
            ", notes='" + getNotes() + "'" +
            ", granthi=" + getGranthi() +
            "}";
    }
}
