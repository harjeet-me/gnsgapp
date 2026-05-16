package org.gnsg.v1.service.dto;

import jakarta.persistence.Lob;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;
import org.gnsg.v1.domain.enumeration.UploadableMediaType;

/**
 * A DTO for the {@link org.gnsg.v1.domain.MediaArchive} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MediaArchiveDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 180)
    private String title;

    @NotNull
    private UploadableMediaType uploadableMediaType;

    private LocalDate mediaDate;

    @Size(max = 80)
    private String referenceType;

    @Size(max = 80)
    private String referenceNo;

    @Size(max = 500)
    private String fileUrl;

    @Size(max = 500)
    private String thumbnailUrl;

    @Size(max = 150)
    private String speakerOrJathaName;

    @Lob
    private String description;

    @Size(max = 500)
    private String tags;

    private Boolean published;

    private Instant createdDate;

    @Size(max = 100)
    private String createdBy;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public UploadableMediaType getUploadableMediaType() {
        return uploadableMediaType;
    }

    public void setUploadableMediaType(UploadableMediaType uploadableMediaType) {
        this.uploadableMediaType = uploadableMediaType;
    }

    public LocalDate getMediaDate() {
        return mediaDate;
    }

    public void setMediaDate(LocalDate mediaDate) {
        this.mediaDate = mediaDate;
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

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getThumbnailUrl() {
        return thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getSpeakerOrJathaName() {
        return speakerOrJathaName;
    }

    public void setSpeakerOrJathaName(String speakerOrJathaName) {
        this.speakerOrJathaName = speakerOrJathaName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public Boolean getPublished() {
        return published;
    }

    public void setPublished(Boolean published) {
        this.published = published;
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
        if (!(o instanceof MediaArchiveDTO)) {
            return false;
        }

        MediaArchiveDTO mediaArchiveDTO = (MediaArchiveDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mediaArchiveDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MediaArchiveDTO{" +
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
