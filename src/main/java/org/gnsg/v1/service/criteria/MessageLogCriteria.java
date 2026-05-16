package org.gnsg.v1.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link org.gnsg.v1.domain.MessageLog} entity. This class is used
 * in {@link org.gnsg.v1.web.rest.MessageLogResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /message-logs?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MessageLogCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter referenceType;

    private StringFilter referenceNo;

    private StringFilter channel;

    private StringFilter recipientName;

    private StringFilter recipientAddress;

    private StringFilter subject;

    private StringFilter status;

    private InstantFilter sentAt;

    private InstantFilter createdDate;

    private StringFilter createdBy;

    private Boolean distinct;

    public MessageLogCriteria() {}

    public MessageLogCriteria(MessageLogCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.referenceType = other.optionalReferenceType().map(StringFilter::copy).orElse(null);
        this.referenceNo = other.optionalReferenceNo().map(StringFilter::copy).orElse(null);
        this.channel = other.optionalChannel().map(StringFilter::copy).orElse(null);
        this.recipientName = other.optionalRecipientName().map(StringFilter::copy).orElse(null);
        this.recipientAddress = other.optionalRecipientAddress().map(StringFilter::copy).orElse(null);
        this.subject = other.optionalSubject().map(StringFilter::copy).orElse(null);
        this.status = other.optionalStatus().map(StringFilter::copy).orElse(null);
        this.sentAt = other.optionalSentAt().map(InstantFilter::copy).orElse(null);
        this.createdDate = other.optionalCreatedDate().map(InstantFilter::copy).orElse(null);
        this.createdBy = other.optionalCreatedBy().map(StringFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MessageLogCriteria copy() {
        return new MessageLogCriteria(this);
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

    public StringFilter getRecipientName() {
        return recipientName;
    }

    public Optional<StringFilter> optionalRecipientName() {
        return Optional.ofNullable(recipientName);
    }

    public StringFilter recipientName() {
        if (recipientName == null) {
            setRecipientName(new StringFilter());
        }
        return recipientName;
    }

    public void setRecipientName(StringFilter recipientName) {
        this.recipientName = recipientName;
    }

    public StringFilter getRecipientAddress() {
        return recipientAddress;
    }

    public Optional<StringFilter> optionalRecipientAddress() {
        return Optional.ofNullable(recipientAddress);
    }

    public StringFilter recipientAddress() {
        if (recipientAddress == null) {
            setRecipientAddress(new StringFilter());
        }
        return recipientAddress;
    }

    public void setRecipientAddress(StringFilter recipientAddress) {
        this.recipientAddress = recipientAddress;
    }

    public StringFilter getSubject() {
        return subject;
    }

    public Optional<StringFilter> optionalSubject() {
        return Optional.ofNullable(subject);
    }

    public StringFilter subject() {
        if (subject == null) {
            setSubject(new StringFilter());
        }
        return subject;
    }

    public void setSubject(StringFilter subject) {
        this.subject = subject;
    }

    public StringFilter getStatus() {
        return status;
    }

    public Optional<StringFilter> optionalStatus() {
        return Optional.ofNullable(status);
    }

    public StringFilter status() {
        if (status == null) {
            setStatus(new StringFilter());
        }
        return status;
    }

    public void setStatus(StringFilter status) {
        this.status = status;
    }

    public InstantFilter getSentAt() {
        return sentAt;
    }

    public Optional<InstantFilter> optionalSentAt() {
        return Optional.ofNullable(sentAt);
    }

    public InstantFilter sentAt() {
        if (sentAt == null) {
            setSentAt(new InstantFilter());
        }
        return sentAt;
    }

    public void setSentAt(InstantFilter sentAt) {
        this.sentAt = sentAt;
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
        final MessageLogCriteria that = (MessageLogCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(referenceType, that.referenceType) &&
            Objects.equals(referenceNo, that.referenceNo) &&
            Objects.equals(channel, that.channel) &&
            Objects.equals(recipientName, that.recipientName) &&
            Objects.equals(recipientAddress, that.recipientAddress) &&
            Objects.equals(subject, that.subject) &&
            Objects.equals(status, that.status) &&
            Objects.equals(sentAt, that.sentAt) &&
            Objects.equals(createdDate, that.createdDate) &&
            Objects.equals(createdBy, that.createdBy) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            referenceType,
            referenceNo,
            channel,
            recipientName,
            recipientAddress,
            subject,
            status,
            sentAt,
            createdDate,
            createdBy,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MessageLogCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalReferenceType().map(f -> "referenceType=" + f + ", ").orElse("") +
            optionalReferenceNo().map(f -> "referenceNo=" + f + ", ").orElse("") +
            optionalChannel().map(f -> "channel=" + f + ", ").orElse("") +
            optionalRecipientName().map(f -> "recipientName=" + f + ", ").orElse("") +
            optionalRecipientAddress().map(f -> "recipientAddress=" + f + ", ").orElse("") +
            optionalSubject().map(f -> "subject=" + f + ", ").orElse("") +
            optionalStatus().map(f -> "status=" + f + ", ").orElse("") +
            optionalSentAt().map(f -> "sentAt=" + f + ", ").orElse("") +
            optionalCreatedDate().map(f -> "createdDate=" + f + ", ").orElse("") +
            optionalCreatedBy().map(f -> "createdBy=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
