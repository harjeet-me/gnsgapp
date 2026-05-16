package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.NotificationTemplate} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.NotificationTemplateResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /notification-templates?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class NotificationTemplateCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter templateCode;

    private StringFilter templateName;

    private StringFilter channel;

    private StringFilter subjectTemplate;

    private StringFilter language;

    private BooleanFilter active;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public NotificationTemplateCriteria() {}

    public NotificationTemplateCriteria(NotificationTemplateCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.templateCode = other.optionalTemplateCode().map(StringFilter::copy).orElse(null);
        this.templateName = other.optionalTemplateName().map(StringFilter::copy).orElse(null);
        this.channel = other.optionalChannel().map(StringFilter::copy).orElse(null);
        this.subjectTemplate = other.optionalSubjectTemplate().map(StringFilter::copy).orElse(null);
        this.language = other.optionalLanguage().map(StringFilter::copy).orElse(null);
        this.active = other.optionalActive().map(BooleanFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public NotificationTemplateCriteria copy() {
        return new NotificationTemplateCriteria(this);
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

    public StringFilter getTemplateCode() {
        return templateCode;
    }

    public Optional<StringFilter> optionalTemplateCode() {
        return Optional.ofNullable(templateCode);
    }

    public StringFilter templateCode() {
        if (templateCode == null) {
            setTemplateCode(new StringFilter());
        }
        return templateCode;
    }

    public void setTemplateCode(StringFilter templateCode) {
        this.templateCode = templateCode;
    }

    public StringFilter getTemplateName() {
        return templateName;
    }

    public Optional<StringFilter> optionalTemplateName() {
        return Optional.ofNullable(templateName);
    }

    public StringFilter templateName() {
        if (templateName == null) {
            setTemplateName(new StringFilter());
        }
        return templateName;
    }

    public void setTemplateName(StringFilter templateName) {
        this.templateName = templateName;
    }

    public StringFilter getChannel() {
        return channel;
    }

    public Optional<StringFilter> optionalChannel() {
        return Optional.ofNullable(channel);
    }

    public StringFilter channel() {
        if (channel == null) {
            setChannel(new StringFilter());
        }
        return channel;
    }

    public void setChannel(StringFilter channel) {
        this.channel = channel;
    }

    public StringFilter getSubjectTemplate() {
        return subjectTemplate;
    }

    public Optional<StringFilter> optionalSubjectTemplate() {
        return Optional.ofNullable(subjectTemplate);
    }

    public StringFilter subjectTemplate() {
        if (subjectTemplate == null) {
            setSubjectTemplate(new StringFilter());
        }
        return subjectTemplate;
    }

    public void setSubjectTemplate(StringFilter subjectTemplate) {
        this.subjectTemplate = subjectTemplate;
    }

    public StringFilter getLanguage() {
        return language;
    }

    public Optional<StringFilter> optionalLanguage() {
        return Optional.ofNullable(language);
    }

    public StringFilter language() {
        if (language == null) {
            setLanguage(new StringFilter());
        }
        return language;
    }

    public void setLanguage(StringFilter language) {
        this.language = language;
    }

    public BooleanFilter getActive() {
        return active;
    }

    public Optional<BooleanFilter> optionalActive() {
        return Optional.ofNullable(active);
    }

    public BooleanFilter active() {
        if (active == null) {
            setActive(new BooleanFilter());
        }
        return active;
    }

    public void setActive(BooleanFilter active) {
        this.active = active;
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
        final NotificationTemplateCriteria that = (NotificationTemplateCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(templateCode, that.templateCode) &&
            Objects.equals(templateName, that.templateName) &&
            Objects.equals(channel, that.channel) &&
            Objects.equals(subjectTemplate, that.subjectTemplate) &&
            Objects.equals(language, that.language) &&
            Objects.equals(active, that.active) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, templateCode, templateName, channel, subjectTemplate, language, active, createdDate, createdBy, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "NotificationTemplateCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTemplateCode().map(f -> "templateCode=" + f + ", ").orElse("") +
            optionalTemplateName().map(f -> "templateName=" + f + ", ").orElse("") +
            optionalChannel().map(f -> "channel=" + f + ", ").orElse("") +
            optionalSubjectTemplate().map(f -> "subjectTemplate=" + f + ", ").orElse("") +
            optionalLanguage().map(f -> "language=" + f + ", ").orElse("") +
            optionalActive().map(f -> "active=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
