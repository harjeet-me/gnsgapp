package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.GranthiSinghAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.enumeration.GranthiSinghType;
import org.gnsg.v1.domain.enumeration.RecordStatus;
import org.gnsg.v1.repository.GranthiSinghRepository;
import org.gnsg.v1.service.dto.GranthiSinghDTO;
import org.gnsg.v1.service.mapper.GranthiSinghMapper;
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
 * Integration tests for the {@link GranthiSinghResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class GranthiSinghResourceIT {

    private static final GranthiSinghType DEFAULT_GRANTHI_TYPE = GranthiSinghType.GRANTHI;
    private static final GranthiSinghType UPDATED_GRANTHI_TYPE = GranthiSinghType.PATHI;

    private static final String DEFAULT_EMPLOYEE_NO = "AAAAAAAAAA";
    private static final String UPDATED_EMPLOYEE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_FULL_NAME = "AAAAAAAAAA";
    private static final String UPDATED_FULL_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DISPLAY_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DISPLAY_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_EMERGENCY_CONTACT_NAME = "AAAAAAAAAA";
    private static final String UPDATED_EMERGENCY_CONTACT_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_EMERGENCY_CONTACT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_EMERGENCY_CONTACT_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_SKILLS = "AAAAAAAAAA";
    private static final String UPDATED_SKILLS = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_DEFAULT_HOURLY_RATE = new BigDecimal(0);
    private static final BigDecimal UPDATED_DEFAULT_HOURLY_RATE = new BigDecimal(1);
    private static final BigDecimal SMALLER_DEFAULT_HOURLY_RATE = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_DEFAULT_PROGRAM_RATE = new BigDecimal(0);
    private static final BigDecimal UPDATED_DEFAULT_PROGRAM_RATE = new BigDecimal(1);
    private static final BigDecimal SMALLER_DEFAULT_PROGRAM_RATE = new BigDecimal(0 - 1);

    private static final String DEFAULT_PAYMENT_METHOD = "AAAAAAAAAA";
    private static final String UPDATED_PAYMENT_METHOD = "BBBBBBBBBB";

    private static final String DEFAULT_BANK_OR_PAYMENT_NOTE = "AAAAAAAAAA";
    private static final String UPDATED_BANK_OR_PAYMENT_NOTE = "BBBBBBBBBB";

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final RecordStatus DEFAULT_STATUS = RecordStatus.ACTIVE;
    private static final RecordStatus UPDATED_STATUS = RecordStatus.INACTIVE;

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final Instant DEFAULT_LAST_MODIFIED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_LAST_MODIFIED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_LAST_MODIFIED_BY = "AAAAAAAAAA";
    private static final String UPDATED_LAST_MODIFIED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/granthi-singhs";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private GranthiSinghRepository granthiSinghRepository;

    @Autowired
    private GranthiSinghMapper granthiSinghMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restGranthiSinghMockMvc;

    private GranthiSingh granthiSingh;

    private GranthiSingh insertedGranthiSingh;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static GranthiSingh createEntity() {
        return new GranthiSingh()
            .granthiType(DEFAULT_GRANTHI_TYPE)
            .employeeNo(DEFAULT_EMPLOYEE_NO)
            .fullName(DEFAULT_FULL_NAME)
            .displayName(DEFAULT_DISPLAY_NAME)
            .phone(DEFAULT_PHONE)
            .email(DEFAULT_EMAIL)
            .emergencyContactName(DEFAULT_EMERGENCY_CONTACT_NAME)
            .emergencyContactPhone(DEFAULT_EMERGENCY_CONTACT_PHONE)
            .address(DEFAULT_ADDRESS)
            .skills(DEFAULT_SKILLS)
            .defaultHourlyRate(DEFAULT_DEFAULT_HOURLY_RATE)
            .defaultProgramRate(DEFAULT_DEFAULT_PROGRAM_RATE)
            .paymentMethod(DEFAULT_PAYMENT_METHOD)
            .bankOrPaymentNote(DEFAULT_BANK_OR_PAYMENT_NOTE)
            .notes(DEFAULT_NOTES)
            .status(DEFAULT_STATUS)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY)
            .lastModifiedDate(DEFAULT_LAST_MODIFIED_DATE)
            .lastModifiedBy(DEFAULT_LAST_MODIFIED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static GranthiSingh createUpdatedEntity() {
        return new GranthiSingh()
            .granthiType(UPDATED_GRANTHI_TYPE)
            .employeeNo(UPDATED_EMPLOYEE_NO)
            .fullName(UPDATED_FULL_NAME)
            .displayName(UPDATED_DISPLAY_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .emergencyContactName(UPDATED_EMERGENCY_CONTACT_NAME)
            .emergencyContactPhone(UPDATED_EMERGENCY_CONTACT_PHONE)
            .address(UPDATED_ADDRESS)
            .skills(UPDATED_SKILLS)
            .defaultHourlyRate(UPDATED_DEFAULT_HOURLY_RATE)
            .defaultProgramRate(UPDATED_DEFAULT_PROGRAM_RATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .bankOrPaymentNote(UPDATED_BANK_OR_PAYMENT_NOTE)
            .notes(UPDATED_NOTES)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);
    }

    @BeforeEach
    void initTest() {
        granthiSingh = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedGranthiSingh != null) {
            granthiSinghRepository.delete(insertedGranthiSingh);
            insertedGranthiSingh = null;
        }
    }

    @Test
    @Transactional
    void createGranthiSingh() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);
        var returnedGranthiSinghDTO = om.readValue(
            restGranthiSinghMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiSinghDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            GranthiSinghDTO.class
        );

        // Validate the GranthiSingh in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedGranthiSingh = granthiSinghMapper.toEntity(returnedGranthiSinghDTO);
        assertGranthiSinghUpdatableFieldsEquals(returnedGranthiSingh, getPersistedGranthiSingh(returnedGranthiSingh));

        insertedGranthiSingh = returnedGranthiSingh;
    }

    @Test
    @Transactional
    void createGranthiSinghWithExistingId() throws Exception {
        // Create the GranthiSingh with an existing ID
        granthiSingh.setId(1L);
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restGranthiSinghMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiSinghDTO)))
            .andExpect(status().isBadRequest());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkGranthiTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        granthiSingh.setGranthiType(null);

        // Create the GranthiSingh, which fails.
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        restGranthiSinghMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiSinghDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkFullNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        granthiSingh.setFullName(null);

        // Create the GranthiSingh, which fails.
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        restGranthiSinghMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiSinghDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        granthiSingh.setStatus(null);

        // Create the GranthiSingh, which fails.
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        restGranthiSinghMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiSinghDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllGranthiSinghs() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList
        restGranthiSinghMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(granthiSingh.getId().intValue())))
            .andExpect(jsonPath("$.[*].granthiType").value(hasItem(DEFAULT_GRANTHI_TYPE.toString())))
            .andExpect(jsonPath("$.[*].employeeNo").value(hasItem(DEFAULT_EMPLOYEE_NO)))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].displayName").value(hasItem(DEFAULT_DISPLAY_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].emergencyContactName").value(hasItem(DEFAULT_EMERGENCY_CONTACT_NAME)))
            .andExpect(jsonPath("$.[*].emergencyContactPhone").value(hasItem(DEFAULT_EMERGENCY_CONTACT_PHONE)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].skills").value(hasItem(DEFAULT_SKILLS)))
            .andExpect(jsonPath("$.[*].defaultHourlyRate").value(hasItem(sameNumber(DEFAULT_DEFAULT_HOURLY_RATE))))
            .andExpect(jsonPath("$.[*].defaultProgramRate").value(hasItem(sameNumber(DEFAULT_DEFAULT_PROGRAM_RATE))))
            .andExpect(jsonPath("$.[*].paymentMethod").value(hasItem(DEFAULT_PAYMENT_METHOD)))
            .andExpect(jsonPath("$.[*].bankOrPaymentNote").value(hasItem(DEFAULT_BANK_OR_PAYMENT_NOTE)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)));
    }

    @Test
    @Transactional
    void getGranthiSingh() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get the granthiSingh
        restGranthiSinghMockMvc
            .perform(get(ENTITY_API_URL_ID, granthiSingh.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(granthiSingh.getId().intValue()))
            .andExpect(jsonPath("$.granthiType").value(DEFAULT_GRANTHI_TYPE.toString()))
            .andExpect(jsonPath("$.employeeNo").value(DEFAULT_EMPLOYEE_NO))
            .andExpect(jsonPath("$.fullName").value(DEFAULT_FULL_NAME))
            .andExpect(jsonPath("$.displayName").value(DEFAULT_DISPLAY_NAME))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.emergencyContactName").value(DEFAULT_EMERGENCY_CONTACT_NAME))
            .andExpect(jsonPath("$.emergencyContactPhone").value(DEFAULT_EMERGENCY_CONTACT_PHONE))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.skills").value(DEFAULT_SKILLS))
            .andExpect(jsonPath("$.defaultHourlyRate").value(sameNumber(DEFAULT_DEFAULT_HOURLY_RATE)))
            .andExpect(jsonPath("$.defaultProgramRate").value(sameNumber(DEFAULT_DEFAULT_PROGRAM_RATE)))
            .andExpect(jsonPath("$.paymentMethod").value(DEFAULT_PAYMENT_METHOD))
            .andExpect(jsonPath("$.bankOrPaymentNote").value(DEFAULT_BANK_OR_PAYMENT_NOTE))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY));
    }

    @Test
    @Transactional
    void getGranthiSinghsByIdFiltering() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        Long id = granthiSingh.getId();

        defaultGranthiSinghFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultGranthiSinghFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultGranthiSinghFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByGranthiTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where granthiType equals to
        defaultGranthiSinghFiltering("granthiType.equals=" + DEFAULT_GRANTHI_TYPE, "granthiType.equals=" + UPDATED_GRANTHI_TYPE);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByGranthiTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where granthiType in
        defaultGranthiSinghFiltering(
            "granthiType.in=" + DEFAULT_GRANTHI_TYPE + "," + UPDATED_GRANTHI_TYPE,
            "granthiType.in=" + UPDATED_GRANTHI_TYPE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByGranthiTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where granthiType is not null
        defaultGranthiSinghFiltering("granthiType.specified=true", "granthiType.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmployeeNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where employeeNo equals to
        defaultGranthiSinghFiltering("employeeNo.equals=" + DEFAULT_EMPLOYEE_NO, "employeeNo.equals=" + UPDATED_EMPLOYEE_NO);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmployeeNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where employeeNo in
        defaultGranthiSinghFiltering(
            "employeeNo.in=" + DEFAULT_EMPLOYEE_NO + "," + UPDATED_EMPLOYEE_NO,
            "employeeNo.in=" + UPDATED_EMPLOYEE_NO
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmployeeNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where employeeNo is not null
        defaultGranthiSinghFiltering("employeeNo.specified=true", "employeeNo.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmployeeNoContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where employeeNo contains
        defaultGranthiSinghFiltering("employeeNo.contains=" + DEFAULT_EMPLOYEE_NO, "employeeNo.contains=" + UPDATED_EMPLOYEE_NO);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmployeeNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where employeeNo does not contain
        defaultGranthiSinghFiltering(
            "employeeNo.doesNotContain=" + UPDATED_EMPLOYEE_NO,
            "employeeNo.doesNotContain=" + DEFAULT_EMPLOYEE_NO
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByFullNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where fullName equals to
        defaultGranthiSinghFiltering("fullName.equals=" + DEFAULT_FULL_NAME, "fullName.equals=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByFullNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where fullName in
        defaultGranthiSinghFiltering("fullName.in=" + DEFAULT_FULL_NAME + "," + UPDATED_FULL_NAME, "fullName.in=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByFullNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where fullName is not null
        defaultGranthiSinghFiltering("fullName.specified=true", "fullName.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByFullNameContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where fullName contains
        defaultGranthiSinghFiltering("fullName.contains=" + DEFAULT_FULL_NAME, "fullName.contains=" + UPDATED_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByFullNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where fullName does not contain
        defaultGranthiSinghFiltering("fullName.doesNotContain=" + UPDATED_FULL_NAME, "fullName.doesNotContain=" + DEFAULT_FULL_NAME);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDisplayNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where displayName equals to
        defaultGranthiSinghFiltering("displayName.equals=" + DEFAULT_DISPLAY_NAME, "displayName.equals=" + UPDATED_DISPLAY_NAME);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDisplayNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where displayName in
        defaultGranthiSinghFiltering(
            "displayName.in=" + DEFAULT_DISPLAY_NAME + "," + UPDATED_DISPLAY_NAME,
            "displayName.in=" + UPDATED_DISPLAY_NAME
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDisplayNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where displayName is not null
        defaultGranthiSinghFiltering("displayName.specified=true", "displayName.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDisplayNameContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where displayName contains
        defaultGranthiSinghFiltering("displayName.contains=" + DEFAULT_DISPLAY_NAME, "displayName.contains=" + UPDATED_DISPLAY_NAME);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDisplayNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where displayName does not contain
        defaultGranthiSinghFiltering(
            "displayName.doesNotContain=" + UPDATED_DISPLAY_NAME,
            "displayName.doesNotContain=" + DEFAULT_DISPLAY_NAME
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where phone equals to
        defaultGranthiSinghFiltering("phone.equals=" + DEFAULT_PHONE, "phone.equals=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where phone in
        defaultGranthiSinghFiltering("phone.in=" + DEFAULT_PHONE + "," + UPDATED_PHONE, "phone.in=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where phone is not null
        defaultGranthiSinghFiltering("phone.specified=true", "phone.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where phone contains
        defaultGranthiSinghFiltering("phone.contains=" + DEFAULT_PHONE, "phone.contains=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where phone does not contain
        defaultGranthiSinghFiltering("phone.doesNotContain=" + UPDATED_PHONE, "phone.doesNotContain=" + DEFAULT_PHONE);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where email equals to
        defaultGranthiSinghFiltering("email.equals=" + DEFAULT_EMAIL, "email.equals=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where email in
        defaultGranthiSinghFiltering("email.in=" + DEFAULT_EMAIL + "," + UPDATED_EMAIL, "email.in=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where email is not null
        defaultGranthiSinghFiltering("email.specified=true", "email.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where email contains
        defaultGranthiSinghFiltering("email.contains=" + DEFAULT_EMAIL, "email.contains=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where email does not contain
        defaultGranthiSinghFiltering("email.doesNotContain=" + UPDATED_EMAIL, "email.doesNotContain=" + DEFAULT_EMAIL);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactName equals to
        defaultGranthiSinghFiltering(
            "emergencyContactName.equals=" + DEFAULT_EMERGENCY_CONTACT_NAME,
            "emergencyContactName.equals=" + UPDATED_EMERGENCY_CONTACT_NAME
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactName in
        defaultGranthiSinghFiltering(
            "emergencyContactName.in=" + DEFAULT_EMERGENCY_CONTACT_NAME + "," + UPDATED_EMERGENCY_CONTACT_NAME,
            "emergencyContactName.in=" + UPDATED_EMERGENCY_CONTACT_NAME
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactName is not null
        defaultGranthiSinghFiltering("emergencyContactName.specified=true", "emergencyContactName.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactNameContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactName contains
        defaultGranthiSinghFiltering(
            "emergencyContactName.contains=" + DEFAULT_EMERGENCY_CONTACT_NAME,
            "emergencyContactName.contains=" + UPDATED_EMERGENCY_CONTACT_NAME
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactName does not contain
        defaultGranthiSinghFiltering(
            "emergencyContactName.doesNotContain=" + UPDATED_EMERGENCY_CONTACT_NAME,
            "emergencyContactName.doesNotContain=" + DEFAULT_EMERGENCY_CONTACT_NAME
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactPhone equals to
        defaultGranthiSinghFiltering(
            "emergencyContactPhone.equals=" + DEFAULT_EMERGENCY_CONTACT_PHONE,
            "emergencyContactPhone.equals=" + UPDATED_EMERGENCY_CONTACT_PHONE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactPhone in
        defaultGranthiSinghFiltering(
            "emergencyContactPhone.in=" + DEFAULT_EMERGENCY_CONTACT_PHONE + "," + UPDATED_EMERGENCY_CONTACT_PHONE,
            "emergencyContactPhone.in=" + UPDATED_EMERGENCY_CONTACT_PHONE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactPhone is not null
        defaultGranthiSinghFiltering("emergencyContactPhone.specified=true", "emergencyContactPhone.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactPhone contains
        defaultGranthiSinghFiltering(
            "emergencyContactPhone.contains=" + DEFAULT_EMERGENCY_CONTACT_PHONE,
            "emergencyContactPhone.contains=" + UPDATED_EMERGENCY_CONTACT_PHONE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByEmergencyContactPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where emergencyContactPhone does not contain
        defaultGranthiSinghFiltering(
            "emergencyContactPhone.doesNotContain=" + UPDATED_EMERGENCY_CONTACT_PHONE,
            "emergencyContactPhone.doesNotContain=" + DEFAULT_EMERGENCY_CONTACT_PHONE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate equals to
        defaultGranthiSinghFiltering(
            "defaultHourlyRate.equals=" + DEFAULT_DEFAULT_HOURLY_RATE,
            "defaultHourlyRate.equals=" + UPDATED_DEFAULT_HOURLY_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate in
        defaultGranthiSinghFiltering(
            "defaultHourlyRate.in=" + DEFAULT_DEFAULT_HOURLY_RATE + "," + UPDATED_DEFAULT_HOURLY_RATE,
            "defaultHourlyRate.in=" + UPDATED_DEFAULT_HOURLY_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate is not null
        defaultGranthiSinghFiltering("defaultHourlyRate.specified=true", "defaultHourlyRate.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate is greater than or equal to
        defaultGranthiSinghFiltering(
            "defaultHourlyRate.greaterThanOrEqual=" + DEFAULT_DEFAULT_HOURLY_RATE,
            "defaultHourlyRate.greaterThanOrEqual=" + UPDATED_DEFAULT_HOURLY_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate is less than or equal to
        defaultGranthiSinghFiltering(
            "defaultHourlyRate.lessThanOrEqual=" + DEFAULT_DEFAULT_HOURLY_RATE,
            "defaultHourlyRate.lessThanOrEqual=" + SMALLER_DEFAULT_HOURLY_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate is less than
        defaultGranthiSinghFiltering(
            "defaultHourlyRate.lessThan=" + UPDATED_DEFAULT_HOURLY_RATE,
            "defaultHourlyRate.lessThan=" + DEFAULT_DEFAULT_HOURLY_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultHourlyRateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultHourlyRate is greater than
        defaultGranthiSinghFiltering(
            "defaultHourlyRate.greaterThan=" + SMALLER_DEFAULT_HOURLY_RATE,
            "defaultHourlyRate.greaterThan=" + DEFAULT_DEFAULT_HOURLY_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate equals to
        defaultGranthiSinghFiltering(
            "defaultProgramRate.equals=" + DEFAULT_DEFAULT_PROGRAM_RATE,
            "defaultProgramRate.equals=" + UPDATED_DEFAULT_PROGRAM_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate in
        defaultGranthiSinghFiltering(
            "defaultProgramRate.in=" + DEFAULT_DEFAULT_PROGRAM_RATE + "," + UPDATED_DEFAULT_PROGRAM_RATE,
            "defaultProgramRate.in=" + UPDATED_DEFAULT_PROGRAM_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate is not null
        defaultGranthiSinghFiltering("defaultProgramRate.specified=true", "defaultProgramRate.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate is greater than or equal to
        defaultGranthiSinghFiltering(
            "defaultProgramRate.greaterThanOrEqual=" + DEFAULT_DEFAULT_PROGRAM_RATE,
            "defaultProgramRate.greaterThanOrEqual=" + UPDATED_DEFAULT_PROGRAM_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate is less than or equal to
        defaultGranthiSinghFiltering(
            "defaultProgramRate.lessThanOrEqual=" + DEFAULT_DEFAULT_PROGRAM_RATE,
            "defaultProgramRate.lessThanOrEqual=" + SMALLER_DEFAULT_PROGRAM_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate is less than
        defaultGranthiSinghFiltering(
            "defaultProgramRate.lessThan=" + UPDATED_DEFAULT_PROGRAM_RATE,
            "defaultProgramRate.lessThan=" + DEFAULT_DEFAULT_PROGRAM_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByDefaultProgramRateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where defaultProgramRate is greater than
        defaultGranthiSinghFiltering(
            "defaultProgramRate.greaterThan=" + SMALLER_DEFAULT_PROGRAM_RATE,
            "defaultProgramRate.greaterThan=" + DEFAULT_DEFAULT_PROGRAM_RATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPaymentMethodIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where paymentMethod equals to
        defaultGranthiSinghFiltering("paymentMethod.equals=" + DEFAULT_PAYMENT_METHOD, "paymentMethod.equals=" + UPDATED_PAYMENT_METHOD);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPaymentMethodIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where paymentMethod in
        defaultGranthiSinghFiltering(
            "paymentMethod.in=" + DEFAULT_PAYMENT_METHOD + "," + UPDATED_PAYMENT_METHOD,
            "paymentMethod.in=" + UPDATED_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPaymentMethodIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where paymentMethod is not null
        defaultGranthiSinghFiltering("paymentMethod.specified=true", "paymentMethod.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPaymentMethodContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where paymentMethod contains
        defaultGranthiSinghFiltering(
            "paymentMethod.contains=" + DEFAULT_PAYMENT_METHOD,
            "paymentMethod.contains=" + UPDATED_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByPaymentMethodNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where paymentMethod does not contain
        defaultGranthiSinghFiltering(
            "paymentMethod.doesNotContain=" + UPDATED_PAYMENT_METHOD,
            "paymentMethod.doesNotContain=" + DEFAULT_PAYMENT_METHOD
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByBankOrPaymentNoteIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where bankOrPaymentNote equals to
        defaultGranthiSinghFiltering(
            "bankOrPaymentNote.equals=" + DEFAULT_BANK_OR_PAYMENT_NOTE,
            "bankOrPaymentNote.equals=" + UPDATED_BANK_OR_PAYMENT_NOTE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByBankOrPaymentNoteIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where bankOrPaymentNote in
        defaultGranthiSinghFiltering(
            "bankOrPaymentNote.in=" + DEFAULT_BANK_OR_PAYMENT_NOTE + "," + UPDATED_BANK_OR_PAYMENT_NOTE,
            "bankOrPaymentNote.in=" + UPDATED_BANK_OR_PAYMENT_NOTE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByBankOrPaymentNoteIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where bankOrPaymentNote is not null
        defaultGranthiSinghFiltering("bankOrPaymentNote.specified=true", "bankOrPaymentNote.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByBankOrPaymentNoteContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where bankOrPaymentNote contains
        defaultGranthiSinghFiltering(
            "bankOrPaymentNote.contains=" + DEFAULT_BANK_OR_PAYMENT_NOTE,
            "bankOrPaymentNote.contains=" + UPDATED_BANK_OR_PAYMENT_NOTE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByBankOrPaymentNoteNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where bankOrPaymentNote does not contain
        defaultGranthiSinghFiltering(
            "bankOrPaymentNote.doesNotContain=" + UPDATED_BANK_OR_PAYMENT_NOTE,
            "bankOrPaymentNote.doesNotContain=" + DEFAULT_BANK_OR_PAYMENT_NOTE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where status equals to
        defaultGranthiSinghFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where status in
        defaultGranthiSinghFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where status is not null
        defaultGranthiSinghFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdDate equals to
        defaultGranthiSinghFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdDate in
        defaultGranthiSinghFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdDate is not null
        defaultGranthiSinghFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdBy equals to
        defaultGranthiSinghFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdBy in
        defaultGranthiSinghFiltering("createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY, "createdBy.in=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdBy is not null
        defaultGranthiSinghFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdBy contains
        defaultGranthiSinghFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where createdBy does not contain
        defaultGranthiSinghFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedDate equals to
        defaultGranthiSinghFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedDate in
        defaultGranthiSinghFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedDate is not null
        defaultGranthiSinghFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedBy equals to
        defaultGranthiSinghFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedBy in
        defaultGranthiSinghFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedBy is not null
        defaultGranthiSinghFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedBy contains
        defaultGranthiSinghFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllGranthiSinghsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        // Get all the granthiSinghList where lastModifiedBy does not contain
        defaultGranthiSinghFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    private void defaultGranthiSinghFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultGranthiSinghShouldBeFound(shouldBeFound);
        defaultGranthiSinghShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultGranthiSinghShouldBeFound(String filter) throws Exception {
        restGranthiSinghMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(granthiSingh.getId().intValue())))
            .andExpect(jsonPath("$.[*].granthiType").value(hasItem(DEFAULT_GRANTHI_TYPE.toString())))
            .andExpect(jsonPath("$.[*].employeeNo").value(hasItem(DEFAULT_EMPLOYEE_NO)))
            .andExpect(jsonPath("$.[*].fullName").value(hasItem(DEFAULT_FULL_NAME)))
            .andExpect(jsonPath("$.[*].displayName").value(hasItem(DEFAULT_DISPLAY_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].emergencyContactName").value(hasItem(DEFAULT_EMERGENCY_CONTACT_NAME)))
            .andExpect(jsonPath("$.[*].emergencyContactPhone").value(hasItem(DEFAULT_EMERGENCY_CONTACT_PHONE)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].skills").value(hasItem(DEFAULT_SKILLS)))
            .andExpect(jsonPath("$.[*].defaultHourlyRate").value(hasItem(sameNumber(DEFAULT_DEFAULT_HOURLY_RATE))))
            .andExpect(jsonPath("$.[*].defaultProgramRate").value(hasItem(sameNumber(DEFAULT_DEFAULT_PROGRAM_RATE))))
            .andExpect(jsonPath("$.[*].paymentMethod").value(hasItem(DEFAULT_PAYMENT_METHOD)))
            .andExpect(jsonPath("$.[*].bankOrPaymentNote").value(hasItem(DEFAULT_BANK_OR_PAYMENT_NOTE)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)));

        // Check, that the count call also returns 1
        restGranthiSinghMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultGranthiSinghShouldNotBeFound(String filter) throws Exception {
        restGranthiSinghMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restGranthiSinghMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingGranthiSingh() throws Exception {
        // Get the granthiSingh
        restGranthiSinghMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingGranthiSingh() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the granthiSingh
        GranthiSingh updatedGranthiSingh = granthiSinghRepository.findById(granthiSingh.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedGranthiSingh are not directly saved in db
        em.detach(updatedGranthiSingh);
        updatedGranthiSingh
            .granthiType(UPDATED_GRANTHI_TYPE)
            .employeeNo(UPDATED_EMPLOYEE_NO)
            .fullName(UPDATED_FULL_NAME)
            .displayName(UPDATED_DISPLAY_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .emergencyContactName(UPDATED_EMERGENCY_CONTACT_NAME)
            .emergencyContactPhone(UPDATED_EMERGENCY_CONTACT_PHONE)
            .address(UPDATED_ADDRESS)
            .skills(UPDATED_SKILLS)
            .defaultHourlyRate(UPDATED_DEFAULT_HOURLY_RATE)
            .defaultProgramRate(UPDATED_DEFAULT_PROGRAM_RATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .bankOrPaymentNote(UPDATED_BANK_OR_PAYMENT_NOTE)
            .notes(UPDATED_NOTES)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(updatedGranthiSingh);

        restGranthiSinghMockMvc
            .perform(
                put(ENTITY_API_URL_ID, granthiSinghDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(granthiSinghDTO))
            )
            .andExpect(status().isOk());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedGranthiSinghToMatchAllProperties(updatedGranthiSingh);
    }

    @Test
    @Transactional
    void putNonExistingGranthiSingh() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiSingh.setId(longCount.incrementAndGet());

        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGranthiSinghMockMvc
            .perform(
                put(ENTITY_API_URL_ID, granthiSinghDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(granthiSinghDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchGranthiSingh() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiSingh.setId(longCount.incrementAndGet());

        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiSinghMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(granthiSinghDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamGranthiSingh() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiSingh.setId(longCount.incrementAndGet());

        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiSinghMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiSinghDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateGranthiSinghWithPatch() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the granthiSingh using partial update
        GranthiSingh partialUpdatedGranthiSingh = new GranthiSingh();
        partialUpdatedGranthiSingh.setId(granthiSingh.getId());

        partialUpdatedGranthiSingh
            .granthiType(UPDATED_GRANTHI_TYPE)
            .fullName(UPDATED_FULL_NAME)
            .displayName(UPDATED_DISPLAY_NAME)
            .phone(UPDATED_PHONE)
            .emergencyContactPhone(UPDATED_EMERGENCY_CONTACT_PHONE)
            .address(UPDATED_ADDRESS)
            .defaultHourlyRate(UPDATED_DEFAULT_HOURLY_RATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .bankOrPaymentNote(UPDATED_BANK_OR_PAYMENT_NOTE)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restGranthiSinghMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGranthiSingh.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGranthiSingh))
            )
            .andExpect(status().isOk());

        // Validate the GranthiSingh in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGranthiSinghUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedGranthiSingh, granthiSingh),
            getPersistedGranthiSingh(granthiSingh)
        );
    }

    @Test
    @Transactional
    void fullUpdateGranthiSinghWithPatch() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the granthiSingh using partial update
        GranthiSingh partialUpdatedGranthiSingh = new GranthiSingh();
        partialUpdatedGranthiSingh.setId(granthiSingh.getId());

        partialUpdatedGranthiSingh
            .granthiType(UPDATED_GRANTHI_TYPE)
            .employeeNo(UPDATED_EMPLOYEE_NO)
            .fullName(UPDATED_FULL_NAME)
            .displayName(UPDATED_DISPLAY_NAME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .emergencyContactName(UPDATED_EMERGENCY_CONTACT_NAME)
            .emergencyContactPhone(UPDATED_EMERGENCY_CONTACT_PHONE)
            .address(UPDATED_ADDRESS)
            .skills(UPDATED_SKILLS)
            .defaultHourlyRate(UPDATED_DEFAULT_HOURLY_RATE)
            .defaultProgramRate(UPDATED_DEFAULT_PROGRAM_RATE)
            .paymentMethod(UPDATED_PAYMENT_METHOD)
            .bankOrPaymentNote(UPDATED_BANK_OR_PAYMENT_NOTE)
            .notes(UPDATED_NOTES)
            .status(UPDATED_STATUS)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY);

        restGranthiSinghMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGranthiSingh.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGranthiSingh))
            )
            .andExpect(status().isOk());

        // Validate the GranthiSingh in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGranthiSinghUpdatableFieldsEquals(partialUpdatedGranthiSingh, getPersistedGranthiSingh(partialUpdatedGranthiSingh));
    }

    @Test
    @Transactional
    void patchNonExistingGranthiSingh() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiSingh.setId(longCount.incrementAndGet());

        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGranthiSinghMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, granthiSinghDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(granthiSinghDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchGranthiSingh() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiSingh.setId(longCount.incrementAndGet());

        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiSinghMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(granthiSinghDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamGranthiSingh() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiSingh.setId(longCount.incrementAndGet());

        // Create the GranthiSingh
        GranthiSinghDTO granthiSinghDTO = granthiSinghMapper.toDto(granthiSingh);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiSinghMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(granthiSinghDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the GranthiSingh in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteGranthiSingh() throws Exception {
        // Initialize the database
        insertedGranthiSingh = granthiSinghRepository.saveAndFlush(granthiSingh);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the granthiSingh
        restGranthiSinghMockMvc
            .perform(delete(ENTITY_API_URL_ID, granthiSingh.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return granthiSinghRepository.count();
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

    protected GranthiSingh getPersistedGranthiSingh(GranthiSingh granthiSingh) {
        return granthiSinghRepository.findById(granthiSingh.getId()).orElseThrow();
    }

    protected void assertPersistedGranthiSinghToMatchAllProperties(GranthiSingh expectedGranthiSingh) {
        assertGranthiSinghAllPropertiesEquals(expectedGranthiSingh, getPersistedGranthiSingh(expectedGranthiSingh));
    }

    protected void assertPersistedGranthiSinghToMatchUpdatableProperties(GranthiSingh expectedGranthiSingh) {
        assertGranthiSinghAllUpdatablePropertiesEquals(expectedGranthiSingh, getPersistedGranthiSingh(expectedGranthiSingh));
    }
}
