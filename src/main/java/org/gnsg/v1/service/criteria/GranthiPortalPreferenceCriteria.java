package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.GranthiPortalPreference} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.GranthiPortalPreferenceResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /granthi-portal-preferences?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class GranthiPortalPreferenceCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter loginEmail;

    private BooleanFilter allowEmailNotification;

    private BooleanFilter allowSmsNotification;

    private BooleanFilter allowWhatsappNotification;

    private BooleanFilter showUpcomingPayments;

    private LongFilter granthiId;

    private Boolean distinct;

    public GranthiPortalPreferenceCriteria() {}

    public GranthiPortalPreferenceCriteria(GranthiPortalPreferenceCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.loginEmail = other.optionalLoginEmail().map(StringFilter::copy).orElse(null);
        this.allowEmailNotification = other.optionalAllowEmailNotification().map(BooleanFilter::copy).orElse(null);
        this.allowSmsNotification = other.optionalAllowSmsNotification().map(BooleanFilter::copy).orElse(null);
        this.allowWhatsappNotification = other.optionalAllowWhatsappNotification().map(BooleanFilter::copy).orElse(null);
        this.showUpcomingPayments = other.optionalShowUpcomingPayments().map(BooleanFilter::copy).orElse(null);
        this.granthiId = other.optionalGranthiId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public GranthiPortalPreferenceCriteria copy() {
        return new GranthiPortalPreferenceCriteria(this);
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

    public StringFilter getLoginEmail() {
        return loginEmail;
    }

    public Optional<StringFilter> optionalLoginEmail() {
        return Optional.ofNullable(loginEmail);
    }

    public StringFilter loginEmail() {
        if (loginEmail == null) {
            setLoginEmail(new StringFilter());
        }
        return loginEmail;
    }

    public void setLoginEmail(StringFilter loginEmail) {
        this.loginEmail = loginEmail;
    }

    public BooleanFilter getAllowEmailNotification() {
        return allowEmailNotification;
    }

    public Optional<BooleanFilter> optionalAllowEmailNotification() {
        return Optional.ofNullable(allowEmailNotification);
    }

    public BooleanFilter allowEmailNotification() {
        if (allowEmailNotification == null) {
            setAllowEmailNotification(new BooleanFilter());
        }
        return allowEmailNotification;
    }

    public void setAllowEmailNotification(BooleanFilter allowEmailNotification) {
        this.allowEmailNotification = allowEmailNotification;
    }

    public BooleanFilter getAllowSmsNotification() {
        return allowSmsNotification;
    }

    public Optional<BooleanFilter> optionalAllowSmsNotification() {
        return Optional.ofNullable(allowSmsNotification);
    }

    public BooleanFilter allowSmsNotification() {
        if (allowSmsNotification == null) {
            setAllowSmsNotification(new BooleanFilter());
        }
        return allowSmsNotification;
    }

    public void setAllowSmsNotification(BooleanFilter allowSmsNotification) {
        this.allowSmsNotification = allowSmsNotification;
    }

    public BooleanFilter getAllowWhatsappNotification() {
        return allowWhatsappNotification;
    }

    public Optional<BooleanFilter> optionalAllowWhatsappNotification() {
        return Optional.ofNullable(allowWhatsappNotification);
    }

    public BooleanFilter allowWhatsappNotification() {
        if (allowWhatsappNotification == null) {
            setAllowWhatsappNotification(new BooleanFilter());
        }
        return allowWhatsappNotification;
    }

    public void setAllowWhatsappNotification(BooleanFilter allowWhatsappNotification) {
        this.allowWhatsappNotification = allowWhatsappNotification;
    }

    public BooleanFilter getShowUpcomingPayments() {
        return showUpcomingPayments;
    }

    public Optional<BooleanFilter> optionalShowUpcomingPayments() {
        return Optional.ofNullable(showUpcomingPayments);
    }

    public BooleanFilter showUpcomingPayments() {
        if (showUpcomingPayments == null) {
            setShowUpcomingPayments(new BooleanFilter());
        }
        return showUpcomingPayments;
    }

    public void setShowUpcomingPayments(BooleanFilter showUpcomingPayments) {
        this.showUpcomingPayments = showUpcomingPayments;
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
        final GranthiPortalPreferenceCriteria that = (GranthiPortalPreferenceCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(loginEmail, that.loginEmail) &&
            Objects.equals(allowEmailNotification, that.allowEmailNotification) &&
            Objects.equals(allowSmsNotification, that.allowSmsNotification) &&
            Objects.equals(allowWhatsappNotification, that.allowWhatsappNotification) &&
            Objects.equals(showUpcomingPayments, that.showUpcomingPayments) &&
            Objects.equals(granthiId, that.granthiId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            loginEmail,
            allowEmailNotification,
            allowSmsNotification,
            allowWhatsappNotification,
            showUpcomingPayments,
            granthiId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "GranthiPortalPreferenceCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalLoginEmail().map(f -> "loginEmail=" + f + ", ").orElse("") +
            optionalAllowEmailNotification().map(f -> "allowEmailNotification=" + f + ", ").orElse("") +
            optionalAllowSmsNotification().map(f -> "allowSmsNotification=" + f + ", ").orElse("") +
            optionalAllowWhatsappNotification().map(f -> "allowWhatsappNotification=" + f + ", ").orElse("") +
            optionalShowUpcomingPayments().map(f -> "showUpcomingPayments=" + f + ", ").orElse("") +
            optionalGranthiId().map(f -> "granthiId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
