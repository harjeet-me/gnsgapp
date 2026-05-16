package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.gnsg.v1.domain.enumeration.UploadableMediaType;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.MediaArchive} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.MediaArchiveResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /media-archives?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MediaArchiveCriteria implements Serializable, Criteria {

    /**
     * Class for filtering UploadableMediaType
     */
    public static class UploadableMediaTypeFilter extends Filter<UploadableMediaType> {

        public UploadableMediaTypeFilter() {}

        public UploadableMediaTypeFilter(UploadableMediaTypeFilter filter) {
            super(filter);
        }

        @Override
        public UploadableMediaTypeFilter copy() {
            return new UploadableMediaTypeFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter title;

    private UploadableMediaTypeFilter uploadableMediaType;

    private LocalDateFilter mediaDate;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private StringFilter fileUrl;

    private StringFilter thumbnailUrl;

    private StringFilter speakerOrJathaName;

    private StringFilter tags;

    private BooleanFilter published;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public MediaArchiveCriteria() {}

    public MediaArchiveCriteria(MediaArchiveCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.title = other.optionalTitle().map(StringFilter::copy).orElse(null);
        this.uploadableMediaType = other.optionalUploadableMediaType().map(UploadableMediaTypeFilter::copy).orElse(null);
        this.mediaDate = other.optionalMediaDate().map(LocalDateFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.fileUrl = other.optionalFileUrl().map(StringFilter::copy).orElse(null);
        this.thumbnailUrl = other.optionalThumbnailUrl().map(StringFilter::copy).orElse(null);
        this.speakerOrJathaName = other.optionalSpeakerOrJathaName().map(StringFilter::copy).orElse(null);
        this.tags = other.optionalTags().map(StringFilter::copy).orElse(null);
        this.published = other.optionalPublished().map(BooleanFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MediaArchiveCriteria copy() {
        return new MediaArchiveCriteria(this);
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

    public UploadableMediaTypeFilter getUploadableMediaType() {
        return uploadableMediaType;
    }

    public Optional<UploadableMediaTypeFilter> optionalUploadableMediaType() {
        return Optional.ofNullable(uploadableMediaType);
    }

    public UploadableMediaTypeFilter uploadableMediaType() {
        if (uploadableMediaType == null) {
            setUploadableMediaType(new UploadableMediaTypeFilter());
        }
        return uploadableMediaType;
    }

    public void setUploadableMediaType(UploadableMediaTypeFilter uploadableMediaType) {
        this.uploadableMediaType = uploadableMediaType;
    }

    public LocalDateFilter getMediaDate() {
        return mediaDate;
    }

    public Optional<LocalDateFilter> optionalMediaDate() {
        return Optional.ofNullable(mediaDate);
    }

    public LocalDateFilter mediaDate() {
        if (mediaDate == null) {
            setMediaDate(new LocalDateFilter());
        }
        return mediaDate;
    }

    public void setMediaDate(LocalDateFilter mediaDate) {
        this.mediaDate = mediaDate;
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

    public StringFilter getFileUrl() {
        return fileUrl;
    }

    public Optional<StringFilter> optionalFileUrl() {
        return Optional.ofNullable(fileUrl);
    }

    public StringFilter fileUrl() {
        if (fileUrl == null) {
            setFileUrl(new StringFilter());
        }
        return fileUrl;
    }

    public void setFileUrl(StringFilter fileUrl) {
        this.fileUrl = fileUrl;
    }

    public StringFilter getThumbnailUrl() {
        return thumbnailUrl;
    }

    public Optional<StringFilter> optionalThumbnailUrl() {
        return Optional.ofNullable(thumbnailUrl);
    }

    public StringFilter thumbnailUrl() {
        if (thumbnailUrl == null) {
            setThumbnailUrl(new StringFilter());
        }
        return thumbnailUrl;
    }

    public void setThumbnailUrl(StringFilter thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public StringFilter getSpeakerOrJathaName() {
        return speakerOrJathaName;
    }

    public Optional<StringFilter> optionalSpeakerOrJathaName() {
        return Optional.ofNullable(speakerOrJathaName);
    }

    public StringFilter speakerOrJathaName() {
        if (speakerOrJathaName == null) {
            setSpeakerOrJathaName(new StringFilter());
        }
        return speakerOrJathaName;
    }

    public void setSpeakerOrJathaName(StringFilter speakerOrJathaName) {
        this.speakerOrJathaName = speakerOrJathaName;
    }

    public StringFilter getTags() {
        return tags;
    }

    public Optional<StringFilter> optionalTags() {
        return Optional.ofNullable(tags);
    }

    public StringFilter tags() {
        if (tags == null) {
            setTags(new StringFilter());
        }
        return tags;
    }

    public void setTags(StringFilter tags) {
        this.tags = tags;
    }

    public BooleanFilter getPublished() {
        return published;
    }

    public Optional<BooleanFilter> optionalPublished() {
        return Optional.ofNullable(published);
    }

    public BooleanFilter published() {
        if (published == null) {
            setPublished(new BooleanFilter());
        }
        return published;
    }

    public void setPublished(BooleanFilter published) {
        this.published = published;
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
        final MediaArchiveCriteria that = (MediaArchiveCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(title, that.title) &&
            Objects.equals(uploadableMediaType, that.uploadableMediaType) &&
            Objects.equals(mediaDate, that.mediaDate) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(fileUrl, that.fileUrl) &&
            Objects.equals(thumbnailUrl, that.thumbnailUrl) &&
            Objects.equals(speakerOrJathaName, that.speakerOrJathaName) &&
            Objects.equals(tags, that.tags) &&
            Objects.equals(published, that.published) &&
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
            uploadableMediaType,
            mediaDate,
            referenceType,
            referenceNo,
            fileUrl,
            thumbnailUrl,
            speakerOrJathaName,
            tags,
            published,
            createdDate,
            createdBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaArchiveCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalTitle().map(f -> "title=" + f + ", ").orElse("") +
            optionalUploadableMediaType().map(f -> "uploadableMediaType=" + f + ", ").orElse("") +
            optionalMediaDate().map(f -> "mediaDate=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalFileUrl().map(f -> "fileUrl=" + f + ", ").orElse("") +
            optionalThumbnailUrl().map(f -> "thumbnailUrl=" + f + ", ").orElse("") +
            optionalSpeakerOrJathaName().map(f -> "speakerOrJathaName=" + f + ", ").orElse("") +
            optionalTags().map(f -> "tags=" + f + ", ").orElse("") +
            optionalPublished().map(f -> "published=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
