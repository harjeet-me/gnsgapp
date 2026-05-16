package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.DonationReceiptAsserts.*;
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
import org.gnsg.v1.domain.DonationReceipt;
import org.gnsg.v1.domain.enumeration.DonationReceiptStatus;
import org.gnsg.v1.repository.DonationReceiptRepository;
import org.gnsg.v1.service.dto.DonationReceiptDTO;
import org.gnsg.v1.service.mapper.DonationReceiptMapper;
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
 * Integration tests for the {@link DonationReceiptResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class DonationReceiptResourceIT {

    private static final String DEFAULT_RECEIPT_NO = "AAAAAAAAAA";
    private static final String UPDATED_RECEIPT_NO = "BBBBBBBBBB";

    private static final String DEFAULT_DONOR_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DONOR_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DONOR_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_DONOR_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_DONOR_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_DONOR_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_DONOR_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_DONOR_ADDRESS = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DONATION_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DONATION_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DONATION_DATE = LocalDate.ofEpochDay(-1L);

    private static final BigDecimal DEFAULT_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_AMOUNT = new BigDecimal(0 - 1);

    private static final String DEFAULT_DONATION_CATEGORY = "AAAAAAAAAA";
    private static final String UPDATED_DONATION_CATEGORY = "BBBBBBBBBB";

    private static final String DEFAULT_PAYMENT_METHOD = "AAAAAAAAAA";
    private static final String UPDATED_PAYMENT_METHOD = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final DonationReceiptStatus DEFAULT_STATUS = DonationReceiptStatus.DRAFT;
    private static final DonationReceiptStatus UPDATED_STATUS = DonationReceiptStatus.ISSUED;

    private static final String DEFAULT_RECEIPT_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_RECEIPT_TEXT = "BBBBBBBBBB";

    private static final Instant DEFAULT_EMAILED_AT = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_EMAILED_AT = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_ISSUED_BY = "AAAAAAAAAA";
    private static final String UPDATED_ISSUED_BY = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/donation-receipts";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private DonationReceiptRepository donationReceiptRepository;

    @Autowired
    private DonationReceiptMapper donationReceiptMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restDonationReceiptMockMvc;

    private DonationReceipt donationReceipt;

    private DonationReceipt insertedDonationReceipt;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DonationReceipt createEntity() {
        return new DonationReceipt()
            .receiptNo(DEFAULT_RECEIPT_NO)
            .donorName(DEFAULT_DONOR_NAME)
            .donorPhone(DEFAULT_DONOR_PHONE)
            .donorEmail(DEFAULT_DONOR_EMAIL)
            .donorAddress(DEFAULT_DONOR_ADDRESS)
            .donationDate(DEFAULT_DONATION_DATE)
            .amount(DEFAULT_AMOUNT)
            .donationCategory(DEFAULT_DONATION_CATEGORY)
            .paymentMethod(DEFAULT_PAYMENT_METHOD)
            .referenceType(DEFAULT_REFERENCE_TYPE)
            .referenceNo(DEFAULT_REFERENCE_NO)
            .status(DEFAULT_STATUS)
            .receiptText(DEFAULT_RECEIPT_TEXT)
            .emailedAt(DEFAULT_EMAILED_AT)
            .issuedBy(DEFAULT_ISSUED_BY)
            .notes(DEFAULT_NOTES)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static DonationReceipt createUpdatedEntity() {
        return new DonationReceipt()
            .receiptNo(UPDATED_RECEIPT_NO)
            .donorName(UPDATED_DONOR_NAME)
            .donorPhone(UPDATED_DONOR_PHONE)
            .donorEmail(UPDATED_DONOR_EMAIL)
            .donorAddress(UPDATED_DONOR_ADDRESS)
            .donationDate(UPDATED_DONATION_DATE)
            .amount(UPDATED_AMOUNT)
            .donationCategory(UPDATED_DONATION_CATEGORY)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .receiptText(UPDATED_RECEIPT_TEXT)
            .emailedAt(UPDATED_EMAILED_AT)
            .issuedBy(UPDATED_ISSUED_BY)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        donationReceipt = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedDonationReceipt != null) {
            donationReceiptRepository.delete(insertedDonationReceipt);
            insertedDonationReceipt = null;
        }
    }

    @Test
    @Transactional
    void createDonationReceipt() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);
        var returnedDonationReceiptDTO = om.readValue(
            restDonationReceiptMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            DonationReceiptDTO.class
        );

        // Validate the DonationReceipt in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedDonationReceipt = donationReceiptMapper.toEntity(returnedDonationReceiptDTO);
        assertDonationReceiptUpdatableFieldsEquals(returnedDonationReceipt, getPersistedDonationReceipt(returnedDonationReceipt));

        insertedDonationReceipt = returnedDonationReceipt;
    }

    @Test
    @Transactional
    void createDonationReceiptWithExistingId() throws Exception {
        // Create the DonationReceipt with an existing ID
        donationReceipt.setId(1L);
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restDonationReceiptMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isBadRequest());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkReceiptNoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        donationReceipt.setReceiptNo(null);

        // Create the DonationReceipt, which fails.
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        restDonationReceiptMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDonorNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        donationReceipt.setDonorName(null);

        // Create the DonationReceipt, which fails.
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        restDonationReceiptMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDonationDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        donationReceipt.setDonationDate(null);

        // Create the DonationReceipt, which fails.
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        restDonationReceiptMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAmountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        donationReceipt.setAmount(null);

        // Create the DonationReceipt, which fails.
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        restDonationReceiptMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        donationReceipt.setStatus(null);

        // Create the DonationReceipt, which fails.
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        restDonationReceiptMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllDonationReceipts() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList
        restDonationReceiptMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(donationReceipt.getId().intValue())))
            .andExpect(jsonPath("$.[*].receiptNo").value(hasItem(DEFAULT_RECEIPT_NO)))
            .andExpect(jsonPath("$.[*].donorName").value(hasItem(DEFAULT_DONOR_NAME)))
            .andExpect(jsonPath("$.[*].donorPhone").value(hasItem(DEFAULT_DONOR_PHONE)))
            .andExpect(jsonPath("$.[*].donorEmail").value(hasItem(DEFAULT_DONOR_EMAIL)))
            .andExpect(jsonPath("$.[*].donorAddress").value(hasItem(DEFAULT_DONOR_ADDRESS)))
            .andExpect(jsonPath("$.[*].donationDate").value(hasItem(DEFAULT_DONATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].donationCategory").value(hasItem(DEFAULT_DONATION_CATEGORY)))
            .andExpect(jsonPath("$.[*].paymentMethod").value(hasItem(DEFAULT_PAYMENT_METHOD)))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].receiptText").value(hasItem(DEFAULT_RECEIPT_TEXT)))
            .andExpect(jsonPath("$.[*].emailedAt").value(hasItem(DEFAULT_EMAILED_AT.toString())))
            .andExpect(jsonPath("$.[*].issuedBy").value(hasItem(DEFAULT_ISSUED_BY)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @Test
    @Transactional
    void getDonationReceipt() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get the donationReceipt
        restDonationReceiptMockMvc
            .perform(get(ENTITY_API_URL_ID, donationReceipt.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(donationReceipt.getId().intValue()))
            .andExpect(jsonPath("$.receiptNo").value(DEFAULT_RECEIPT_NO))
            .andExpect(jsonPath("$.donorName").value(DEFAULT_DONOR_NAME))
            .andExpect(jsonPath("$.donorPhone").value(DEFAULT_DONOR_PHONE))
            .andExpect(jsonPath("$.donorEmail").value(DEFAULT_DONOR_EMAIL))
            .andExpect(jsonPath("$.donorAddress").value(DEFAULT_DONOR_ADDRESS))
            .andExpect(jsonPath("$.donationDate").value(DEFAULT_DONATION_DATE.toString()))
            .andExpect(jsonPath("$.amount").value(sameNumber(DEFAULT_AMOUNT)))
            .andExpect(jsonPath("$.donationCategory").value(DEFAULT_DONATION_CATEGORY))
            .andExpect(jsonPath("$.paymentMethod").value(DEFAULT_PAYMENT_METHOD))
            .andExpect(jsonPath("$.referenceType").value(DEFAULT_REFERENCE_TYPE))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.receiptText").value(DEFAULT_RECEIPT_TEXT))
            .andExpect(jsonPath("$.emailedAt").value(DEFAULT_EMAILED_AT.toString()))
            .andExpect(jsonPath("$.issuedBy").value(DEFAULT_ISSUED_BY))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getDonationReceiptsByIdFiltering() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        Long id = donationReceipt.getId();

        defaultDonationReceiptFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultDonationReceiptFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultDonationReceiptFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReceiptNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where receiptNo equals to
        defaultDonationReceiptFiltering("receiptNo.equals=" + DEFAULT_RECEIPT_NO, "receiptNo.equals=" + UPDATED_RECEIPT_NO);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReceiptNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where receiptNo in
        defaultDonationReceiptFiltering(
            "receiptNo.in=" + DEFAULT_RECEIPT_NO + "," + UPDATED_RECEIPT_NO,
            "receiptNo.in=" + UPDATED_RECEIPT_NO
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReceiptNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where receiptNo is not null
        defaultDonationReceiptFiltering("receiptNo.specified=true", "receiptNo.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReceiptNoContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where receiptNo contains
        defaultDonationReceiptFiltering("receiptNo.contains=" + DEFAULT_RECEIPT_NO, "receiptNo.contains=" + UPDATED_RECEIPT_NO);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReceiptNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where receiptNo does not contain
        defaultDonationReceiptFiltering("receiptNo.doesNotContain=" + UPDATED_RECEIPT_NO, "receiptNo.doesNotContain=" + DEFAULT_RECEIPT_NO);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorName equals to
        defaultDonationReceiptFiltering("donorName.equals=" + DEFAULT_DONOR_NAME, "donorName.equals=" + UPDATED_DONOR_NAME);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorName in
        defaultDonationReceiptFiltering(
            "donorName.in=" + DEFAULT_DONOR_NAME + "," + UPDATED_DONOR_NAME,
            "donorName.in=" + UPDATED_DONOR_NAME
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorName is not null
        defaultDonationReceiptFiltering("donorName.specified=true", "donorName.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorNameContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorName contains
        defaultDonationReceiptFiltering("donorName.contains=" + DEFAULT_DONOR_NAME, "donorName.contains=" + UPDATED_DONOR_NAME);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorName does not contain
        defaultDonationReceiptFiltering("donorName.doesNotContain=" + UPDATED_DONOR_NAME, "donorName.doesNotContain=" + DEFAULT_DONOR_NAME);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorPhone equals to
        defaultDonationReceiptFiltering("donorPhone.equals=" + DEFAULT_DONOR_PHONE, "donorPhone.equals=" + UPDATED_DONOR_PHONE);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorPhone in
        defaultDonationReceiptFiltering(
            "donorPhone.in=" + DEFAULT_DONOR_PHONE + "," + UPDATED_DONOR_PHONE,
            "donorPhone.in=" + UPDATED_DONOR_PHONE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorPhone is not null
        defaultDonationReceiptFiltering("donorPhone.specified=true", "donorPhone.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorPhone contains
        defaultDonationReceiptFiltering("donorPhone.contains=" + DEFAULT_DONOR_PHONE, "donorPhone.contains=" + UPDATED_DONOR_PHONE);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorPhone does not contain
        defaultDonationReceiptFiltering(
            "donorPhone.doesNotContain=" + UPDATED_DONOR_PHONE,
            "donorPhone.doesNotContain=" + DEFAULT_DONOR_PHONE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorEmail equals to
        defaultDonationReceiptFiltering("donorEmail.equals=" + DEFAULT_DONOR_EMAIL, "donorEmail.equals=" + UPDATED_DONOR_EMAIL);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorEmail in
        defaultDonationReceiptFiltering(
            "donorEmail.in=" + DEFAULT_DONOR_EMAIL + "," + UPDATED_DONOR_EMAIL,
            "donorEmail.in=" + UPDATED_DONOR_EMAIL
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorEmail is not null
        defaultDonationReceiptFiltering("donorEmail.specified=true", "donorEmail.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorEmail contains
        defaultDonationReceiptFiltering("donorEmail.contains=" + DEFAULT_DONOR_EMAIL, "donorEmail.contains=" + UPDATED_DONOR_EMAIL);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonorEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donorEmail does not contain
        defaultDonationReceiptFiltering(
            "donorEmail.doesNotContain=" + UPDATED_DONOR_EMAIL,
            "donorEmail.doesNotContain=" + DEFAULT_DONOR_EMAIL
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate equals to
        defaultDonationReceiptFiltering("donationDate.equals=" + DEFAULT_DONATION_DATE, "donationDate.equals=" + UPDATED_DONATION_DATE);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate in
        defaultDonationReceiptFiltering(
            "donationDate.in=" + DEFAULT_DONATION_DATE + "," + UPDATED_DONATION_DATE,
            "donationDate.in=" + UPDATED_DONATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate is not null
        defaultDonationReceiptFiltering("donationDate.specified=true", "donationDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate is greater than or equal to
        defaultDonationReceiptFiltering(
            "donationDate.greaterThanOrEqual=" + DEFAULT_DONATION_DATE,
            "donationDate.greaterThanOrEqual=" + UPDATED_DONATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate is less than or equal to
        defaultDonationReceiptFiltering(
            "donationDate.lessThanOrEqual=" + DEFAULT_DONATION_DATE,
            "donationDate.lessThanOrEqual=" + SMALLER_DONATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate is less than
        defaultDonationReceiptFiltering("donationDate.lessThan=" + UPDATED_DONATION_DATE, "donationDate.lessThan=" + DEFAULT_DONATION_DATE);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationDate is greater than
        defaultDonationReceiptFiltering(
            "donationDate.greaterThan=" + SMALLER_DONATION_DATE,
            "donationDate.greaterThan=" + DEFAULT_DONATION_DATE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount equals to
        defaultDonationReceiptFiltering("amount.equals=" + DEFAULT_AMOUNT, "amount.equals=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount in
        defaultDonationReceiptFiltering("amount.in=" + DEFAULT_AMOUNT + "," + UPDATED_AMOUNT, "amount.in=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount is not null
        defaultDonationReceiptFiltering("amount.specified=true", "amount.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount is greater than or equal to
        defaultDonationReceiptFiltering("amount.greaterThanOrEqual=" + DEFAULT_AMOUNT, "amount.greaterThanOrEqual=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount is less than or equal to
        defaultDonationReceiptFiltering("amount.lessThanOrEqual=" + DEFAULT_AMOUNT, "amount.lessThanOrEqual=" + SMALLER_AMOUNT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount is less than
        defaultDonationReceiptFiltering("amount.lessThan=" + UPDATED_AMOUNT, "amount.lessThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where amount is greater than
        defaultDonationReceiptFiltering("amount.greaterThan=" + SMALLER_AMOUNT, "amount.greaterThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationCategory equals to
        defaultDonationReceiptFiltering(
            "donationCategory.equals=" + DEFAULT_DONATION_CATEGORY,
            "donationCategory.equals=" + UPDATED_DONATION_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationCategory in
        defaultDonationReceiptFiltering(
            "donationCategory.in=" + DEFAULT_DONATION_CATEGORY + "," + UPDATED_DONATION_CATEGORY,
            "donationCategory.in=" + UPDATED_DONATION_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationCategory is not null
        defaultDonationReceiptFiltering("donationCategory.specified=true", "donationCategory.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationCategoryContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationCategory contains
        defaultDonationReceiptFiltering(
            "donationCategory.contains=" + DEFAULT_DONATION_CATEGORY,
            "donationCategory.contains=" + UPDATED_DONATION_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByDonationCategoryNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where donationCategory does not contain
        defaultDonationReceiptFiltering(
            "donationCategory.doesNotContain=" + UPDATED_DONATION_CATEGORY,
            "donationCategory.doesNotContain=" + DEFAULT_DONATION_CATEGORY
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByPaymentMethodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where paymentMethod equals to
        defaultDonationReceiptFiltering("paymentMethod.equals=" + DEFAULT_PAYMENT_METHOD, "paymentMethod.equals=" + UPDATED_PAYMENT_METHOD);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByPaymentMethodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where paymentMethod in
        defaultDonationReceiptFiltering(
            "paymentMethod.in=" + DEFAULT_PAYMENT_METHOD + "," + UPDATED_PAYMENT_METHOD,
            "paymentMethod.in=" + UPDATED_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByPaymentMethodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where paymentMethod is not null
        defaultDonationReceiptFiltering("paymentMethod.specified=true", "paymentMethod.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByPaymentMethodContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where paymentMethod contains
        defaultDonationReceiptFiltering(
            "paymentMethod.contains=" + DEFAULT_PAYMENT_METHOD,
            "paymentMethod.contains=" + UPDATED_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByPaymentMethodNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where paymentMethod does not contain
        defaultDonationReceiptFiltering(
            "paymentMethod.doesNotContain=" + UPDATED_PAYMENT_METHOD,
            "paymentMethod.doesNotContain=" + DEFAULT_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceType equals to
        defaultDonationReceiptFiltering("referenceType.equals=" + DEFAULT_REFERENCE_TYPE, "referenceType.equals=" + UPDATED_REFERENCE_TYPE);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceType in
        defaultDonationReceiptFiltering(
            "referenceType.in=" + DEFAULT_REFERENCE_TYPE + "," + UPDATED_REFERENCE_TYPE,
            "referenceType.in=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceType is not null
        defaultDonationReceiptFiltering("referenceType.specified=true", "referenceType.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceType contains
        defaultDonationReceiptFiltering(
            "referenceType.contains=" + DEFAULT_REFERENCE_TYPE,
            "referenceType.contains=" + UPDATED_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceType does not contain
        defaultDonationReceiptFiltering(
            "referenceType.doesNotContain=" + UPDATED_REFERENCE_TYPE,
            "referenceType.doesNotContain=" + DEFAULT_REFERENCE_TYPE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceNo equals to
        defaultDonationReceiptFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceNo in
        defaultDonationReceiptFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceNo is not null
        defaultDonationReceiptFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceNo contains
        defaultDonationReceiptFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where referenceNo does not contain
        defaultDonationReceiptFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where status equals to
        defaultDonationReceiptFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where status in
        defaultDonationReceiptFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where status is not null
        defaultDonationReceiptFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByEmailedAtIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where emailedAt equals to
        defaultDonationReceiptFiltering("emailedAt.equals=" + DEFAULT_EMAILED_AT, "emailedAt.equals=" + UPDATED_EMAILED_AT);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByEmailedAtIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where emailedAt in
        defaultDonationReceiptFiltering(
            "emailedAt.in=" + DEFAULT_EMAILED_AT + "," + UPDATED_EMAILED_AT,
            "emailedAt.in=" + UPDATED_EMAILED_AT
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByEmailedAtIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where emailedAt is not null
        defaultDonationReceiptFiltering("emailedAt.specified=true", "emailedAt.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByIssuedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where issuedBy equals to
        defaultDonationReceiptFiltering("issuedBy.equals=" + DEFAULT_ISSUED_BY, "issuedBy.equals=" + UPDATED_ISSUED_BY);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByIssuedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where issuedBy in
        defaultDonationReceiptFiltering("issuedBy.in=" + DEFAULT_ISSUED_BY + "," + UPDATED_ISSUED_BY, "issuedBy.in=" + UPDATED_ISSUED_BY);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByIssuedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where issuedBy is not null
        defaultDonationReceiptFiltering("issuedBy.specified=true", "issuedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByIssuedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where issuedBy contains
        defaultDonationReceiptFiltering("issuedBy.contains=" + DEFAULT_ISSUED_BY, "issuedBy.contains=" + UPDATED_ISSUED_BY);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByIssuedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where issuedBy does not contain
        defaultDonationReceiptFiltering("issuedBy.doesNotContain=" + UPDATED_ISSUED_BY, "issuedBy.doesNotContain=" + DEFAULT_ISSUED_BY);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdDate equals to
        defaultDonationReceiptFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdDate in
        defaultDonationReceiptFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdDate is not null
        defaultDonationReceiptFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdBy equals to
        defaultDonationReceiptFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdBy in
        defaultDonationReceiptFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdBy is not null
        defaultDonationReceiptFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdBy contains
        defaultDonationReceiptFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllDonationReceiptsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        // Get all the donationReceiptList where createdBy does not contain
        defaultDonationReceiptFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    private void defaultDonationReceiptFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultDonationReceiptShouldBeFound(shouldBeFound);
        defaultDonationReceiptShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultDonationReceiptShouldBeFound(String filter) throws Exception {
        restDonationReceiptMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(donationReceipt.getId().intValue())))
            .andExpect(jsonPath("$.[*].receiptNo").value(hasItem(DEFAULT_RECEIPT_NO)))
            .andExpect(jsonPath("$.[*].donorName").value(hasItem(DEFAULT_DONOR_NAME)))
            .andExpect(jsonPath("$.[*].donorPhone").value(hasItem(DEFAULT_DONOR_PHONE)))
            .andExpect(jsonPath("$.[*].donorEmail").value(hasItem(DEFAULT_DONOR_EMAIL)))
            .andExpect(jsonPath("$.[*].donorAddress").value(hasItem(DEFAULT_DONOR_ADDRESS)))
            .andExpect(jsonPath("$.[*].donationDate").value(hasItem(DEFAULT_DONATION_DATE.toString())))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].donationCategory").value(hasItem(DEFAULT_DONATION_CATEGORY)))
            .andExpect(jsonPath("$.[*].paymentMethod").value(hasItem(DEFAULT_PAYMENT_METHOD)))
            .andExpect(jsonPath("$.[*].referenceType").value(hasItem(DEFAULT_REFERENCE_TYPE)))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].receiptText").value(hasItem(DEFAULT_RECEIPT_TEXT)))
            .andExpect(jsonPath("$.[*].emailedAt").value(hasItem(DEFAULT_EMAILED_AT.toString())))
            .andExpect(jsonPath("$.[*].issuedBy").value(hasItem(DEFAULT_ISSUED_BY)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restDonationReceiptMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultDonationReceiptShouldNotBeFound(String filter) throws Exception {
        restDonationReceiptMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restDonationReceiptMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingDonationReceipt() throws Exception {
        // Get the donationReceipt
        restDonationReceiptMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingDonationReceipt() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the donationReceipt
        DonationReceipt updatedDonationReceipt = donationReceiptRepository.findById(donationReceipt.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedDonationReceipt are not directly saved in db
        em.detach(updatedDonationReceipt);
        updatedDonationReceipt
            .receiptNo(UPDATED_RECEIPT_NO)
            .donorName(UPDATED_DONOR_NAME)
            .donorPhone(UPDATED_DONOR_PHONE)
            .donorEmail(UPDATED_DONOR_EMAIL)
            .donorAddress(UPDATED_DONOR_ADDRESS)
            .donationDate(UPDATED_DONATION_DATE)
            .amount(UPDATED_AMOUNT)
            .donationCategory(UPDATED_DONATION_CATEGORY)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .receiptText(UPDATED_RECEIPT_TEXT)
            .emailedAt(UPDATED_EMAILED_AT)
            .issuedBy(UPDATED_ISSUED_BY)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(updatedDonationReceipt);

        restDonationReceiptMockMvc
            .perform(
                put(ENTITY_API_URL_ID, donationReceiptDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(donationReceiptDTO))
            )
            .andExpect(status().isOk());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedDonationReceiptToMatchAllProperties(updatedDonationReceipt);
    }

    @Test
    @Transactional
    void putNonExistingDonationReceipt() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        donationReceipt.setId(longCount.incrementAndGet());

        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDonationReceiptMockMvc
            .perform(
                put(ENTITY_API_URL_ID, donationReceiptDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(donationReceiptDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchDonationReceipt() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        donationReceipt.setId(longCount.incrementAndGet());

        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDonationReceiptMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(donationReceiptDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamDonationReceipt() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        donationReceipt.setId(longCount.incrementAndGet());

        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDonationReceiptMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateDonationReceiptWithPatch() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the donationReceipt using partial update
        DonationReceipt partialUpdatedDonationReceipt = new DonationReceipt();
        partialUpdatedDonationReceipt.setId(donationReceipt.getId());

        partialUpdatedDonationReceipt
            .donorName(UPDATED_DONOR_NAME)
            .donorPhone(UPDATED_DONOR_PHONE)
            .donationDate(UPDATED_DONATION_DATE)
            .donationCategory(UPDATED_DONATION_CATEGORY)
            .emailedAt(UPDATED_EMAILED_AT)
            .createdDate(UPDATED_CREATED_DATE);

        restDonationReceiptMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDonationReceipt.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDonationReceipt))
            )
            .andExpect(status().isOk());

        // Validate the DonationReceipt in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDonationReceiptUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedDonationReceipt, donationReceipt),
            getPersistedDonationReceipt(donationReceipt)
        );
    }

    @Test
    @Transactional
    void fullUpdateDonationReceiptWithPatch() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the donationReceipt using partial update
        DonationReceipt partialUpdatedDonationReceipt = new DonationReceipt();
        partialUpdatedDonationReceipt.setId(donationReceipt.getId());

        partialUpdatedDonationReceipt
            .receiptNo(UPDATED_RECEIPT_NO)
            .donorName(UPDATED_DONOR_NAME)
            .donorPhone(UPDATED_DONOR_PHONE)
            .donorEmail(UPDATED_DONOR_EMAIL)
            .donorAddress(UPDATED_DONOR_ADDRESS)
            .donationDate(UPDATED_DONATION_DATE)
            .amount(UPDATED_AMOUNT)
            .donationCategory(UPDATED_DONATION_CATEGORY)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .referenceType(UPDATED_REFERENCE_TYPE)
            .referenceNo(UPDATED_REFERENCE_NO)
            .status(UPDATED_STATUS)
            .receiptText(UPDATED_RECEIPT_TEXT)
            .emailedAt(UPDATED_EMAILED_AT)
            .issuedBy(UPDATED_ISSUED_BY)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restDonationReceiptMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedDonationReceipt.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedDonationReceipt))
            )
            .andExpect(status().isOk());

        // Validate the DonationReceipt in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertDonationReceiptUpdatableFieldsEquals(
            partialUpdatedDonationReceipt,
            getPersistedDonationReceipt(partialUpdatedDonationReceipt)
        );
    }

    @Test
    @Transactional
    void patchNonExistingDonationReceipt() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        donationReceipt.setId(longCount.incrementAndGet());

        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restDonationReceiptMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, donationReceiptDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(donationReceiptDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchDonationReceipt() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        donationReceipt.setId(longCount.incrementAndGet());

        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDonationReceiptMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(donationReceiptDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamDonationReceipt() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        donationReceipt.setId(longCount.incrementAndGet());

        // Create the DonationReceipt
        DonationReceiptDTO donationReceiptDTO = donationReceiptMapper.toDto(donationReceipt);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restDonationReceiptMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(donationReceiptDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the DonationReceipt in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteDonationReceipt() throws Exception {
        // Initialize the database
        insertedDonationReceipt = donationReceiptRepository.saveAndFlush(donationReceipt);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the donationReceipt
        restDonationReceiptMockMvc
            .perform(delete(ENTITY_API_URL_ID, donationReceipt.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return donationReceiptRepository.count();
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

    protected DonationReceipt getPersistedDonationReceipt(DonationReceipt donationReceipt) {
        return donationReceiptRepository.findById(donationReceipt.getId()).orElseThrow();
    }

    protected void assertPersistedDonationReceiptToMatchAllProperties(DonationReceipt expectedDonationReceipt) {
        assertDonationReceiptAllPropertiesEquals(expectedDonationReceipt, getPersistedDonationReceipt(expectedDonationReceipt));
    }

    protected void assertPersistedDonationReceiptToMatchUpdatableProperties(DonationReceipt expectedDonationReceipt) {
        assertDonationReceiptAllUpdatablePropertiesEquals(expectedDonationReceipt, getPersistedDonationReceipt(expectedDonationReceipt));
    }
}
