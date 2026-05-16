package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.PaymentBatchAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.PaymentBatch;
import org.gnsg.v1.domain.enumeration.PaymentStatus;
import org.gnsg.v1.repository.PaymentBatchRepository;
import org.gnsg.v1.service.dto.PaymentBatchDTO;
import org.gnsg.v1.service.mapper.PaymentBatchMapper;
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
 * Integration tests for the {@link PaymentBatchResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class PaymentBatchResourceIT {

    private static final String DEFAULT_BATCH_NO = "AAAAAAAAAA";
    private static final String UPDATED_BATCH_NO = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_PERIOD_START_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_START_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_PERIOD_START_DATE = LocalDate.ofEpochDay(-1L);

    private static final LocalDate DEFAULT_PERIOD_END_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_PERIOD_END_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_PERIOD_END_DATE = LocalDate.ofEpochDay(-1L);

    private static final Integer DEFAULT_TOTAL_LINES = 0;
    private static final Integer UPDATED_TOTAL_LINES = 1;
    private static final Integer SMALLER_TOTAL_LINES = 0 - 1;

    private static final Integer DEFAULT_TOTAL_DUTIES = 0;
    private static final Integer UPDATED_TOTAL_DUTIES = 1;
    private static final Integer SMALLER_TOTAL_DUTIES = 0 - 1;

    private static final BigDecimal DEFAULT_TOTAL_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_TOTAL_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_TOTAL_AMOUNT = new BigDecimal(0 - 1);

    private static final PaymentStatus DEFAULT_STATUS = PaymentStatus.DRAFT;
    private static final PaymentStatus UPDATED_STATUS = PaymentStatus.UPCOMING;

    private static final String DEFAULT_APPROVED_BY = "AAAAAAAAAA";
    private static final String UPDATED_APPROVED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_APPROVED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_APPROVED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final Instant DEFAULT_PAID_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_PAID_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_PAYMENT_METHOD = "AAAAAAAAAA";
    private static final String UPDATED_PAYMENT_METHOD = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ARCHIVED = false;
    private static final Boolean UPDATED_ARCHIVED = true;

    private static final String ENTITY_API_URL = "/api/payment-batches";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PaymentBatchRepository paymentBatchRepository;

    @Autowired
    private PaymentBatchMapper paymentBatchMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPaymentBatchMockMvc;

    private PaymentBatch paymentBatch;

    private PaymentBatch insertedPaymentBatch;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PaymentBatch createEntity() {
        return new PaymentBatch()
            .batchNo(DEFAULT_BATCH_NO)
            .periodStartDate(DEFAULT_PERIOD_START_DATE)
            .periodEndDate(DEFAULT_PERIOD_END_DATE)
            .totalLines(DEFAULT_TOTAL_LINES)
            .totalDuties(DEFAULT_TOTAL_DUTIES)
            .totalAmount(DEFAULT_TOTAL_AMOUNT)
            .status(DEFAULT_STATUS)
            .approvedBy(DEFAULT_APPROVED_BY)
            .approvedDate(DEFAULT_APPROVED_DATE)
            .paidDate(DEFAULT_PAID_DATE)
            .paymentMethod(DEFAULT_PAYMENT_METHOD)
            .notes(DEFAULT_NOTES)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY)
            .archived(DEFAULT_ARCHIVED);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PaymentBatch createUpdatedEntity() {
        return new PaymentBatch()
            .batchNo(UPDATED_BATCH_NO)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .totalLines(UPDATED_TOTAL_LINES)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .status(UPDATED_STATUS)
            .approvedBy(UPDATED_APPROVED_BY)
            .approvedDate(UPDATED_APPROVED_DATE)
            .paidDate(UPDATED_PAID_DATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);
    }

    @BeforeEach
    void initTest() {
        paymentBatch = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPaymentBatch != null) {
            paymentBatchRepository.delete(insertedPaymentBatch);
            insertedPaymentBatch = null;
        }
    }

    @Test
    @Transactional
    void createPaymentBatch() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);
        var returnedPaymentBatchDTO = om.readValue(
            restPaymentBatchMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PaymentBatchDTO.class
        );

        // Validate the PaymentBatch in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPaymentBatch = paymentBatchMapper.toEntity(returnedPaymentBatchDTO);
        assertPaymentBatchUpdatableFieldsEquals(returnedPaymentBatch, getPersistedPaymentBatch(returnedPaymentBatch));

        insertedPaymentBatch = returnedPaymentBatch;
    }

    @Test
    @Transactional
    void createPaymentBatchWithExistingId() throws Exception {
        // Create the PaymentBatch with an existing ID
        paymentBatch.setId(1L);
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPaymentBatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkBatchNoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentBatch.setBatchNo(null);

        // Create the PaymentBatch, which fails.
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        restPaymentBatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodStartDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentBatch.setPeriodStartDate(null);

        // Create the PaymentBatch, which fails.
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        restPaymentBatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPeriodEndDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentBatch.setPeriodEndDate(null);

        // Create the PaymentBatch, which fails.
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        restPaymentBatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentBatch.setStatus(null);

        // Create the PaymentBatch, which fails.
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        restPaymentBatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPaymentBatches() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList
        restPaymentBatchMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(paymentBatch.getId().intValue())))
            .andExpect(jsonPath("$.[*].batchNo").value(hasItem(DEFAULT_BATCH_NO)))
            .andExpect(jsonPath("$.[*].periodStartDate").value(hasItem(DEFAULT_PERIOD_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].periodEndDate").value(hasItem(DEFAULT_PERIOD_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].totalLines").value(hasItem(DEFAULT_TOTAL_LINES)))
            .andExpect(jsonPath("$.[*].totalDuties").value(hasItem(DEFAULT_TOTAL_DUTIES)))
            .andExpect(jsonPath("$.[*].totalAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_AMOUNT))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].approvedBy").value(hasItem(DEFAULT_APPROVED_BY)))
            .andExpect(jsonPath("$.[*].approvedDate").value(hasItem(DEFAULT_APPROVED_DATE.toString())))
            .andExpect(jsonPath("$.[*].paidDate").value(hasItem(DEFAULT_PAID_DATE.toString())))
            .andExpect(jsonPath("$.[*].paymentMethod").value(hasItem(DEFAULT_PAYMENT_METHOD)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].archived").value(hasItem(DEFAULT_ARCHIVED)));
    }

    @Test
    @Transactional
    void getPaymentBatch() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get the paymentBatch
        restPaymentBatchMockMvc
            .perform(get(ENTITY_API_URL_ID, paymentBatch.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(paymentBatch.getId().intValue()))
            .andExpect(jsonPath("$.batchNo").value(DEFAULT_BATCH_NO))
            .andExpect(jsonPath("$.periodStartDate").value(DEFAULT_PERIOD_START_DATE.toString()))
            .andExpect(jsonPath("$.periodEndDate").value(DEFAULT_PERIOD_END_DATE.toString()))
            .andExpect(jsonPath("$.totalLines").value(DEFAULT_TOTAL_LINES))
            .andExpect(jsonPath("$.totalDuties").value(DEFAULT_TOTAL_DUTIES))
            .andExpect(jsonPath("$.totalAmount").value(sameNumber(DEFAULT_TOTAL_AMOUNT)))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.approvedBy").value(DEFAULT_APPROVED_BY))
            .andExpect(jsonPath("$.approvedDate").value(DEFAULT_APPROVED_DATE.toString()))
            .andExpect(jsonPath("$.paidDate").value(DEFAULT_PAID_DATE.toString()))
            .andExpect(jsonPath("$.paymentMethod").value(DEFAULT_PAYMENT_METHOD))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.archived").value(DEFAULT_ARCHIVED));
    }

    @Test
    @Transactional
    void getPaymentBatchesByIdFiltering() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        Long id = paymentBatch.getId();

        defaultPaymentBatchFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPaymentBatchFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPaymentBatchFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByBatchNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where batchNo equals to
        defaultPaymentBatchFiltering("batchNo.equals=" + DEFAULT_BATCH_NO, "batchNo.equals=" + UPDATED_BATCH_NO);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByBatchNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where batchNo in
        defaultPaymentBatchFiltering("batchNo.in=" + DEFAULT_BATCH_NO + "," + UPDATED_BATCH_NO, "batchNo.in=" + UPDATED_BATCH_NO);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByBatchNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where batchNo is not null
        defaultPaymentBatchFiltering("batchNo.specified=true", "batchNo.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByBatchNoContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where batchNo contains
        defaultPaymentBatchFiltering("batchNo.contains=" + DEFAULT_BATCH_NO, "batchNo.contains=" + UPDATED_BATCH_NO);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByBatchNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where batchNo does not contain
        defaultPaymentBatchFiltering("batchNo.doesNotContain=" + UPDATED_BATCH_NO, "batchNo.doesNotContain=" + DEFAULT_BATCH_NO);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate equals to
        defaultPaymentBatchFiltering(
            "periodStartDate.equals=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.equals=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate in
        defaultPaymentBatchFiltering(
            "periodStartDate.in=" + DEFAULT_PERIOD_START_DATE + "," + UPDATED_PERIOD_START_DATE,
            "periodStartDate.in=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate is not null
        defaultPaymentBatchFiltering("periodStartDate.specified=true", "periodStartDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate is greater than or equal to
        defaultPaymentBatchFiltering(
            "periodStartDate.greaterThanOrEqual=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.greaterThanOrEqual=" + UPDATED_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate is less than or equal to
        defaultPaymentBatchFiltering(
            "periodStartDate.lessThanOrEqual=" + DEFAULT_PERIOD_START_DATE,
            "periodStartDate.lessThanOrEqual=" + SMALLER_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate is less than
        defaultPaymentBatchFiltering(
            "periodStartDate.lessThan=" + UPDATED_PERIOD_START_DATE,
            "periodStartDate.lessThan=" + DEFAULT_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodStartDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodStartDate is greater than
        defaultPaymentBatchFiltering(
            "periodStartDate.greaterThan=" + SMALLER_PERIOD_START_DATE,
            "periodStartDate.greaterThan=" + DEFAULT_PERIOD_START_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate equals to
        defaultPaymentBatchFiltering("periodEndDate.equals=" + DEFAULT_PERIOD_END_DATE, "periodEndDate.equals=" + UPDATED_PERIOD_END_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate in
        defaultPaymentBatchFiltering(
            "periodEndDate.in=" + DEFAULT_PERIOD_END_DATE + "," + UPDATED_PERIOD_END_DATE,
            "periodEndDate.in=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate is not null
        defaultPaymentBatchFiltering("periodEndDate.specified=true", "periodEndDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate is greater than or equal to
        defaultPaymentBatchFiltering(
            "periodEndDate.greaterThanOrEqual=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.greaterThanOrEqual=" + UPDATED_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate is less than or equal to
        defaultPaymentBatchFiltering(
            "periodEndDate.lessThanOrEqual=" + DEFAULT_PERIOD_END_DATE,
            "periodEndDate.lessThanOrEqual=" + SMALLER_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate is less than
        defaultPaymentBatchFiltering(
            "periodEndDate.lessThan=" + UPDATED_PERIOD_END_DATE,
            "periodEndDate.lessThan=" + DEFAULT_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPeriodEndDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where periodEndDate is greater than
        defaultPaymentBatchFiltering(
            "periodEndDate.greaterThan=" + SMALLER_PERIOD_END_DATE,
            "periodEndDate.greaterThan=" + DEFAULT_PERIOD_END_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines equals to
        defaultPaymentBatchFiltering("totalLines.equals=" + DEFAULT_TOTAL_LINES, "totalLines.equals=" + UPDATED_TOTAL_LINES);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines in
        defaultPaymentBatchFiltering(
            "totalLines.in=" + DEFAULT_TOTAL_LINES + "," + UPDATED_TOTAL_LINES,
            "totalLines.in=" + UPDATED_TOTAL_LINES
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines is not null
        defaultPaymentBatchFiltering("totalLines.specified=true", "totalLines.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines is greater than or equal to
        defaultPaymentBatchFiltering(
            "totalLines.greaterThanOrEqual=" + DEFAULT_TOTAL_LINES,
            "totalLines.greaterThanOrEqual=" + UPDATED_TOTAL_LINES
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines is less than or equal to
        defaultPaymentBatchFiltering(
            "totalLines.lessThanOrEqual=" + DEFAULT_TOTAL_LINES,
            "totalLines.lessThanOrEqual=" + SMALLER_TOTAL_LINES
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines is less than
        defaultPaymentBatchFiltering("totalLines.lessThan=" + UPDATED_TOTAL_LINES, "totalLines.lessThan=" + DEFAULT_TOTAL_LINES);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalLinesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalLines is greater than
        defaultPaymentBatchFiltering("totalLines.greaterThan=" + SMALLER_TOTAL_LINES, "totalLines.greaterThan=" + DEFAULT_TOTAL_LINES);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties equals to
        defaultPaymentBatchFiltering("totalDuties.equals=" + DEFAULT_TOTAL_DUTIES, "totalDuties.equals=" + UPDATED_TOTAL_DUTIES);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties in
        defaultPaymentBatchFiltering(
            "totalDuties.in=" + DEFAULT_TOTAL_DUTIES + "," + UPDATED_TOTAL_DUTIES,
            "totalDuties.in=" + UPDATED_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties is not null
        defaultPaymentBatchFiltering("totalDuties.specified=true", "totalDuties.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties is greater than or equal to
        defaultPaymentBatchFiltering(
            "totalDuties.greaterThanOrEqual=" + DEFAULT_TOTAL_DUTIES,
            "totalDuties.greaterThanOrEqual=" + UPDATED_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties is less than or equal to
        defaultPaymentBatchFiltering(
            "totalDuties.lessThanOrEqual=" + DEFAULT_TOTAL_DUTIES,
            "totalDuties.lessThanOrEqual=" + SMALLER_TOTAL_DUTIES
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties is less than
        defaultPaymentBatchFiltering("totalDuties.lessThan=" + UPDATED_TOTAL_DUTIES, "totalDuties.lessThan=" + DEFAULT_TOTAL_DUTIES);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalDutiesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalDuties is greater than
        defaultPaymentBatchFiltering("totalDuties.greaterThan=" + SMALLER_TOTAL_DUTIES, "totalDuties.greaterThan=" + DEFAULT_TOTAL_DUTIES);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount equals to
        defaultPaymentBatchFiltering("totalAmount.equals=" + DEFAULT_TOTAL_AMOUNT, "totalAmount.equals=" + UPDATED_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount in
        defaultPaymentBatchFiltering(
            "totalAmount.in=" + DEFAULT_TOTAL_AMOUNT + "," + UPDATED_TOTAL_AMOUNT,
            "totalAmount.in=" + UPDATED_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount is not null
        defaultPaymentBatchFiltering("totalAmount.specified=true", "totalAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount is greater than or equal to
        defaultPaymentBatchFiltering(
            "totalAmount.greaterThanOrEqual=" + DEFAULT_TOTAL_AMOUNT,
            "totalAmount.greaterThanOrEqual=" + UPDATED_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount is less than or equal to
        defaultPaymentBatchFiltering(
            "totalAmount.lessThanOrEqual=" + DEFAULT_TOTAL_AMOUNT,
            "totalAmount.lessThanOrEqual=" + SMALLER_TOTAL_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount is less than
        defaultPaymentBatchFiltering("totalAmount.lessThan=" + UPDATED_TOTAL_AMOUNT, "totalAmount.lessThan=" + DEFAULT_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByTotalAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where totalAmount is greater than
        defaultPaymentBatchFiltering("totalAmount.greaterThan=" + SMALLER_TOTAL_AMOUNT, "totalAmount.greaterThan=" + DEFAULT_TOTAL_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where status equals to
        defaultPaymentBatchFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where status in
        defaultPaymentBatchFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where status is not null
        defaultPaymentBatchFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedBy equals to
        defaultPaymentBatchFiltering("approvedBy.equals=" + DEFAULT_APPROVED_BY, "approvedBy.equals=" + UPDATED_APPROVED_BY);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedBy in
        defaultPaymentBatchFiltering(
            "approvedBy.in=" + DEFAULT_APPROVED_BY + "," + UPDATED_APPROVED_BY,
            "approvedBy.in=" + UPDATED_APPROVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedBy is not null
        defaultPaymentBatchFiltering("approvedBy.specified=true", "approvedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedBy contains
        defaultPaymentBatchFiltering("approvedBy.contains=" + DEFAULT_APPROVED_BY, "approvedBy.contains=" + UPDATED_APPROVED_BY);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedBy does not contain
        defaultPaymentBatchFiltering(
            "approvedBy.doesNotContain=" + UPDATED_APPROVED_BY,
            "approvedBy.doesNotContain=" + DEFAULT_APPROVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedDate equals to
        defaultPaymentBatchFiltering("approvedDate.equals=" + DEFAULT_APPROVED_DATE, "approvedDate.equals=" + UPDATED_APPROVED_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedDate in
        defaultPaymentBatchFiltering(
            "approvedDate.in=" + DEFAULT_APPROVED_DATE + "," + UPDATED_APPROVED_DATE,
            "approvedDate.in=" + UPDATED_APPROVED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByApprovedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where approvedDate is not null
        defaultPaymentBatchFiltering("approvedDate.specified=true", "approvedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaidDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paidDate equals to
        defaultPaymentBatchFiltering("paidDate.equals=" + DEFAULT_PAID_DATE, "paidDate.equals=" + UPDATED_PAID_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaidDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paidDate in
        defaultPaymentBatchFiltering("paidDate.in=" + DEFAULT_PAID_DATE + "," + UPDATED_PAID_DATE, "paidDate.in=" + UPDATED_PAID_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaidDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paidDate is not null
        defaultPaymentBatchFiltering("paidDate.specified=true", "paidDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaymentMethodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paymentMethod equals to
        defaultPaymentBatchFiltering("paymentMethod.equals=" + DEFAULT_PAYMENT_METHOD, "paymentMethod.equals=" + UPDATED_PAYMENT_METHOD);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaymentMethodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paymentMethod in
        defaultPaymentBatchFiltering(
            "paymentMethod.in=" + DEFAULT_PAYMENT_METHOD + "," + UPDATED_PAYMENT_METHOD,
            "paymentMethod.in=" + UPDATED_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaymentMethodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paymentMethod is not null
        defaultPaymentBatchFiltering("paymentMethod.specified=true", "paymentMethod.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaymentMethodContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paymentMethod contains
        defaultPaymentBatchFiltering(
            "paymentMethod.contains=" + DEFAULT_PAYMENT_METHOD,
            "paymentMethod.contains=" + UPDATED_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByPaymentMethodNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where paymentMethod does not contain
        defaultPaymentBatchFiltering(
            "paymentMethod.doesNotContain=" + UPDATED_PAYMENT_METHOD,
            "paymentMethod.doesNotContain=" + DEFAULT_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdDate equals to
        defaultPaymentBatchFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdDate in
        defaultPaymentBatchFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdDate is not null
        defaultPaymentBatchFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdBy equals to
        defaultPaymentBatchFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdBy in
        defaultPaymentBatchFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdBy is not null
        defaultPaymentBatchFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdBy contains
        defaultPaymentBatchFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where createdBy does not contain
        defaultPaymentBatchFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedDate equals to
        defaultPaymentBatchFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedDate in
        defaultPaymentBatchFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedDate is not null
        defaultPaymentBatchFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedBy equals to
        defaultPaymentBatchFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedBy in
        defaultPaymentBatchFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedBy is not null
        defaultPaymentBatchFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedBy contains
        defaultPaymentBatchFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where lastModifiedBy does not contain
        defaultPaymentBatchFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByArchivedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where archived equals to
        defaultPaymentBatchFiltering("archived.equals=" + DEFAULT_ARCHIVED, "archived.equals=" + UPDATED_ARCHIVED);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByArchivedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where archived in
        defaultPaymentBatchFiltering("archived.in=" + DEFAULT_ARCHIVED + "," + UPDATED_ARCHIVED, "archived.in=" + UPDATED_ARCHIVED);
    }

    @Test
    @Transactional
    void getAllPaymentBatchesByArchivedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        // Get all the paymentBatchList where archived is not null
        defaultPaymentBatchFiltering("archived.specified=true", "archived.specified=false");
    }

    private void defaultPaymentBatchFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPaymentBatchShouldBeFound(shouldBeFound);
        defaultPaymentBatchShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPaymentBatchShouldBeFound(String filter) throws Exception {
        restPaymentBatchMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(paymentBatch.getId().intValue())))
            .andExpect(jsonPath("$.[*].batchNo").value(hasItem(DEFAULT_BATCH_NO)))
            .andExpect(jsonPath("$.[*].periodStartDate").value(hasItem(DEFAULT_PERIOD_START_DATE.toString())))
            .andExpect(jsonPath("$.[*].periodEndDate").value(hasItem(DEFAULT_PERIOD_END_DATE.toString())))
            .andExpect(jsonPath("$.[*].totalLines").value(hasItem(DEFAULT_TOTAL_LINES)))
            .andExpect(jsonPath("$.[*].totalDuties").value(hasItem(DEFAULT_TOTAL_DUTIES)))
            .andExpect(jsonPath("$.[*].totalAmount").value(hasItem(sameNumber(DEFAULT_TOTAL_AMOUNT))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].approvedBy").value(hasItem(DEFAULT_APPROVED_BY)))
            .andExpect(jsonPath("$.[*].approvedDate").value(hasItem(DEFAULT_APPROVED_DATE.toString())))
            .andExpect(jsonPath("$.[*].paidDate").value(hasItem(DEFAULT_PAID_DATE.toString())))
            .andExpect(jsonPath("$.[*].paymentMethod").value(hasItem(DEFAULT_PAYMENT_METHOD)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].archived").value(hasItem(DEFAULT_ARCHIVED)));

        // Check, that the count call also returns 1
        restPaymentBatchMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPaymentBatchShouldNotBeFound(String filter) throws Exception {
        restPaymentBatchMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPaymentBatchMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPaymentBatch() throws Exception {
        // Get the paymentBatch
        restPaymentBatchMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPaymentBatch() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the paymentBatch
        PaymentBatch updatedPaymentBatch = paymentBatchRepository.findById(paymentBatch.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPaymentBatch are not directly saved in db
        em.detach(updatedPaymentBatch);
        updatedPaymentBatch
            .batchNo(UPDATED_BATCH_NO)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .totalLines(UPDATED_TOTAL_LINES)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .status(UPDATED_STATUS)
            .approvedBy(UPDATED_APPROVED_BY)
            .approvedDate(UPDATED_APPROVED_DATE)
            .paidDate(UPDATED_PAID_DATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(updatedPaymentBatch);

        restPaymentBatchMockMvc
            .perform(
                put(ENTITY_API_URL_ID, paymentBatchDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(paymentBatchDTO))
            )
            .andExpect(status().isOk());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPaymentBatchToMatchAllProperties(updatedPaymentBatch);
    }

    @Test
    @Transactional
    void putNonExistingPaymentBatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentBatch.setId(longCount.incrementAndGet());

        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPaymentBatchMockMvc
            .perform(
                put(ENTITY_API_URL_ID, paymentBatchDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(paymentBatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPaymentBatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentBatch.setId(longCount.incrementAndGet());

        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentBatchMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(paymentBatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPaymentBatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentBatch.setId(longCount.incrementAndGet());

        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentBatchMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePaymentBatchWithPatch() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the paymentBatch using partial update
        PaymentBatch partialUpdatedPaymentBatch = new PaymentBatch();
        partialUpdatedPaymentBatch.setId(paymentBatch.getId());

        partialUpdatedPaymentBatch
            .totalLines(UPDATED_TOTAL_LINES)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .status(UPDATED_STATUS)
            .approvedBy(UPDATED_APPROVED_BY)
            .paidDate(UPDATED_PAID_DATE)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restPaymentBatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPaymentBatch.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPaymentBatch))
            )
            .andExpect(status().isOk());

        // Validate the PaymentBatch in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPaymentBatchUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPaymentBatch, paymentBatch),
            getPersistedPaymentBatch(paymentBatch)
        );
    }

    @Test
    @Transactional
    void fullUpdatePaymentBatchWithPatch() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the paymentBatch using partial update
        PaymentBatch partialUpdatedPaymentBatch = new PaymentBatch();
        partialUpdatedPaymentBatch.setId(paymentBatch.getId());

        partialUpdatedPaymentBatch
            .batchNo(UPDATED_BATCH_NO)
            .periodStartDate(UPDATED_PERIOD_START_DATE)
            .periodEndDate(UPDATED_PERIOD_END_DATE)
            .totalLines(UPDATED_TOTAL_LINES)
            .totalDuties(UPDATED_TOTAL_DUTIES)
            .totalAmount(UPDATED_TOTAL_AMOUNT)
            .status(UPDATED_STATUS)
            .approvedBy(UPDATED_APPROVED_BY)
            .approvedDate(UPDATED_APPROVED_DATE)
            .paidDate(UPDATED_PAID_DATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);

        restPaymentBatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPaymentBatch.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPaymentBatch))
            )
            .andExpect(status().isOk());

        // Validate the PaymentBatch in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPaymentBatchUpdatableFieldsEquals(partialUpdatedPaymentBatch, getPersistedPaymentBatch(partialUpdatedPaymentBatch));
    }

    @Test
    @Transactional
    void patchNonExistingPaymentBatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentBatch.setId(longCount.incrementAndGet());

        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPaymentBatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, paymentBatchDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(paymentBatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPaymentBatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentBatch.setId(longCount.incrementAndGet());

        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentBatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(paymentBatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPaymentBatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentBatch.setId(longCount.incrementAndGet());

        // Create the PaymentBatch
        PaymentBatchDTO paymentBatchDTO = paymentBatchMapper.toDto(paymentBatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentBatchMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(paymentBatchDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PaymentBatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePaymentBatch() throws Exception {
        // Initialize the database
        insertedPaymentBatch = paymentBatchRepository.saveAndFlush(paymentBatch);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the paymentBatch
        restPaymentBatchMockMvc
            .perform(delete(ENTITY_API_URL_ID, paymentBatch.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return paymentBatchRepository.count();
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

    protected PaymentBatch getPersistedPaymentBatch(PaymentBatch paymentBatch) {
        return paymentBatchRepository.findById(paymentBatch.getId()).orElseThrow();
    }

    protected void assertPersistedPaymentBatchToMatchAllProperties(PaymentBatch expectedPaymentBatch) {
        assertPaymentBatchAllPropertiesEquals(expectedPaymentBatch, getPersistedPaymentBatch(expectedPaymentBatch));
    }

    protected void assertPersistedPaymentBatchToMatchUpdatableProperties(PaymentBatch expectedPaymentBatch) {
        assertPaymentBatchAllUpdatablePropertiesEquals(expectedPaymentBatch, getPersistedPaymentBatch(expectedPaymentBatch));
    }
}
