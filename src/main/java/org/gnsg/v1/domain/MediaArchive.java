package org.gnsg.v1.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import org.gnsg.v1.domain.enumeration.UploadableMediaType;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A MediaArchive.
 */
@Entity
@Table(name = "media_archive")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MediaArchive implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 180)
    @Column(name = "title", length = 180, nullable = false)
    private String title;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "uploadable_media_type", nullable = false)
    private UploadableMediaType uploadableMediaType;

    @Column(name = "media_date")
    private LocalDate mediaDate;

    @Size(max = 80)
    @Column(name = "reference_type", length = 80)
    private String referenceType;

    @Size(max = 80)
    @Column(name = "reference_no", length = 80)
    private String referenceNo;

    @Size(max = 500)
    @Column(name = "file_url", length = 500)
    private String fileUrl;

    @Size(max = 500)
    @Column(name = "thumbnail_url", length = 500)
    private String thumbnailUrl;

    @Size(max = 150)
    @Column(name = "speaker_or_jatha_name", length = 150)
    private String speakerOrJathaName;

    @Lob
    @Column(name = "description")
    private String description;

    @Size(max = 500)
    @Column(name = "tags", length = 500)
    private String tags;

    @Column(name = "published")
    private Boolean published;

    @Column(name = "created_date")
    private Instant createdDate;

    @Size(max = 100)
    @Column(name = "created_by", length = 100)
    private String createdBy;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MediaArchive id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public MediaArchive title(String title) {
        this.setTitle(title);
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public UploadableMediaType getUploadableMediaType() {
        return this.uploadableMediaType;
    }

    public MediaArchive uploadableMediaType(UploadableMediaType uploadableMediaType) {
        this.setUploadableMediaType(uploadableMediaType);
        return this;
    }

    public void setUploadableMediaType(UploadableMediaType uploadableMediaType) {
        this.uploadableMediaType = uploadableMediaType;
    }

    public LocalDate getMediaDate() {
        return this.mediaDate;
    }

    public MediaArchive mediaDate(LocalDate mediaDate) {
        this.setMediaDate(mediaDate);
        return this;
    }

    public void setMediaDate(LocalDate mediaDate) {
        this.mediaDate = mediaDate;
    }

    public String getReferenceType() {
        return this.referenceType;
    }

    public MediaArchive referenceType(String referenceType) {
        this.setReferenceType(referenceType);
        return this;
    }

    public void setReferenceType(String referenceType) {
        this.referenceType = referenceType;
    }

    public String getReferenceNo() {
        return this.referenceNo;
    }

    public MediaArchive referenceNo(String referenceNo) {
        this.setReferenceNo(referenceNo);
        return this;
    }

    public void setReferenceNo(String referenceNo) {
        this.referenceNo = referenceNo;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public MediaArchive fileUrl(String fileUrl) {
        this.setFileUrl(fileUrl);
        return this;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public MediaArchive thumbnailUrl(String thumbnailUrl) {
        this.setThumbnailUrl(thumbnailUrl);
        return this;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getSpeakerOrJathaName() {
        return this.speakerOrJathaName;
    }

    public MediaArchive speakerOrJathaName(String speakerOrJathaName) {
        this.setSpeakerOrJathaName(speakerOrJathaName);
        return this;
    }

    public void setSpeakerOrJathaName(String speakerOrJathaName) {
        this.speakerOrJathaName = speakerOrJathaName;
    }

    public String getDescription() {
        return this.description;
    }

    public MediaArchive description(String description) {
        this.setDescription(description);
        return this;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTags() {
        return this.tags;
    }

    public MediaArchive tags(String tags) {
        this.setTags(tags);
        return this;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public Boolean getPublished() {
        return this.published;
    }

    public MediaArchive published(Boolean published) {
        this.setPublished(published);
        return this;
    }

    public void setPublished(Boolean published) {
        this.published = published;
    }

    public Instant getCreatedDate() {
        return this.createdDate;
    }

    public MediaArchive createdDate(Instant createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    public void setCreatedDate(Instant createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return this.createdBy;
    }

    public MediaArchive createdBy(String createdBy) {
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
        if (!(o instanceof MediaArchive)) {
            return false;
        }
        return getId() != null && getId().equals(((MediaArchive) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaArchive{" +
            "id=" + getId() +
            ", title='" + getTitle() + "'" +
            ", uploadableMediaType='" + getUploadableMediaType() + "'" +
            ", mediaDate='" + getMediaDate() + "'" +
            ", referenceType='" + getReferenceType() + "'" +
            ", referenceNo='" + getReferenceNo() + "'" +
            ", fileUrl='" + getFileUrl() + "'" +
            ", thumbnailUrl='" + getThumbnailUrl() + "'" +
            ", speakerOrJathaName='" + getSpeakerOrJathaName() + "'" +
            ", description='" + getDescription() + "'" +
            ", tags='" + getTags() + "'" +
            ", published='" + getPublished() + "'" +
            ", createdDate='" + getCreatedDate() + "'" +
            ", createdBy='" + getCreatedBy() + "'" +
            "}";
    }
}
