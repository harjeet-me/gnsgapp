package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.MessageLogAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.MessageLog;
import org.gnsg.v1.repository.MessageLogRepository;
import org.gnsg.v1.service.dto.MessageLogDTO;
import org.gnsg.v1.service.mapper.MessageLogMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link MessageLogResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MessageLogResourceIT {

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_CHANNEL = "AAAAAAAAAA";
    private static final String UPDATED_CHANNEL = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPIENT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_RECIPIENT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_RECIPIENT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_RECIPIENT_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_SUBJECT = "AAAAAAAAAA";
    private static final String UPDATED_SUBJECT = "BBBBBBBBBB";

    private static final String DEFAULT_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_MESSAGE = "BBBBBBBBBB";

    private static final String DEFAULT_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_STATUS = "BBBBBBBBBB";

    private static final Instant DEFAULT_SENT_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_SENT_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ERROR_MESSAGE = "AAAAAAAAAA";
    private static final String UPDATED_ERROR_MESSAGE = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/message-logs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MessageLogRepository messageLogRepository;

    @Autowired
    private MessageLogMapper messageLogMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMessageLogMockMvc;

    private MessageLog messageLog;

    private MessageLog insertedMessageLog;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MessageLog createEntity() {
        return new MessageLog()
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .channel(DEFAULT_CHANNEL)
            .recipientName(DEFAULT_RECIPIENT_NAME)
            .recipientAddress(DEFAULT_RECIPIENT_ADDRESS)
            .subject(DEFAULT_SUBJECT)
            .message(DEFAULT_MESSAGE)
            .status(DEFAULT_STATUS)
            .sentAt(DEFAULT_SENT_AT)
            .errorMessage(DEFAULT_ERROR_MESSAGE)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static MessageLog createUpdatedEntity() {
        return new MessageLog()
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .channel(UPDATED_CHANNEL)
            .recipientName(UPDATED_RECIPIENT_NAME)
            .recipientAddress(UPDATED_RECIPIENT_ADDRESS)
            .subject(UPDATED_SUBJECT)
            .message(UPDATED_MESSAGE)
            .status(UPDATED_STATUS)
            .sentAt(UPDATED_SENT_AT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        messageLog = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMessageLog != null) {
            messageLogRepository.delete(insertedMessageLog);
            insertedMessageLog = null;
        }
    }

    @Test
    @Transactional
    void createMessageLog() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);
        var returnedMessageLogDTO = om.readValue(
            restMessageLogMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(messageLogDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MessageLogDTO.class
        );

        // Validate the MessageLog in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMessageLog = messageLogMapper.toEntity(returnedMessageLogDTO);
        assertMessageLogUpdatableFieldsEquals(returnedMessageLog, getPersistedMessageLog(returnedMessageLog));

        insertedMessageLog = returnedMessageLog;
    }

    @Test
    @Transactional
    void createMessageLogWithExistingId() throws Exception {
        // Create the MessageLog with an existing ID
        messageLog.setId(1L);
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMessageLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(messageLogDTO)))
            .andExpect(status().isBadRequest());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkChannelIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        messageLog.setChannel(null);

        // Create the MessageLog, which fails.
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        restMessageLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(messageLogDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        messageLog.setStatus(null);

        // Create the MessageLog, which fails.
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        restMessageLogMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(messageLogDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMessageLogs() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList
        restMessageLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(messageLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].channel").value(hasItem(DEFAULT_CHANNEL)))
            .andExpect(jsonPath("$.[*].recipientName").value(hasItem(DEFAULT_RECIPIENT_NAME)))
            .andExpect(jsonPath("$.[*].recipientAddress").value(hasItem(DEFAULT_RECIPIENT_ADDRESS)))
            .andExpect(jsonPath("$.[*].subject").value(hasItem(DEFAULT_SUBJECT)))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)))
            .andExpect(jsonPath("$.[*].sentAt").value(hasItem(DEFAULT_SENT_AT.toString())))
            .andExpect(jsonPath("$.[*].errorMessage").value(hasItem(DEFAULT_ERROR_MESSAGE)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getMessageLog() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get the messageLog
        restMessageLogMockMvc
            .perform(get(ENTITY_API_URL_ID, messageLog.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(messageLog.getId().intValue()))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.channel").value(DEFAULT_CHANNEL))
            .andExpect(jsonPath("$.recipientName").value(DEFAULT_RECIPIENT_NAME))
            .andExpect(jsonPath("$.recipientAddress").value(DEFAULT_RECIPIENT_ADDRESS))
            .andExpect(jsonPath("$.subject").value(DEFAULT_SUBJECT))
            .andExpect(jsonPath("$.message").value(DEFAULT_MESSAGE))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS))
            .andExpect(jsonPath("$.sentAt").value(DEFAULT_SENT_AT.toString()))
            .andExpect(jsonPath("$.errorMessage").value(DEFAULT_ERROR_MESSAGE))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getMessageLogsByIdFiltering() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        Long id = messageLog.getId();

        defaultMessageLogFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultMessageLogFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultMessageLogFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceType equals to
        defaultMessageLogFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceType in
        defaultMessageLogFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceType is not null
        defaultMessageLogFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceType contains
        defaultMessageLogFiltering("referenceType.contains=" + DEFAULT_REFERENCE_TYPE, "referenceType.contains=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceType does not contain
        defaultMessageLogFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceNo equals to
        defaultMessageLogFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceNo in
        defaultMessageLogFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceNo is not null
        defaultMessageLogFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceNo contains
        defaultMessageLogFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllMessageLogsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where referenceNo does not contain
        defaultMessageLogFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByChannelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where channel equals to
        defaultMessageLogFiltering("channel.equals=" + DEFAULT_CHANNEL, "channel.equals=" + UPDATED_CHANNEL);
    }

    @Test
    @Transactional
    void getAllMessageLogsByChannelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where channel in
        defaultMessageLogFiltering("channel.in=" + DEFAULT_CHANNEL + "," + UPDATED_CHANNEL, "channel.in=" + UPDATED_CHANNEL);
    }

    @Test
    @Transactional
    void getAllMessageLogsByChannelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where channel is not null
        defaultMessageLogFiltering("channel.specified=true", "channel.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByChannelContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where channel contains
        defaultMessageLogFiltering("channel.contains=" + DEFAULT_CHANNEL, "channel.contains=" + UPDATED_CHANNEL);
    }

    @Test
    @Transactional
    void getAllMessageLogsByChannelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where channel does not contain
        defaultMessageLogFiltering("channel.doesNotContain=" + UPDATED_CHANNEL, "channel.doesNotContain=" + DEFAULT_CHANNEL);
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientName equals to
        defaultMessageLogFiltering("recipientName.equals=" + DEFAULT_RECIPIENT_NAME, "recipientName.equals=" + UPDATED_RECIPIENT_NAME);
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientName in
        defaultMessageLogFiltering(
            "recipientName.in=" + DEFAULT_RECIPIENT_NAME + "," + UPDATED_RECIPIENT_NAME,
            "recipientName.in=" + UPDATED_RECIPIENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientName is not null
        defaultMessageLogFiltering("recipientName.specified=true", "recipientName.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientNameContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientName contains
        defaultMessageLogFiltering("recipientName.contains=" + DEFAULT_RECIPIENT_NAME, "recipientName.contains=" + UPDATED_RECIPIENT_NAME);
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientName does not contain
        defaultMessageLogFiltering(
            "recipientName.doesNotContain=" + UPDATED_RECIPIENT_NAME,
            "recipientName.doesNotContain=" + DEFAULT_RECIPIENT_NAME
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientAddressIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientAddress equals to
        defaultMessageLogFiltering(
            "recipientAddress.equals=" + DEFAULT_RECIPIENT_ADDRESS,
            "recipientAddress.equals=" + UPDATED_RECIPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientAddressIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientAddress in
        defaultMessageLogFiltering(
            "recipientAddress.in=" + DEFAULT_RECIPIENT_ADDRESS + "," + UPDATED_RECIPIENT_ADDRESS,
            "recipientAddress.in=" + UPDATED_RECIPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientAddressIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientAddress is not null
        defaultMessageLogFiltering("recipientAddress.specified=true", "recipientAddress.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientAddressContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientAddress contains
        defaultMessageLogFiltering(
            "recipientAddress.contains=" + DEFAULT_RECIPIENT_ADDRESS,
            "recipientAddress.contains=" + UPDATED_RECIPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByRecipientAddressNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where recipientAddress does not contain
        defaultMessageLogFiltering(
            "recipientAddress.doesNotContain=" + UPDATED_RECIPIENT_ADDRESS,
            "recipientAddress.doesNotContain=" + DEFAULT_RECIPIENT_ADDRESS
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsBySubjectIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where subject equals to
        defaultMessageLogFiltering("subject.equals=" + DEFAULT_SUBJECT, "subject.equals=" + UPDATED_SUBJECT);
    }

    @Test
    @Transactional
    void getAllMessageLogsBySubjectIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where subject in
        defaultMessageLogFiltering("subject.in=" + DEFAULT_SUBJECT + "," + UPDATED_SUBJECT, "subject.in=" + UPDATED_SUBJECT);
    }

    @Test
    @Transactional
    void getAllMessageLogsBySubjectIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where subject is not null
        defaultMessageLogFiltering("subject.specified=true", "subject.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsBySubjectContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where subject contains
        defaultMessageLogFiltering("subject.contains=" + DEFAULT_SUBJECT, "subject.contains=" + UPDATED_SUBJECT);
    }

    @Test
    @Transactional
    void getAllMessageLogsBySubjectNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where subject does not contain
        defaultMessageLogFiltering("subject.doesNotContain=" + UPDATED_SUBJECT, "subject.doesNotContain=" + DEFAULT_SUBJECT);
    }

    @Test
    @Transactional
    void getAllMessageLogsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where status equals to
        defaultMessageLogFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllMessageLogsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where status in
        defaultMessageLogFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllMessageLogsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where status is not null
        defaultMessageLogFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where status contains
        defaultMessageLogFiltering("status.contains=" + DEFAULT_STATUS, "status.contains=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllMessageLogsByStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where status does not contain
        defaultMessageLogFiltering("status.doesNotContain=" + UPDATED_STATUS, "status.doesNotContain=" + DEFAULT_STATUS);
    }

    @Test
    @Transactional
    void getAllMessageLogsBySentAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where sentAt equals to
        defaultMessageLogFiltering("sentAt.equals=" + DEFAULT_SENT_AT, "sentAt.equals=" + UPDATED_SENT_AT);
    }

    @Test
    @Transactional
    void getAllMessageLogsBySentAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where sentAt in
        defaultMessageLogFiltering("sentAt.in=" + DEFAULT_SENT_AT + "," + UPDATED_SENT_AT, "sentAt.in=" + UPDATED_SENT_AT);
    }

    @Test
    @Transactional
    void getAllMessageLogsBySentAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where sentAt is not null
        defaultMessageLogFiltering("sentAt.specified=true", "sentAt.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdDate equals to
        defaultMessageLogFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdDate in
        defaultMessageLogFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdDate is not null
        defaultMessageLogFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdBy equals to
        defaultMessageLogFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdBy in
        defaultMessageLogFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdBy is not null
        defaultMessageLogFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdBy contains
        defaultMessageLogFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllMessageLogsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        // Get all the messageLogList where createdBy does not contain
        defaultMessageLogFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    private void defaultMessageLogFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultMessageLogShouldBeFound(shouldBeFound);
        defaultMessageLogShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultMessageLogShouldBeFound(String filter) throws Exception {
        restMessageLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(messageLog.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].channel").value(hasItem(DEFAULT_CHANNEL)))
            .andExpect(jsonPath("$.[*].recipientName").value(hasItem(DEFAULT_RECIPIENT_NAME)))
            .andExpect(jsonPath("$.[*].recipientAddress").value(hasItem(DEFAULT_RECIPIENT_ADDRESS)))
            .andExpect(jsonPath("$.[*].subject").value(hasItem(DEFAULT_SUBJECT)))
            .andExpect(jsonPath("$.[*].message").value(hasItem(DEFAULT_MESSAGE)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS)))
            .andExpect(jsonPath("$.[*].sentAt").value(hasItem(DEFAULT_SENT_AT.toString())))
            .andExpect(jsonPath("$.[*].errorMessage").value(hasItem(DEFAULT_ERROR_MESSAGE)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restMessageLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultMessageLogShouldNotBeFound(String filter) throws Exception {
        restMessageLogMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restMessageLogMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingMessageLog() throws Exception {
        // Get the messageLog
        restMessageLogMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMessageLog() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the messageLog
        MessageLog updatedMessageLog = messageLogRepository.findById(messageLog.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMessageLog are not directly saved in db
        em.detach(updatedMessageLog);
        updatedMessageLog
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .channel(UPDATED_CHANNEL)
            .recipientName(UPDATED_RECIPIENT_NAME)
            .recipientAddress(UPDATED_RECIPIENT_ADDRESS)
            .subject(UPDATED_SUBJECT)
            .message(UPDATED_MESSAGE)
            .status(UPDATED_STATUS)
            .sentAt(UPDATED_SENT_AT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(updatedMessageLog);

        restMessageLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, messageLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(messageLogDTO))
            )
            .andExpect(status().isOk());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMessageLogToMatchAllProperties(updatedMessageLog);
    }

    @Test
    @Transactional
    void putNonExistingMessageLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        messageLog.setId(longCount.incrementAndGet());

        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMessageLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, messageLogDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(messageLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMessageLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        messageLog.setId(longCount.incrementAndGet());

        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMessageLogMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(messageLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMessageLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        messageLog.setId(longCount.incrementAndGet());

        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMessageLogMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(messageLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMessageLogWithPatch() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the messageLog using partial update
        MessageLog partialUpdatedMessageLog = new MessageLog();
        partialUpdatedMessageLog.setId(messageLog.getId());

        partialUpdatedMessageLog
            .referenceNo(UPDATED_REFERENCE_NO)
            .channel(UPDATED_CHANNEL)
            .recipientName(UPDATED_RECIPIENT_NAME)
            .recipientAddress(UPDATED_RECIPIENT_ADDRESS)
            .subject(UPDATED_SUBJECT)
            .errorMessage(UPDATED_ERROR_MESSAGE);

        restMessageLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMessageLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMessageLog))
            )
            .andExpect(status().isOk());

        // Validate the MessageLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMessageLogUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedMessageLog, messageLog),
            getPersistedMessageLog(messageLog)
        );
    }

    @Test
    @Transactional
    void fullUpdateMessageLogWithPatch() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the messageLog using partial update
        MessageLog partialUpdatedMessageLog = new MessageLog();
        partialUpdatedMessageLog.setId(messageLog.getId());

        partialUpdatedMessageLog
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .channel(UPDATED_CHANNEL)
            .recipientName(UPDATED_RECIPIENT_NAME)
            .recipientAddress(UPDATED_RECIPIENT_ADDRESS)
            .subject(UPDATED_SUBJECT)
            .message(UPDATED_MESSAGE)
            .status(UPDATED_STATUS)
            .sentAt(UPDATED_SENT_AT)
            .errorMessage(UPDATED_ERROR_MESSAGE)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restMessageLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMessageLog.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMessageLog))
            )
            .andExpect(status().isOk());

        // Validate the MessageLog in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMessageLogUpdatableFieldsEquals(partialUpdatedMessageLog, getPersistedMessageLog(partialUpdatedMessageLog));
    }

    @Test
    @Transactional
    void patchNonExistingMessageLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        messageLog.setId(longCount.incrementAndGet());

        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMessageLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, messageLogDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(messageLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMessageLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        messageLog.setId(longCount.incrementAndGet());

        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMessageLogMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(messageLogDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMessageLog() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        messageLog.setId(longCount.incrementAndGet());

        // Create the MessageLog
        MessageLogDTO messageLogDTO = messageLogMapper.toDto(messageLog);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMessageLogMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(messageLogDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the MessageLog in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMessageLog() throws Exception {
        // Initialize the database
        insertedMessageLog = messageLogRepository.saveAndFlush(messageLog);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the messageLog
        restMessageLogMockMvc
            .perform(delete(ENTITY_API_URL_ID, messageLog.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return messageLogRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected MessageLog getPersistedMessageLog(MessageLog messageLog) {
        return messageLogRepository.findById(messageLog.getId()).orElseThrow();
    }

    protected void assertPersistedMessageLogToMatchAllProperties(MessageLog expectedMessageLog) {
        assertMessageLogAllPropertiesEquals(expectedMessageLog, getPersistedMessageLog(expectedMessageLog));
    }

    protected void assertPersistedMessageLogToMatchUpdatableProperties(MessageLog expectedMessageLog) {
        assertMessageLogAllUpdatablePropertiesEquals(expectedMessageLog, getPersistedMessageLog(expectedMessageLog));
    }
}
