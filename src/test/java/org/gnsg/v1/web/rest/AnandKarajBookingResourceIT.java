package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.AnandKarajBookingAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameInstant;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.AnandKarajBooking;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.Location;
import org.gnsg.v1.domain.enumeration.BookingStatus;
import org.gnsg.v1.repository.AnandKarajBookingRepository;
import org.gnsg.v1.service.AnandKarajBookingService;
import org.gnsg.v1.service.dto.AnandKarajBookingDTO;
import org.gnsg.v1.service.mapper.AnandKarajBookingMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/**
 * Integration tests for the {@link AnandKarajBookingResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class AnandKarajBookingResourceIT {

    private static final String DEFAULT_REFERENCE_NO = "AAAAAAAAAA";
    private static final String UPDATED_REFERENCE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_EXTERNAL_REF_NO = "AAAAAAAAAA";
    private static final String UPDATED_EXTERNAL_REF_NO = "BBBBBBBBBB";

    private static final String DEFAULT_TITLE = "AAAAAAAAAA";
    private static final String UPDATED_TITLE = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_ANAND_KARAJ_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_ANAND_KARAJ_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_ANAND_KARAJ_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_START_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_START_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_END_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_END_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final Integer DEFAULT_DURATION_MINUTES = 0;
    private static final Integer UPDATED_DURATION_MINUTES = 1;
    private static final Integer SMALLER_DURATION_MINUTES = 0 - 1;

    private static final BookingStatus DEFAULT_STATUS = BookingStatus.DRAFT;
    private static final BookingStatus UPDATED_STATUS = BookingStatus.PENDING;

    private static final String DEFAULT_CONTACT_PERSON = "AAAAAAAAAA";
    private static final String UPDATED_CONTACT_PERSON = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_EMAIL = "BBBBBBBBBB";

    private static final String DEFAULT_LOCATION_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_LOCATION_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_GROOM_NAME = "AAAAAAAAAA";
    private static final String UPDATED_GROOM_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_GROOM_FATHER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_GROOM_FATHER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_GROOM_MOTHER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_GROOM_MOTHER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_GROOM_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_GROOM_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_BRIDE_NAME = "AAAAAAAAAA";
    private static final String UPDATED_BRIDE_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_BRIDE_FATHER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_BRIDE_FATHER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_BRIDE_MOTHER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_BRIDE_MOTHER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_BRIDE_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_BRIDE_ADDRESS = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_AMOUNT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_DEPOSIT_PAID = new BigDecimal(0);
    private static final BigDecimal UPDATED_DEPOSIT_PAID = new BigDecimal(1);
    private static final BigDecimal SMALLER_DEPOSIT_PAID = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_BALANCE_DUE = new BigDecimal(0);
    private static final BigDecimal UPDATED_BALANCE_DUE = new BigDecimal(1);
    private static final BigDecimal SMALLER_BALANCE_DUE = new BigDecimal(0 - 1);

    private static final String DEFAULT_PAYMENT_STATUS = "AAAAAAAAAA";
    private static final String UPDATED_PAYMENT_STATUS = "BBBBBBBBBB";

    private static final String DEFAULT_RECEIPT_NO = "AAAAAAAAAA";
    private static final String UPDATED_RECEIPT_NO = "BBBBBBBBBB";

    private static final String DEFAULT_SOURCE_CHANNEL = "AAAAAAAAAA";
    private static final String UPDATED_SOURCE_CHANNEL = "BBBBBBBBBB";

    private static final String DEFAULT_SPECIAL_INSTRUCTIONS = "AAAAAAAAAA";
    private static final String UPDATED_SPECIAL_INSTRUCTIONS = "BBBBBBBBBB";

    private static final String DEFAULT_INTERNAL_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_INTERNAL_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_CONFIRMATION_TEXT = "AAAAAAAAAA";
    private static final String UPDATED_CONFIRMATION_TEXT = "BBBBBBBBBB";

    private static final String DEFAULT_EXTRA_DATA = "AAAAAAAAAA";
    private static final String UPDATED_EXTRA_DATA = "BBBBBBBBBB";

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

    private static final String ENTITY_API_URL = "/api/anand-karaj-bookings";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private AnandKarajBookingRepository anandKarajBookingRepository;

    @Mock
    private AnandKarajBookingRepository anandKarajBookingRepositoryMock;

    @Autowired
    private AnandKarajBookingMapper anandKarajBookingMapper;

    @Mock
    private AnandKarajBookingService anandKarajBookingServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restAnandKarajBookingMockMvc;

    private AnandKarajBooking anandKarajBooking;

    private AnandKarajBooking insertedAnandKarajBooking;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static AnandKarajBooking createEntity() {
        return new AnandKarajBooking()
            .referenceNo(DEFAULT_REFERENCE_NO)
            .externalRefNo(DEFAULT_EXTERNAL_REF_NO)
            .title(DEFAULT_TITLE)
            .anandKarajDate(DEFAULT_ANAND_KARAJ_DATE)
            .startTime(DEFAULT_START_TIME)
            .endTime(DEFAULT_END_TIME)
            .durationMinutes(DEFAULT_DURATION_MINUTES)
            .status(DEFAULT_STATUS)
            .contactPerson(DEFAULT_CONTACT_PERSON)
            .phone(DEFAULT_PHONE)
            .email(DEFAULT_EMAIL)
            .locationText(DEFAULT_LOCATION_TEXT)
            .address(DEFAULT_ADDRESS)
            .groomName(DEFAULT_GROOM_NAME)
            .groomFatherName(DEFAULT_GROOM_FATHER_NAME)
            .groomMotherName(DEFAULT_GROOM_MOTHER_NAME)
            .groomAddress(DEFAULT_GROOM_ADDRESS)
            .brideName(DEFAULT_BRIDE_NAME)
            .brideFatherName(DEFAULT_BRIDE_FATHER_NAME)
            .brideMotherName(DEFAULT_BRIDE_MOTHER_NAME)
            .brideAddress(DEFAULT_BRIDE_ADDRESS)
            .amount(DEFAULT_AMOUNT)
            .depositPaid(DEFAULT_DEPOSIT_PAID)
            .balanceDue(DEFAULT_BALANCE_DUE)
            .paymentStatus(DEFAULT_PAYMENT_STATUS)
            .receiptNo(DEFAULT_RECEIPT_NO)
            .sourceChannel(DEFAULT_SOURCE_CHANNEL)
            .specialInstructions(DEFAULT_SPECIAL_INSTRUCTIONS)
            .internalNotes(DEFAULT_INTERNAL_NOTES)
            .confirmationText(DEFAULT_CONFIRMATION_TEXT)
            .extraData(DEFAULT_EXTRA_DATA)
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
    public static AnandKarajBooking createUpdatedEntity() {
        return new AnandKarajBooking()
            .referenceNo(UPDATED_REFERENCE_NO)
            .externalRefNo(UPDATED_EXTERNAL_REF_NO)
            .title(UPDATED_TITLE)
            .anandKarajDate(UPDATED_ANAND_KARAJ_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .durationMinutes(UPDATED_DURATION_MINUTES)
            .status(UPDATED_STATUS)
            .contactPerson(UPDATED_CONTACT_PERSON)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .locationText(UPDATED_LOCATION_TEXT)
            .address(UPDATED_ADDRESS)
            .groomName(UPDATED_GROOM_NAME)
            .groomFatherName(UPDATED_GROOM_FATHER_NAME)
            .groomMotherName(UPDATED_GROOM_MOTHER_NAME)
            .groomAddress(UPDATED_GROOM_ADDRESS)
            .brideName(UPDATED_BRIDE_NAME)
            .brideFatherName(UPDATED_BRIDE_FATHER_NAME)
            .brideMotherName(UPDATED_BRIDE_MOTHER_NAME)
            .brideAddress(UPDATED_BRIDE_ADDRESS)
            .amount(UPDATED_AMOUNT)
            .depositPaid(UPDATED_DEPOSIT_PAID)
            .balanceDue(UPDATED_BALANCE_DUE)
            .paymentStatus(UPDATED_PAYMENT_STATUS)
            .receiptNo(UPDATED_RECEIPT_NO)
            .sourceChannel(UPDATED_SOURCE_CHANNEL)
            .specialInstructions(UPDATED_SPECIAL_INSTRUCTIONS)
            .internalNotes(UPDATED_INTERNAL_NOTES)
            .confirmationText(UPDATED_CONFIRMATION_TEXT)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);
    }

    @BeforeEach
    void initTest() {
        anandKarajBooking = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedAnandKarajBooking != null) {
            anandKarajBookingRepository.delete(insertedAnandKarajBooking);
            insertedAnandKarajBooking = null;
        }
    }

    @Test
    @Transactional
    void createAnandKarajBooking() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);
        var returnedAnandKarajBookingDTO = om.readValue(
            restAnandKarajBookingMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            AnandKarajBookingDTO.class
        );

        // Validate the AnandKarajBooking in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedAnandKarajBooking = anandKarajBookingMapper.toEntity(returnedAnandKarajBookingDTO);
        assertAnandKarajBookingUpdatableFieldsEquals(returnedAnandKarajBooking, getPersistedAnandKarajBooking(returnedAnandKarajBooking));

        insertedAnandKarajBooking = returnedAnandKarajBooking;
    }

    @Test
    @Transactional
    void createAnandKarajBookingWithExistingId() throws Exception {
        // Create the AnandKarajBooking with an existing ID
        anandKarajBooking.setId(1L);
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkReferenceNoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setReferenceNo(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkTitleIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setTitle(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAnandKarajDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setAnandKarajDate(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStartTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setStartTime(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEndTimeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setEndTime(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setStatus(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkGroomNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setGroomName(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkBrideNameIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        anandKarajBooking.setBrideName(null);

        // Create the AnandKarajBooking, which fails.
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookings() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList
        restAnandKarajBookingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(anandKarajBooking.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].externalRefNo").value(hasItem(DEFAULT_EXTERNAL_REF_NO)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].anandKarajDate").value(hasItem(DEFAULT_ANAND_KARAJ_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].durationMinutes").value(hasItem(DEFAULT_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].contactPerson").value(hasItem(DEFAULT_CONTACT_PERSON)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].groomName").value(hasItem(DEFAULT_GROOM_NAME)))
            .andExpect(jsonPath("$.[*].groomFatherName").value(hasItem(DEFAULT_GROOM_FATHER_NAME)))
            .andExpect(jsonPath("$.[*].groomMotherName").value(hasItem(DEFAULT_GROOM_MOTHER_NAME)))
            .andExpect(jsonPath("$.[*].groomAddress").value(hasItem(DEFAULT_GROOM_ADDRESS)))
            .andExpect(jsonPath("$.[*].brideName").value(hasItem(DEFAULT_BRIDE_NAME)))
            .andExpect(jsonPath("$.[*].brideFatherName").value(hasItem(DEFAULT_BRIDE_FATHER_NAME)))
            .andExpect(jsonPath("$.[*].brideMotherName").value(hasItem(DEFAULT_BRIDE_MOTHER_NAME)))
            .andExpect(jsonPath("$.[*].brideAddress").value(hasItem(DEFAULT_BRIDE_ADDRESS)))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].depositPaid").value(hasItem(sameNumber(DEFAULT_DEPOSIT_PAID))))
            .andExpect(jsonPath("$.[*].balanceDue").value(hasItem(sameNumber(DEFAULT_BALANCE_DUE))))
            .andExpect(jsonPath("$.[*].paymentStatus").value(hasItem(DEFAULT_PAYMENT_STATUS)))
            .andExpect(jsonPath("$.[*].receiptNo").value(hasItem(DEFAULT_RECEIPT_NO)))
            .andExpect(jsonPath("$.[*].sourceChannel").value(hasItem(DEFAULT_SOURCE_CHANNEL)))
            .andExpect(jsonPath("$.[*].specialInstructions").value(hasItem(DEFAULT_SPECIAL_INSTRUCTIONS)))
            .andExpect(jsonPath("$.[*].internalNotes").value(hasItem(DEFAULT_INTERNAL_NOTES)))
            .andExpect(jsonPath("$.[*].confirmationText").value(hasItem(DEFAULT_CONFIRMATION_TEXT)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].archived").value(hasItem(DEFAULT_ARCHIVED)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAnandKarajBookingsWithEagerRelationshipsIsEnabled() throws Exception {
        when(anandKarajBookingServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAnandKarajBookingMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(anandKarajBookingServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllAnandKarajBookingsWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(anandKarajBookingServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restAnandKarajBookingMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(anandKarajBookingRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getAnandKarajBooking() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get the anandKarajBooking
        restAnandKarajBookingMockMvc
            .perform(get(ENTITY_API_URL_ID, anandKarajBooking.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(anandKarajBooking.getId().intValue()))
            .andExpect(jsonPath("$.referenceNo").value(DEFAULT_REFERENCE_NO))
            .andExpect(jsonPath("$.externalRefNo").value(DEFAULT_EXTERNAL_REF_NO))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE))
            .andExpect(jsonPath("$.anandKarajDate").value(DEFAULT_ANAND_KARAJ_DATE.toString()))
            .andExpect(jsonPath("$.startTime").value(sameInstant(DEFAULT_START_TIME)))
            .andExpect(jsonPath("$.endTime").value(sameInstant(DEFAULT_END_TIME)))
            .andExpect(jsonPath("$.durationMinutes").value(DEFAULT_DURATION_MINUTES))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.contactPerson").value(DEFAULT_CONTACT_PERSON))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.email").value(DEFAULT_EMAIL))
            .andExpect(jsonPath("$.locationText").value(DEFAULT_LOCATION_TEXT))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.groomName").value(DEFAULT_GROOM_NAME))
            .andExpect(jsonPath("$.groomFatherName").value(DEFAULT_GROOM_FATHER_NAME))
            .andExpect(jsonPath("$.groomMotherName").value(DEFAULT_GROOM_MOTHER_NAME))
            .andExpect(jsonPath("$.groomAddress").value(DEFAULT_GROOM_ADDRESS))
            .andExpect(jsonPath("$.brideName").value(DEFAULT_BRIDE_NAME))
            .andExpect(jsonPath("$.brideFatherName").value(DEFAULT_BRIDE_FATHER_NAME))
            .andExpect(jsonPath("$.brideMotherName").value(DEFAULT_BRIDE_MOTHER_NAME))
            .andExpect(jsonPath("$.brideAddress").value(DEFAULT_BRIDE_ADDRESS))
            .andExpect(jsonPath("$.amount").value(sameNumber(DEFAULT_AMOUNT)))
            .andExpect(jsonPath("$.depositPaid").value(sameNumber(DEFAULT_DEPOSIT_PAID)))
            .andExpect(jsonPath("$.balanceDue").value(sameNumber(DEFAULT_BALANCE_DUE)))
            .andExpect(jsonPath("$.paymentStatus").value(DEFAULT_PAYMENT_STATUS))
            .andExpect(jsonPath("$.receiptNo").value(DEFAULT_RECEIPT_NO))
            .andExpect(jsonPath("$.sourceChannel").value(DEFAULT_SOURCE_CHANNEL))
            .andExpect(jsonPath("$.specialInstructions").value(DEFAULT_SPECIAL_INSTRUCTIONS))
            .andExpect(jsonPath("$.internalNotes").value(DEFAULT_INTERNAL_NOTES))
            .andExpect(jsonPath("$.confirmationText").value(DEFAULT_CONFIRMATION_TEXT))
            .andExpect(jsonPath("$.extraData").value(DEFAULT_EXTRA_DATA))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY))
            .andExpect(jsonPath("$.lastModifiedDate").value(DEFAULT_LAST_MODIFIED_DATE.toString()))
            .andExpect(jsonPath("$.lastModifiedBy").value(DEFAULT_LAST_MODIFIED_BY))
            .andExpect(jsonPath("$.archived").value(DEFAULT_ARCHIVED));
    }

    @Test
    @Transactional
    void getAnandKarajBookingsByIdFiltering() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        Long id = anandKarajBooking.getId();

        defaultAnandKarajBookingFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultAnandKarajBookingFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultAnandKarajBookingFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReferenceNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where referenceNo equals to
        defaultAnandKarajBookingFiltering("referenceNo.equals=" + DEFAULT_REFERENCE_NO, "referenceNo.equals=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReferenceNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where referenceNo in
        defaultAnandKarajBookingFiltering(
            "referenceNo.in=" + DEFAULT_REFERENCE_NO + "," + UPDATED_REFERENCE_NO,
            "referenceNo.in=" + UPDATED_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReferenceNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where referenceNo is not null
        defaultAnandKarajBookingFiltering("referenceNo.specified=true", "referenceNo.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReferenceNoContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where referenceNo contains
        defaultAnandKarajBookingFiltering("referenceNo.contains=" + DEFAULT_REFERENCE_NO, "referenceNo.contains=" + UPDATED_REFERENCE_NO);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReferenceNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where referenceNo does not contain
        defaultAnandKarajBookingFiltering(
            "referenceNo.doesNotContain=" + UPDATED_REFERENCE_NO,
            "referenceNo.doesNotContain=" + DEFAULT_REFERENCE_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByExternalRefNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where externalRefNo equals to
        defaultAnandKarajBookingFiltering(
            "externalRefNo.equals=" + DEFAULT_EXTERNAL_REF_NO,
            "externalRefNo.equals=" + UPDATED_EXTERNAL_REF_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByExternalRefNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where externalRefNo in
        defaultAnandKarajBookingFiltering(
            "externalRefNo.in=" + DEFAULT_EXTERNAL_REF_NO + "," + UPDATED_EXTERNAL_REF_NO,
            "externalRefNo.in=" + UPDATED_EXTERNAL_REF_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByExternalRefNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where externalRefNo is not null
        defaultAnandKarajBookingFiltering("externalRefNo.specified=true", "externalRefNo.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByExternalRefNoContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where externalRefNo contains
        defaultAnandKarajBookingFiltering(
            "externalRefNo.contains=" + DEFAULT_EXTERNAL_REF_NO,
            "externalRefNo.contains=" + UPDATED_EXTERNAL_REF_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByExternalRefNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where externalRefNo does not contain
        defaultAnandKarajBookingFiltering(
            "externalRefNo.doesNotContain=" + UPDATED_EXTERNAL_REF_NO,
            "externalRefNo.doesNotContain=" + DEFAULT_EXTERNAL_REF_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByTitleIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where title equals to
        defaultAnandKarajBookingFiltering("title.equals=" + DEFAULT_TITLE, "title.equals=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByTitleIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where title in
        defaultAnandKarajBookingFiltering("title.in=" + DEFAULT_TITLE + "," + UPDATED_TITLE, "title.in=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByTitleIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where title is not null
        defaultAnandKarajBookingFiltering("title.specified=true", "title.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByTitleContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where title contains
        defaultAnandKarajBookingFiltering("title.contains=" + DEFAULT_TITLE, "title.contains=" + UPDATED_TITLE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByTitleNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where title does not contain
        defaultAnandKarajBookingFiltering("title.doesNotContain=" + UPDATED_TITLE, "title.doesNotContain=" + DEFAULT_TITLE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate equals to
        defaultAnandKarajBookingFiltering(
            "anandKarajDate.equals=" + DEFAULT_ANAND_KARAJ_DATE,
            "anandKarajDate.equals=" + UPDATED_ANAND_KARAJ_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate in
        defaultAnandKarajBookingFiltering(
            "anandKarajDate.in=" + DEFAULT_ANAND_KARAJ_DATE + "," + UPDATED_ANAND_KARAJ_DATE,
            "anandKarajDate.in=" + UPDATED_ANAND_KARAJ_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate is not null
        defaultAnandKarajBookingFiltering("anandKarajDate.specified=true", "anandKarajDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate is greater than or equal to
        defaultAnandKarajBookingFiltering(
            "anandKarajDate.greaterThanOrEqual=" + DEFAULT_ANAND_KARAJ_DATE,
            "anandKarajDate.greaterThanOrEqual=" + UPDATED_ANAND_KARAJ_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate is less than or equal to
        defaultAnandKarajBookingFiltering(
            "anandKarajDate.lessThanOrEqual=" + DEFAULT_ANAND_KARAJ_DATE,
            "anandKarajDate.lessThanOrEqual=" + SMALLER_ANAND_KARAJ_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate is less than
        defaultAnandKarajBookingFiltering(
            "anandKarajDate.lessThan=" + UPDATED_ANAND_KARAJ_DATE,
            "anandKarajDate.lessThan=" + DEFAULT_ANAND_KARAJ_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAnandKarajDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where anandKarajDate is greater than
        defaultAnandKarajBookingFiltering(
            "anandKarajDate.greaterThan=" + SMALLER_ANAND_KARAJ_DATE,
            "anandKarajDate.greaterThan=" + DEFAULT_ANAND_KARAJ_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime equals to
        defaultAnandKarajBookingFiltering("startTime.equals=" + DEFAULT_START_TIME, "startTime.equals=" + UPDATED_START_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime in
        defaultAnandKarajBookingFiltering(
            "startTime.in=" + DEFAULT_START_TIME + "," + UPDATED_START_TIME,
            "startTime.in=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime is not null
        defaultAnandKarajBookingFiltering("startTime.specified=true", "startTime.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime is greater than or equal to
        defaultAnandKarajBookingFiltering(
            "startTime.greaterThanOrEqual=" + DEFAULT_START_TIME,
            "startTime.greaterThanOrEqual=" + UPDATED_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime is less than or equal to
        defaultAnandKarajBookingFiltering(
            "startTime.lessThanOrEqual=" + DEFAULT_START_TIME,
            "startTime.lessThanOrEqual=" + SMALLER_START_TIME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime is less than
        defaultAnandKarajBookingFiltering("startTime.lessThan=" + UPDATED_START_TIME, "startTime.lessThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStartTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where startTime is greater than
        defaultAnandKarajBookingFiltering("startTime.greaterThan=" + SMALLER_START_TIME, "startTime.greaterThan=" + DEFAULT_START_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime equals to
        defaultAnandKarajBookingFiltering("endTime.equals=" + DEFAULT_END_TIME, "endTime.equals=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime in
        defaultAnandKarajBookingFiltering("endTime.in=" + DEFAULT_END_TIME + "," + UPDATED_END_TIME, "endTime.in=" + UPDATED_END_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime is not null
        defaultAnandKarajBookingFiltering("endTime.specified=true", "endTime.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime is greater than or equal to
        defaultAnandKarajBookingFiltering(
            "endTime.greaterThanOrEqual=" + DEFAULT_END_TIME,
            "endTime.greaterThanOrEqual=" + UPDATED_END_TIME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime is less than or equal to
        defaultAnandKarajBookingFiltering("endTime.lessThanOrEqual=" + DEFAULT_END_TIME, "endTime.lessThanOrEqual=" + SMALLER_END_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime is less than
        defaultAnandKarajBookingFiltering("endTime.lessThan=" + UPDATED_END_TIME, "endTime.lessThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEndTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where endTime is greater than
        defaultAnandKarajBookingFiltering("endTime.greaterThan=" + SMALLER_END_TIME, "endTime.greaterThan=" + DEFAULT_END_TIME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes equals to
        defaultAnandKarajBookingFiltering(
            "durationMinutes.equals=" + DEFAULT_DURATION_MINUTES,
            "durationMinutes.equals=" + UPDATED_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes in
        defaultAnandKarajBookingFiltering(
            "durationMinutes.in=" + DEFAULT_DURATION_MINUTES + "," + UPDATED_DURATION_MINUTES,
            "durationMinutes.in=" + UPDATED_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes is not null
        defaultAnandKarajBookingFiltering("durationMinutes.specified=true", "durationMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes is greater than or equal to
        defaultAnandKarajBookingFiltering(
            "durationMinutes.greaterThanOrEqual=" + DEFAULT_DURATION_MINUTES,
            "durationMinutes.greaterThanOrEqual=" + UPDATED_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes is less than or equal to
        defaultAnandKarajBookingFiltering(
            "durationMinutes.lessThanOrEqual=" + DEFAULT_DURATION_MINUTES,
            "durationMinutes.lessThanOrEqual=" + SMALLER_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes is less than
        defaultAnandKarajBookingFiltering(
            "durationMinutes.lessThan=" + UPDATED_DURATION_MINUTES,
            "durationMinutes.lessThan=" + DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDurationMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where durationMinutes is greater than
        defaultAnandKarajBookingFiltering(
            "durationMinutes.greaterThan=" + SMALLER_DURATION_MINUTES,
            "durationMinutes.greaterThan=" + DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where status equals to
        defaultAnandKarajBookingFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where status in
        defaultAnandKarajBookingFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where status is not null
        defaultAnandKarajBookingFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByContactPersonIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where contactPerson equals to
        defaultAnandKarajBookingFiltering(
            "contactPerson.equals=" + DEFAULT_CONTACT_PERSON,
            "contactPerson.equals=" + UPDATED_CONTACT_PERSON
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByContactPersonIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where contactPerson in
        defaultAnandKarajBookingFiltering(
            "contactPerson.in=" + DEFAULT_CONTACT_PERSON + "," + UPDATED_CONTACT_PERSON,
            "contactPerson.in=" + UPDATED_CONTACT_PERSON
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByContactPersonIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where contactPerson is not null
        defaultAnandKarajBookingFiltering("contactPerson.specified=true", "contactPerson.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByContactPersonContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where contactPerson contains
        defaultAnandKarajBookingFiltering(
            "contactPerson.contains=" + DEFAULT_CONTACT_PERSON,
            "contactPerson.contains=" + UPDATED_CONTACT_PERSON
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByContactPersonNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where contactPerson does not contain
        defaultAnandKarajBookingFiltering(
            "contactPerson.doesNotContain=" + UPDATED_CONTACT_PERSON,
            "contactPerson.doesNotContain=" + DEFAULT_CONTACT_PERSON
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where phone equals to
        defaultAnandKarajBookingFiltering("phone.equals=" + DEFAULT_PHONE, "phone.equals=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where phone in
        defaultAnandKarajBookingFiltering("phone.in=" + DEFAULT_PHONE + "," + UPDATED_PHONE, "phone.in=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where phone is not null
        defaultAnandKarajBookingFiltering("phone.specified=true", "phone.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where phone contains
        defaultAnandKarajBookingFiltering("phone.contains=" + DEFAULT_PHONE, "phone.contains=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where phone does not contain
        defaultAnandKarajBookingFiltering("phone.doesNotContain=" + UPDATED_PHONE, "phone.doesNotContain=" + DEFAULT_PHONE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where email equals to
        defaultAnandKarajBookingFiltering("email.equals=" + DEFAULT_EMAIL, "email.equals=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where email in
        defaultAnandKarajBookingFiltering("email.in=" + DEFAULT_EMAIL + "," + UPDATED_EMAIL, "email.in=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where email is not null
        defaultAnandKarajBookingFiltering("email.specified=true", "email.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where email contains
        defaultAnandKarajBookingFiltering("email.contains=" + DEFAULT_EMAIL, "email.contains=" + UPDATED_EMAIL);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where email does not contain
        defaultAnandKarajBookingFiltering("email.doesNotContain=" + UPDATED_EMAIL, "email.doesNotContain=" + DEFAULT_EMAIL);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLocationTextIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where locationText equals to
        defaultAnandKarajBookingFiltering("locationText.equals=" + DEFAULT_LOCATION_TEXT, "locationText.equals=" + UPDATED_LOCATION_TEXT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLocationTextIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where locationText in
        defaultAnandKarajBookingFiltering(
            "locationText.in=" + DEFAULT_LOCATION_TEXT + "," + UPDATED_LOCATION_TEXT,
            "locationText.in=" + UPDATED_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLocationTextIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where locationText is not null
        defaultAnandKarajBookingFiltering("locationText.specified=true", "locationText.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLocationTextContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where locationText contains
        defaultAnandKarajBookingFiltering(
            "locationText.contains=" + DEFAULT_LOCATION_TEXT,
            "locationText.contains=" + UPDATED_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLocationTextNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where locationText does not contain
        defaultAnandKarajBookingFiltering(
            "locationText.doesNotContain=" + UPDATED_LOCATION_TEXT,
            "locationText.doesNotContain=" + DEFAULT_LOCATION_TEXT
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomName equals to
        defaultAnandKarajBookingFiltering("groomName.equals=" + DEFAULT_GROOM_NAME, "groomName.equals=" + UPDATED_GROOM_NAME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomName in
        defaultAnandKarajBookingFiltering(
            "groomName.in=" + DEFAULT_GROOM_NAME + "," + UPDATED_GROOM_NAME,
            "groomName.in=" + UPDATED_GROOM_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomName is not null
        defaultAnandKarajBookingFiltering("groomName.specified=true", "groomName.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomName contains
        defaultAnandKarajBookingFiltering("groomName.contains=" + DEFAULT_GROOM_NAME, "groomName.contains=" + UPDATED_GROOM_NAME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomName does not contain
        defaultAnandKarajBookingFiltering(
            "groomName.doesNotContain=" + UPDATED_GROOM_NAME,
            "groomName.doesNotContain=" + DEFAULT_GROOM_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomFatherNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomFatherName equals to
        defaultAnandKarajBookingFiltering(
            "groomFatherName.equals=" + DEFAULT_GROOM_FATHER_NAME,
            "groomFatherName.equals=" + UPDATED_GROOM_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomFatherNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomFatherName in
        defaultAnandKarajBookingFiltering(
            "groomFatherName.in=" + DEFAULT_GROOM_FATHER_NAME + "," + UPDATED_GROOM_FATHER_NAME,
            "groomFatherName.in=" + UPDATED_GROOM_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomFatherNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomFatherName is not null
        defaultAnandKarajBookingFiltering("groomFatherName.specified=true", "groomFatherName.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomFatherNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomFatherName contains
        defaultAnandKarajBookingFiltering(
            "groomFatherName.contains=" + DEFAULT_GROOM_FATHER_NAME,
            "groomFatherName.contains=" + UPDATED_GROOM_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomFatherNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomFatherName does not contain
        defaultAnandKarajBookingFiltering(
            "groomFatherName.doesNotContain=" + UPDATED_GROOM_FATHER_NAME,
            "groomFatherName.doesNotContain=" + DEFAULT_GROOM_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomMotherNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomMotherName equals to
        defaultAnandKarajBookingFiltering(
            "groomMotherName.equals=" + DEFAULT_GROOM_MOTHER_NAME,
            "groomMotherName.equals=" + UPDATED_GROOM_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomMotherNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomMotherName in
        defaultAnandKarajBookingFiltering(
            "groomMotherName.in=" + DEFAULT_GROOM_MOTHER_NAME + "," + UPDATED_GROOM_MOTHER_NAME,
            "groomMotherName.in=" + UPDATED_GROOM_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomMotherNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomMotherName is not null
        defaultAnandKarajBookingFiltering("groomMotherName.specified=true", "groomMotherName.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomMotherNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomMotherName contains
        defaultAnandKarajBookingFiltering(
            "groomMotherName.contains=" + DEFAULT_GROOM_MOTHER_NAME,
            "groomMotherName.contains=" + UPDATED_GROOM_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByGroomMotherNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where groomMotherName does not contain
        defaultAnandKarajBookingFiltering(
            "groomMotherName.doesNotContain=" + UPDATED_GROOM_MOTHER_NAME,
            "groomMotherName.doesNotContain=" + DEFAULT_GROOM_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideName equals to
        defaultAnandKarajBookingFiltering("brideName.equals=" + DEFAULT_BRIDE_NAME, "brideName.equals=" + UPDATED_BRIDE_NAME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideName in
        defaultAnandKarajBookingFiltering(
            "brideName.in=" + DEFAULT_BRIDE_NAME + "," + UPDATED_BRIDE_NAME,
            "brideName.in=" + UPDATED_BRIDE_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideName is not null
        defaultAnandKarajBookingFiltering("brideName.specified=true", "brideName.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideName contains
        defaultAnandKarajBookingFiltering("brideName.contains=" + DEFAULT_BRIDE_NAME, "brideName.contains=" + UPDATED_BRIDE_NAME);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideName does not contain
        defaultAnandKarajBookingFiltering(
            "brideName.doesNotContain=" + UPDATED_BRIDE_NAME,
            "brideName.doesNotContain=" + DEFAULT_BRIDE_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideFatherNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideFatherName equals to
        defaultAnandKarajBookingFiltering(
            "brideFatherName.equals=" + DEFAULT_BRIDE_FATHER_NAME,
            "brideFatherName.equals=" + UPDATED_BRIDE_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideFatherNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideFatherName in
        defaultAnandKarajBookingFiltering(
            "brideFatherName.in=" + DEFAULT_BRIDE_FATHER_NAME + "," + UPDATED_BRIDE_FATHER_NAME,
            "brideFatherName.in=" + UPDATED_BRIDE_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideFatherNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideFatherName is not null
        defaultAnandKarajBookingFiltering("brideFatherName.specified=true", "brideFatherName.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideFatherNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideFatherName contains
        defaultAnandKarajBookingFiltering(
            "brideFatherName.contains=" + DEFAULT_BRIDE_FATHER_NAME,
            "brideFatherName.contains=" + UPDATED_BRIDE_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideFatherNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideFatherName does not contain
        defaultAnandKarajBookingFiltering(
            "brideFatherName.doesNotContain=" + UPDATED_BRIDE_FATHER_NAME,
            "brideFatherName.doesNotContain=" + DEFAULT_BRIDE_FATHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideMotherNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideMotherName equals to
        defaultAnandKarajBookingFiltering(
            "brideMotherName.equals=" + DEFAULT_BRIDE_MOTHER_NAME,
            "brideMotherName.equals=" + UPDATED_BRIDE_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideMotherNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideMotherName in
        defaultAnandKarajBookingFiltering(
            "brideMotherName.in=" + DEFAULT_BRIDE_MOTHER_NAME + "," + UPDATED_BRIDE_MOTHER_NAME,
            "brideMotherName.in=" + UPDATED_BRIDE_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideMotherNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideMotherName is not null
        defaultAnandKarajBookingFiltering("brideMotherName.specified=true", "brideMotherName.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideMotherNameContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideMotherName contains
        defaultAnandKarajBookingFiltering(
            "brideMotherName.contains=" + DEFAULT_BRIDE_MOTHER_NAME,
            "brideMotherName.contains=" + UPDATED_BRIDE_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBrideMotherNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where brideMotherName does not contain
        defaultAnandKarajBookingFiltering(
            "brideMotherName.doesNotContain=" + UPDATED_BRIDE_MOTHER_NAME,
            "brideMotherName.doesNotContain=" + DEFAULT_BRIDE_MOTHER_NAME
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount equals to
        defaultAnandKarajBookingFiltering("amount.equals=" + DEFAULT_AMOUNT, "amount.equals=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount in
        defaultAnandKarajBookingFiltering("amount.in=" + DEFAULT_AMOUNT + "," + UPDATED_AMOUNT, "amount.in=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount is not null
        defaultAnandKarajBookingFiltering("amount.specified=true", "amount.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount is greater than or equal to
        defaultAnandKarajBookingFiltering("amount.greaterThanOrEqual=" + DEFAULT_AMOUNT, "amount.greaterThanOrEqual=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount is less than or equal to
        defaultAnandKarajBookingFiltering("amount.lessThanOrEqual=" + DEFAULT_AMOUNT, "amount.lessThanOrEqual=" + SMALLER_AMOUNT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount is less than
        defaultAnandKarajBookingFiltering("amount.lessThan=" + UPDATED_AMOUNT, "amount.lessThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where amount is greater than
        defaultAnandKarajBookingFiltering("amount.greaterThan=" + SMALLER_AMOUNT, "amount.greaterThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid equals to
        defaultAnandKarajBookingFiltering("depositPaid.equals=" + DEFAULT_DEPOSIT_PAID, "depositPaid.equals=" + UPDATED_DEPOSIT_PAID);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid in
        defaultAnandKarajBookingFiltering(
            "depositPaid.in=" + DEFAULT_DEPOSIT_PAID + "," + UPDATED_DEPOSIT_PAID,
            "depositPaid.in=" + UPDATED_DEPOSIT_PAID
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid is not null
        defaultAnandKarajBookingFiltering("depositPaid.specified=true", "depositPaid.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid is greater than or equal to
        defaultAnandKarajBookingFiltering(
            "depositPaid.greaterThanOrEqual=" + DEFAULT_DEPOSIT_PAID,
            "depositPaid.greaterThanOrEqual=" + UPDATED_DEPOSIT_PAID
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid is less than or equal to
        defaultAnandKarajBookingFiltering(
            "depositPaid.lessThanOrEqual=" + DEFAULT_DEPOSIT_PAID,
            "depositPaid.lessThanOrEqual=" + SMALLER_DEPOSIT_PAID
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid is less than
        defaultAnandKarajBookingFiltering("depositPaid.lessThan=" + UPDATED_DEPOSIT_PAID, "depositPaid.lessThan=" + DEFAULT_DEPOSIT_PAID);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByDepositPaidIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where depositPaid is greater than
        defaultAnandKarajBookingFiltering(
            "depositPaid.greaterThan=" + SMALLER_DEPOSIT_PAID,
            "depositPaid.greaterThan=" + DEFAULT_DEPOSIT_PAID
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue equals to
        defaultAnandKarajBookingFiltering("balanceDue.equals=" + DEFAULT_BALANCE_DUE, "balanceDue.equals=" + UPDATED_BALANCE_DUE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue in
        defaultAnandKarajBookingFiltering(
            "balanceDue.in=" + DEFAULT_BALANCE_DUE + "," + UPDATED_BALANCE_DUE,
            "balanceDue.in=" + UPDATED_BALANCE_DUE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue is not null
        defaultAnandKarajBookingFiltering("balanceDue.specified=true", "balanceDue.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue is greater than or equal to
        defaultAnandKarajBookingFiltering(
            "balanceDue.greaterThanOrEqual=" + DEFAULT_BALANCE_DUE,
            "balanceDue.greaterThanOrEqual=" + UPDATED_BALANCE_DUE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue is less than or equal to
        defaultAnandKarajBookingFiltering(
            "balanceDue.lessThanOrEqual=" + DEFAULT_BALANCE_DUE,
            "balanceDue.lessThanOrEqual=" + SMALLER_BALANCE_DUE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue is less than
        defaultAnandKarajBookingFiltering("balanceDue.lessThan=" + UPDATED_BALANCE_DUE, "balanceDue.lessThan=" + DEFAULT_BALANCE_DUE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByBalanceDueIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where balanceDue is greater than
        defaultAnandKarajBookingFiltering("balanceDue.greaterThan=" + SMALLER_BALANCE_DUE, "balanceDue.greaterThan=" + DEFAULT_BALANCE_DUE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPaymentStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where paymentStatus equals to
        defaultAnandKarajBookingFiltering(
            "paymentStatus.equals=" + DEFAULT_PAYMENT_STATUS,
            "paymentStatus.equals=" + UPDATED_PAYMENT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPaymentStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where paymentStatus in
        defaultAnandKarajBookingFiltering(
            "paymentStatus.in=" + DEFAULT_PAYMENT_STATUS + "," + UPDATED_PAYMENT_STATUS,
            "paymentStatus.in=" + UPDATED_PAYMENT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPaymentStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where paymentStatus is not null
        defaultAnandKarajBookingFiltering("paymentStatus.specified=true", "paymentStatus.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPaymentStatusContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where paymentStatus contains
        defaultAnandKarajBookingFiltering(
            "paymentStatus.contains=" + DEFAULT_PAYMENT_STATUS,
            "paymentStatus.contains=" + UPDATED_PAYMENT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByPaymentStatusNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where paymentStatus does not contain
        defaultAnandKarajBookingFiltering(
            "paymentStatus.doesNotContain=" + UPDATED_PAYMENT_STATUS,
            "paymentStatus.doesNotContain=" + DEFAULT_PAYMENT_STATUS
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReceiptNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where receiptNo equals to
        defaultAnandKarajBookingFiltering("receiptNo.equals=" + DEFAULT_RECEIPT_NO, "receiptNo.equals=" + UPDATED_RECEIPT_NO);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReceiptNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where receiptNo in
        defaultAnandKarajBookingFiltering(
            "receiptNo.in=" + DEFAULT_RECEIPT_NO + "," + UPDATED_RECEIPT_NO,
            "receiptNo.in=" + UPDATED_RECEIPT_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReceiptNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where receiptNo is not null
        defaultAnandKarajBookingFiltering("receiptNo.specified=true", "receiptNo.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReceiptNoContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where receiptNo contains
        defaultAnandKarajBookingFiltering("receiptNo.contains=" + DEFAULT_RECEIPT_NO, "receiptNo.contains=" + UPDATED_RECEIPT_NO);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByReceiptNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where receiptNo does not contain
        defaultAnandKarajBookingFiltering(
            "receiptNo.doesNotContain=" + UPDATED_RECEIPT_NO,
            "receiptNo.doesNotContain=" + DEFAULT_RECEIPT_NO
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsBySourceChannelIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where sourceChannel equals to
        defaultAnandKarajBookingFiltering(
            "sourceChannel.equals=" + DEFAULT_SOURCE_CHANNEL,
            "sourceChannel.equals=" + UPDATED_SOURCE_CHANNEL
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsBySourceChannelIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where sourceChannel in
        defaultAnandKarajBookingFiltering(
            "sourceChannel.in=" + DEFAULT_SOURCE_CHANNEL + "," + UPDATED_SOURCE_CHANNEL,
            "sourceChannel.in=" + UPDATED_SOURCE_CHANNEL
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsBySourceChannelIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where sourceChannel is not null
        defaultAnandKarajBookingFiltering("sourceChannel.specified=true", "sourceChannel.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsBySourceChannelContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where sourceChannel contains
        defaultAnandKarajBookingFiltering(
            "sourceChannel.contains=" + DEFAULT_SOURCE_CHANNEL,
            "sourceChannel.contains=" + UPDATED_SOURCE_CHANNEL
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsBySourceChannelNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where sourceChannel does not contain
        defaultAnandKarajBookingFiltering(
            "sourceChannel.doesNotContain=" + UPDATED_SOURCE_CHANNEL,
            "sourceChannel.doesNotContain=" + DEFAULT_SOURCE_CHANNEL
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdDate equals to
        defaultAnandKarajBookingFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdDate in
        defaultAnandKarajBookingFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdDate is not null
        defaultAnandKarajBookingFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdBy equals to
        defaultAnandKarajBookingFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdBy in
        defaultAnandKarajBookingFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdBy is not null
        defaultAnandKarajBookingFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdBy contains
        defaultAnandKarajBookingFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where createdBy does not contain
        defaultAnandKarajBookingFiltering(
            "createdBy.doesNotContain=" + UPDATED_CREATED_BY,
            "createdBy.doesNotContain=" + DEFAULT_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedDate equals to
        defaultAnandKarajBookingFiltering(
            "lastModifiedDate.equals=" + DEFAULT_LAST_MODIFIED_DATE,
            "lastModifiedDate.equals=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedDate in
        defaultAnandKarajBookingFiltering(
            "lastModifiedDate.in=" + DEFAULT_LAST_MODIFIED_DATE + "," + UPDATED_LAST_MODIFIED_DATE,
            "lastModifiedDate.in=" + UPDATED_LAST_MODIFIED_DATE
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedDate is not null
        defaultAnandKarajBookingFiltering("lastModifiedDate.specified=true", "lastModifiedDate.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedBy equals to
        defaultAnandKarajBookingFiltering(
            "lastModifiedBy.equals=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.equals=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedBy in
        defaultAnandKarajBookingFiltering(
            "lastModifiedBy.in=" + DEFAULT_LAST_MODIFIED_BY + "," + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.in=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedBy is not null
        defaultAnandKarajBookingFiltering("lastModifiedBy.specified=true", "lastModifiedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedByContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedBy contains
        defaultAnandKarajBookingFiltering(
            "lastModifiedBy.contains=" + DEFAULT_LAST_MODIFIED_BY,
            "lastModifiedBy.contains=" + UPDATED_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLastModifiedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where lastModifiedBy does not contain
        defaultAnandKarajBookingFiltering(
            "lastModifiedBy.doesNotContain=" + UPDATED_LAST_MODIFIED_BY,
            "lastModifiedBy.doesNotContain=" + DEFAULT_LAST_MODIFIED_BY
        );
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByArchivedIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where archived equals to
        defaultAnandKarajBookingFiltering("archived.equals=" + DEFAULT_ARCHIVED, "archived.equals=" + UPDATED_ARCHIVED);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByArchivedIsInShouldWork() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where archived in
        defaultAnandKarajBookingFiltering("archived.in=" + DEFAULT_ARCHIVED + "," + UPDATED_ARCHIVED, "archived.in=" + UPDATED_ARCHIVED);
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByArchivedIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        // Get all the anandKarajBookingList where archived is not null
        defaultAnandKarajBookingFiltering("archived.specified=true", "archived.specified=false");
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByLocationIsEqualToSomething() throws Exception {
        Location location;
        if (TestUtil.findAll(em, Location.class).isEmpty()) {
            anandKarajBookingRepository.saveAndFlush(anandKarajBooking);
            location = LocationResourceIT.createEntity();
        } else {
            location = TestUtil.findAll(em, Location.class).get(0);
        }
        em.persist(location);
        em.flush();
        anandKarajBooking.setLocation(location);
        anandKarajBookingRepository.saveAndFlush(anandKarajBooking);
        Long locationId = location.getId();
        // Get all the anandKarajBookingList where location equals to locationId
        defaultAnandKarajBookingShouldBeFound("locationId.equals=" + locationId);

        // Get all the anandKarajBookingList where location equals to (locationId + 1)
        defaultAnandKarajBookingShouldNotBeFound("locationId.equals=" + (locationId + 1));
    }

    @Test
    @Transactional
    void getAllAnandKarajBookingsByAssignedGranthiIsEqualToSomething() throws Exception {
        GranthiSingh assignedGranthi;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            anandKarajBookingRepository.saveAndFlush(anandKarajBooking);
            assignedGranthi = GranthiSinghResourceIT.createEntity();
        } else {
            assignedGranthi = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        em.persist(assignedGranthi);
        em.flush();
        anandKarajBooking.setAssignedGranthi(assignedGranthi);
        anandKarajBookingRepository.saveAndFlush(anandKarajBooking);
        Long assignedGranthiId = assignedGranthi.getId();
        // Get all the anandKarajBookingList where assignedGranthi equals to assignedGranthiId
        defaultAnandKarajBookingShouldBeFound("assignedGranthiId.equals=" + assignedGranthiId);

        // Get all the anandKarajBookingList where assignedGranthi equals to (assignedGranthiId + 1)
        defaultAnandKarajBookingShouldNotBeFound("assignedGranthiId.equals=" + (assignedGranthiId + 1));
    }

    private void defaultAnandKarajBookingFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultAnandKarajBookingShouldBeFound(shouldBeFound);
        defaultAnandKarajBookingShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultAnandKarajBookingShouldBeFound(String filter) throws Exception {
        restAnandKarajBookingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(anandKarajBooking.getId().intValue())))
            .andExpect(jsonPath("$.[*].referenceNo").value(hasItem(DEFAULT_REFERENCE_NO)))
            .andExpect(jsonPath("$.[*].externalRefNo").value(hasItem(DEFAULT_EXTERNAL_REF_NO)))
            .andExpect(jsonPath("$.[*].title").value(hasItem(DEFAULT_TITLE)))
            .andExpect(jsonPath("$.[*].anandKarajDate").value(hasItem(DEFAULT_ANAND_KARAJ_DATE.toString())))
            .andExpect(jsonPath("$.[*].startTime").value(hasItem(sameInstant(DEFAULT_START_TIME))))
            .andExpect(jsonPath("$.[*].endTime").value(hasItem(sameInstant(DEFAULT_END_TIME))))
            .andExpect(jsonPath("$.[*].durationMinutes").value(hasItem(DEFAULT_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].contactPerson").value(hasItem(DEFAULT_CONTACT_PERSON)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].email").value(hasItem(DEFAULT_EMAIL)))
            .andExpect(jsonPath("$.[*].locationText").value(hasItem(DEFAULT_LOCATION_TEXT)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].groomName").value(hasItem(DEFAULT_GROOM_NAME)))
            .andExpect(jsonPath("$.[*].groomFatherName").value(hasItem(DEFAULT_GROOM_FATHER_NAME)))
            .andExpect(jsonPath("$.[*].groomMotherName").value(hasItem(DEFAULT_GROOM_MOTHER_NAME)))
            .andExpect(jsonPath("$.[*].groomAddress").value(hasItem(DEFAULT_GROOM_ADDRESS)))
            .andExpect(jsonPath("$.[*].brideName").value(hasItem(DEFAULT_BRIDE_NAME)))
            .andExpect(jsonPath("$.[*].brideFatherName").value(hasItem(DEFAULT_BRIDE_FATHER_NAME)))
            .andExpect(jsonPath("$.[*].brideMotherName").value(hasItem(DEFAULT_BRIDE_MOTHER_NAME)))
            .andExpect(jsonPath("$.[*].brideAddress").value(hasItem(DEFAULT_BRIDE_ADDRESS)))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].depositPaid").value(hasItem(sameNumber(DEFAULT_DEPOSIT_PAID))))
            .andExpect(jsonPath("$.[*].balanceDue").value(hasItem(sameNumber(DEFAULT_BALANCE_DUE))))
            .andExpect(jsonPath("$.[*].paymentStatus").value(hasItem(DEFAULT_PAYMENT_STATUS)))
            .andExpect(jsonPath("$.[*].receiptNo").value(hasItem(DEFAULT_RECEIPT_NO)))
            .andExpect(jsonPath("$.[*].sourceChannel").value(hasItem(DEFAULT_SOURCE_CHANNEL)))
            .andExpect(jsonPath("$.[*].specialInstructions").value(hasItem(DEFAULT_SPECIAL_INSTRUCTIONS)))
            .andExpect(jsonPath("$.[*].internalNotes").value(hasItem(DEFAULT_INTERNAL_NOTES)))
            .andExpect(jsonPath("$.[*].confirmationText").value(hasItem(DEFAULT_CONFIRMATION_TEXT)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)))
            .andExpect(jsonPath("$.[*].lastModifiedDate").value(hasItem(DEFAULT_LAST_MODIFIED_DATE.toString())))
            .andExpect(jsonPath("$.[*].lastModifiedBy").value(hasItem(DEFAULT_LAST_MODIFIED_BY)))
            .andExpect(jsonPath("$.[*].archived").value(hasItem(DEFAULT_ARCHIVED)));

        // Check, that the count call also returns 1
        restAnandKarajBookingMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultAnandKarajBookingShouldNotBeFound(String filter) throws Exception {
        restAnandKarajBookingMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restAnandKarajBookingMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingAnandKarajBooking() throws Exception {
        // Get the anandKarajBooking
        restAnandKarajBookingMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingAnandKarajBooking() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the anandKarajBooking
        AnandKarajBooking updatedAnandKarajBooking = anandKarajBookingRepository.findById(anandKarajBooking.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedAnandKarajBooking are not directly saved in db
        em.detach(updatedAnandKarajBooking);
        updatedAnandKarajBooking
            .referenceNo(UPDATED_REFERENCE_NO)
            .externalRefNo(UPDATED_EXTERNAL_REF_NO)
            .title(UPDATED_TITLE)
            .anandKarajDate(UPDATED_ANAND_KARAJ_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .durationMinutes(UPDATED_DURATION_MINUTES)
            .status(UPDATED_STATUS)
            .contactPerson(UPDATED_CONTACT_PERSON)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .locationText(UPDATED_LOCATION_TEXT)
            .address(UPDATED_ADDRESS)
            .groomName(UPDATED_GROOM_NAME)
            .groomFatherName(UPDATED_GROOM_FATHER_NAME)
            .groomMotherName(UPDATED_GROOM_MOTHER_NAME)
            .groomAddress(UPDATED_GROOM_ADDRESS)
            .brideName(UPDATED_BRIDE_NAME)
            .brideFatherName(UPDATED_BRIDE_FATHER_NAME)
            .brideMotherName(UPDATED_BRIDE_MOTHER_NAME)
            .brideAddress(UPDATED_BRIDE_ADDRESS)
            .amount(UPDATED_AMOUNT)
            .depositPaid(UPDATED_DEPOSIT_PAID)
            .balanceDue(UPDATED_BALANCE_DUE)
            .paymentStatus(UPDATED_PAYMENT_STATUS)
            .receiptNo(UPDATED_RECEIPT_NO)
            .sourceChannel(UPDATED_SOURCE_CHANNEL)
            .specialInstructions(UPDATED_SPECIAL_INSTRUCTIONS)
            .internalNotes(UPDATED_INTERNAL_NOTES)
            .confirmationText(UPDATED_CONFIRMATION_TEXT)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(updatedAnandKarajBooking);

        restAnandKarajBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, anandKarajBookingDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(anandKarajBookingDTO))
            )
            .andExpect(status().isOk());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedAnandKarajBookingToMatchAllProperties(updatedAnandKarajBooking);
    }

    @Test
    @Transactional
    void putNonExistingAnandKarajBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        anandKarajBooking.setId(longCount.incrementAndGet());

        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAnandKarajBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, anandKarajBookingDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(anandKarajBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchAnandKarajBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        anandKarajBooking.setId(longCount.incrementAndGet());

        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnandKarajBookingMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(anandKarajBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamAnandKarajBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        anandKarajBooking.setId(longCount.incrementAndGet());

        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnandKarajBookingMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateAnandKarajBookingWithPatch() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the anandKarajBooking using partial update
        AnandKarajBooking partialUpdatedAnandKarajBooking = new AnandKarajBooking();
        partialUpdatedAnandKarajBooking.setId(anandKarajBooking.getId());

        partialUpdatedAnandKarajBooking
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .locationText(UPDATED_LOCATION_TEXT)
            .groomName(UPDATED_GROOM_NAME)
            .groomFatherName(UPDATED_GROOM_FATHER_NAME)
            .groomAddress(UPDATED_GROOM_ADDRESS)
            .brideName(UPDATED_BRIDE_NAME)
            .brideMotherName(UPDATED_BRIDE_MOTHER_NAME)
            .brideAddress(UPDATED_BRIDE_ADDRESS)
            .specialInstructions(UPDATED_SPECIAL_INSTRUCTIONS)
            .internalNotes(UPDATED_INTERNAL_NOTES)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .archived(UPDATED_ARCHIVED);

        restAnandKarajBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAnandKarajBooking.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAnandKarajBooking))
            )
            .andExpect(status().isOk());

        // Validate the AnandKarajBooking in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAnandKarajBookingUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedAnandKarajBooking, anandKarajBooking),
            getPersistedAnandKarajBooking(anandKarajBooking)
        );
    }

    @Test
    @Transactional
    void fullUpdateAnandKarajBookingWithPatch() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the anandKarajBooking using partial update
        AnandKarajBooking partialUpdatedAnandKarajBooking = new AnandKarajBooking();
        partialUpdatedAnandKarajBooking.setId(anandKarajBooking.getId());

        partialUpdatedAnandKarajBooking
            .referenceNo(UPDATED_REFERENCE_NO)
            .externalRefNo(UPDATED_EXTERNAL_REF_NO)
            .title(UPDATED_TITLE)
            .anandKarajDate(UPDATED_ANAND_KARAJ_DATE)
            .startTime(UPDATED_START_TIME)
            .endTime(UPDATED_END_TIME)
            .durationMinutes(UPDATED_DURATION_MINUTES)
            .status(UPDATED_STATUS)
            .contactPerson(UPDATED_CONTACT_PERSON)
            .phone(UPDATED_PHONE)
            .email(UPDATED_EMAIL)
            .locationText(UPDATED_LOCATION_TEXT)
            .address(UPDATED_ADDRESS)
            .groomName(UPDATED_GROOM_NAME)
            .groomFatherName(UPDATED_GROOM_FATHER_NAME)
            .groomMotherName(UPDATED_GROOM_MOTHER_NAME)
            .groomAddress(UPDATED_GROOM_ADDRESS)
            .brideName(UPDATED_BRIDE_NAME)
            .brideFatherName(UPDATED_BRIDE_FATHER_NAME)
            .brideMotherName(UPDATED_BRIDE_MOTHER_NAME)
            .brideAddress(UPDATED_BRIDE_ADDRESS)
            .amount(UPDATED_AMOUNT)
            .depositPaid(UPDATED_DEPOSIT_PAID)
            .balanceDue(UPDATED_BALANCE_DUE)
            .paymentStatus(UPDATED_PAYMENT_STATUS)
            .receiptNo(UPDATED_RECEIPT_NO)
            .sourceChannel(UPDATED_SOURCE_CHANNEL)
            .specialInstructions(UPDATED_SPECIAL_INSTRUCTIONS)
            .internalNotes(UPDATED_INTERNAL_NOTES)
            .confirmationText(UPDATED_CONFIRMATION_TEXT)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY)
            .lastModifiedDate(UPDATED_LAST_MODIFIED_DATE)
            .lastModifiedBy(UPDATED_LAST_MODIFIED_BY)
            .archived(UPDATED_ARCHIVED);

        restAnandKarajBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedAnandKarajBooking.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedAnandKarajBooking))
            )
            .andExpect(status().isOk());

        // Validate the AnandKarajBooking in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertAnandKarajBookingUpdatableFieldsEquals(
            partialUpdatedAnandKarajBooking,
            getPersistedAnandKarajBooking(partialUpdatedAnandKarajBooking)
        );
    }

    @Test
    @Transactional
    void patchNonExistingAnandKarajBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        anandKarajBooking.setId(longCount.incrementAndGet());

        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restAnandKarajBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, anandKarajBookingDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(anandKarajBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchAnandKarajBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        anandKarajBooking.setId(longCount.incrementAndGet());

        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnandKarajBookingMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(anandKarajBookingDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamAnandKarajBooking() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        anandKarajBooking.setId(longCount.incrementAndGet());

        // Create the AnandKarajBooking
        AnandKarajBookingDTO anandKarajBookingDTO = anandKarajBookingMapper.toDto(anandKarajBooking);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restAnandKarajBookingMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(anandKarajBookingDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the AnandKarajBooking in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteAnandKarajBooking() throws Exception {
        // Initialize the database
        insertedAnandKarajBooking = anandKarajBookingRepository.saveAndFlush(anandKarajBooking);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the anandKarajBooking
        restAnandKarajBookingMockMvc
            .perform(delete(ENTITY_API_URL_ID, anandKarajBooking.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return anandKarajBookingRepository.count();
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

    protected AnandKarajBooking getPersistedAnandKarajBooking(AnandKarajBooking anandKarajBooking) {
        return anandKarajBookingRepository.findById(anandKarajBooking.getId()).orElseThrow();
    }

    protected void assertPersistedAnandKarajBookingToMatchAllProperties(AnandKarajBooking expectedAnandKarajBooking) {
        assertAnandKarajBookingAllPropertiesEquals(expectedAnandKarajBooking, getPersistedAnandKarajBooking(expectedAnandKarajBooking));
    }

    protected void assertPersistedAnandKarajBookingToMatchUpdatableProperties(AnandKarajBooking expectedAnandKarajBooking) {
        assertAnandKarajBookingAllUpdatablePropertiesEquals(
            expectedAnandKarajBooking,
            getPersistedAnandKarajBooking(expectedAnandKarajBooking)
        );
    }
}
