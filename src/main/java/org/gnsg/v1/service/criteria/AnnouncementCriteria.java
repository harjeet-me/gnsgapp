package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.AnnouncementStatus;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.Announcement} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.AnnouncementResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /announcements?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AnnouncementCriteria implements Serializable, Criteria {

    /**
     * Class for filtering AnnouncementStatus
     */
    public static class AnnouncementStatusFilter extends Filter<AnnouncementStatus> {

        public AnnouncementStatusFilter() {}

        public AnnouncementStatusFilter(AnnouncementStatusFilter filter) {
            super(filter);
        }

        @Override
        public AnnouncementStatusFilter copy() {
            return new AnnouncementStatusFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter title;

    private StringFilter language;

    private LocalDateFilter announcementDate;

    private InstantFilter publishAt;

    private InstantFilter expireAt;

    private StringFilter channel;

    private AnnouncementStatusFilter status;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public AnnouncementCriteria() {}

    public AnnouncementCriteria(AnnouncementCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.language = other.optionalLanguage().map(StringFilter::copy).orElse(null);
        this.announcementDate = other.optionalAnnouncementDate().map(LocalDateFilter::copy).orElse(null);
        this.publishAt = other.optionalPublishAt().map(InstantFilter::copy).orElse(null);
        this.expireAt = other.optionalExpireAt().map(InstantFilter::copy).orElse(null);
        this.channel = other.optionalChannel().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(AnnouncementStatusFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public AnnouncementCriteria copy() {
        return new AnnouncementCriteria(this);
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

    public StringFilter getTitle() {
        return title;
    }

    public Optional<StringFilter> optionalTitle() {
        return Optional.ofNullable(title);
    }

    public StringFilter title() {
        if (title == null) {
            setTitle(new StringFilter());
        }
        return title;
    }

    public void setTitle(StringFilter title) {
        this.title = title;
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

    public LocalDateFilter getAnnouncementDate() {
        return announcementDate;
    }

    public Optional<LocalDateFilter> optionalAnnouncementDate() {
        return Optional.ofNullable(announcementDate);
    }

    public LocalDateFilter announcementDate() {
        if (announcementDate == null) {
            setAnnouncementDate(new LocalDateFilter());
        }
        return announcementDate;
    }

    public void setAnnouncementDate(LocalDateFilter announcementDate) {
        this.announcementDate = announcementDate;
    }

    public InstantFilter getPublishAt() {
        return publishAt;
    }

    public Optional<InstantFilter> optionalPublishAt() {
        return Optional.ofNullable(publishAt);
    }

    public InstantFilter publishAt() {
        if (publishAt == null) {
            setPublishAt(new InstantFilter());
        }
        return publishAt;
    }

    public void setPublishAt(InstantFilter publishAt) {
        this.publishAt = publishAt;
    }

    public InstantFilter getExpireAt() {
        return expireAt;
    }

    public Optional<InstantFilter> optionalExpireAt() {
        return Optional.ofNullable(expireAt);
    }

    public InstantFilter expireAt() {
        if (expireAt == null) {
            setExpireAt(new InstantFilter());
        }
        return expireAt;
    }

    public void setExpireAt(InstantFilter expireAt) {
        this.expireAt = expireAt;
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

    public AnnouncementStatusFilter getStatus() {
        return status;
    }

    public Optional<AnnouncementStatusFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public AnnouncementStatusFilter status() {
        if (status == null) {
            setStatus(new AnnouncementStatusFilter());
        }
        return status;
    }

    public void setStatus(AnnouncementStatusFilter status) {
        this.status = status;
    }

    public StringFilter getReferenceType() {
        return referenceType;
    }

    public Optional<StringFilter> optionalReferenceType() {
        return Optional.ofNullable(referenceType);
    }

    public StringFilter referenceType() {
        if (referenceType == null) {
            setReferenceType(new StringFilter());
        }
        return referenceType;
    }

    public void setReferenceType(StringFilter referenceType) {
        this.referenceType = referenceType;
    }

    public StringFilter getReferenceNo() {
        return referenceNo;
    }

    public Optional<StringFilter> optionalReferenceNo() {
        return Optional.ofNullable(referenceNo);
    }

    public StringFilter referenceNo() {
        if (referenceNo == null) {
            setReferenceNo(new StringFilter());
        }
        return referenceNo;
    }

    public void setReferenceNo(StringFilter referenceNo) {
        this.referenceNo = referenceNo;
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
        final AnnouncementCriteria that = (AnnouncementCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(title, that.title) &&
            Objects.equals(language, that.language) &&
            Objects.equals(announcementDate, that.announcementDate) &&
            Objects.equals(publishAt, that.publishAt) &&
            Objects.equals(expireAt, that.expireAt) &&
            Objects.equals(channel, that.channel) &&
            Objects.equals(status, that.status) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            title,
            language,
            announcementDate,
            publishAt,
            expireAt,
            channel,
            status,
            referenceType,
            referenceNo,
            createdDate,
            createdBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AnnouncementCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalLanguage().map(f -> "language=" + f + ", ").orElse("") +
            optionalAnnouncementDate().map(f -> "announcementDate=" + f + ", ").orElse("") +
            optionalPublishAt().map(f -> "publishAt=" + f + ", ").orElse("") +
            optionalExpireAt().map(f -> "expireAt=" + f + ", ").orElse("") +
            optionalChannel().map(f -> "channel=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
