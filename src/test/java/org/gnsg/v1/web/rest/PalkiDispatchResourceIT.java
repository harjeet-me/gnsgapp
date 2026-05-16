package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.PalkiDispatchAsserts.*;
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
import org.gnsg.v1.domain.Booking;
import org.gnsg.v1.domain.PalkiDispatch;
import org.gnsg.v1.domain.enumeration.PalkiDispatchStatus;
import org.gnsg.v1.repository.PalkiDispatchRepository;
import org.gnsg.v1.service.PalkiDispatchService;
import org.gnsg.v1.service.dto.PalkiDispatchDTO;
import org.gnsg.v1.service.mapper.PalkiDispatchMapper;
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
 * Integration tests for the {@link PalkiDispatchResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PalkiDispatchResourceIT {

    private static final String DEFAULT_DISPATCH_NO = "AAAAAAAAAA";
    private static final String UPDATED_DISPATCH_NO = "BBBBBBBBBB";

    private static final LocalDate DEFAULT_DISPATCH_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_DISPATCH_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_DISPATCH_DATE = LocalDate.ofEpochDay(-1L);

    private static final ZonedDateTime DEFAULT_PICKUP_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_PICKUP_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_PICKUP_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final ZonedDateTime DEFAULT_RETURN_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(0L), ZoneOffset.UTC);
    private static final ZonedDateTime UPDATED_RETURN_TIME = ZonedDateTime.now(ZoneId.systemDefault()).withNano(0);
    private static final ZonedDateTime SMALLER_RETURN_TIME = ZonedDateTime.ofInstant(Instant.ofEpochMilli(-1L), ZoneOffset.UTC);

    private static final PalkiDispatchStatus DEFAULT_STATUS = PalkiDispatchStatus.REQUESTED;
    private static final PalkiDispatchStatus UPDATED_STATUS = PalkiDispatchStatus.APPROVED;

    private static final String DEFAULT_REQUESTER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_REQUESTER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_ADDRESS = "AAAAAAAAAA";
    private static final String UPDATED_ADDRESS = "BBBBBBBBBB";

    private static final String DEFAULT_TRANSPORT_TYPE = "AAAAAAAAAA";
    private static final String UPDATED_TRANSPORT_TYPE = "BBBBBBBBBB";

    private static final String DEFAULT_VEHICLE_NO = "AAAAAAAAAA";
    private static final String UPDATED_VEHICLE_NO = "BBBBBBBBBB";

    private static final String DEFAULT_DRIVER_NAME = "AAAAAAAAAA";
    private static final String UPDATED_DRIVER_NAME = "BBBBBBBBBB";

    private static final String DEFAULT_DRIVER_PHONE = "AAAAAAAAAA";
    private static final String UPDATED_DRIVER_PHONE = "BBBBBBBBBB";

    private static final String DEFAULT_DISPATCHED_BY = "AAAAAAAAAA";
    private static final String UPDATED_DISPATCHED_BY = "BBBBBBBBBB";

    private static final String DEFAULT_RECEIVED_BY = "AAAAAAAAAA";
    private static final String UPDATED_RECEIVED_BY = "BBBBBBBBBB";

    private static final String DEFAULT_RETURNED_RECEIVED_BY = "AAAAAAAAAA";
    private static final String UPDATED_RETURNED_RECEIVED_BY = "BBBBBBBBBB";

    private static final Integer DEFAULT_RUMALE_COUNT = 0;
    private static final Integer UPDATED_RUMALE_COUNT = 1;
    private static final Integer SMALLER_RUMALE_COUNT = 0 - 1;

    private static final String DEFAULT_PALKI_ITEMS = "AAAAAAAAAA";
    private static final String UPDATED_PALKI_ITEMS = "BBBBBBBBBB";

    private static final String DEFAULT_DISPATCH_CONDITION = "AAAAAAAAAA";
    private static final String UPDATED_DISPATCH_CONDITION = "BBBBBBBBBB";

    private static final String DEFAULT_RETURN_CONDITION = "AAAAAAAAAA";
    private static final String UPDATED_RETURN_CONDITION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_SECURITY_DEPOSIT = new BigDecimal(0);
    private static final BigDecimal UPDATED_SECURITY_DEPOSIT = new BigDecimal(1);
    private static final BigDecimal SMALLER_SECURITY_DEPOSIT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_DAMAGE_CHARGE = new BigDecimal(0);
    private static final BigDecimal UPDATED_DAMAGE_CHARGE = new BigDecimal(1);
    private static final BigDecimal SMALLER_DAMAGE_CHARGE = new BigDecimal(0 - 1);

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String DEFAULT_EXTRA_DATA = "AAAAAAAAAA";
    private static final String UPDATED_EXTRA_DATA = "BBBBBBBBBB";

    private static final Instant DEFAULT_CREATED_DATE = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_CREATED_DATE = Instant.now().truncatedTo(ChronoUnit.MILLIS);

    private static final String DEFAULT_CREATED_BY = "AAAAAAAAAA";
    private static final String UPDATED_CREATED_BY = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/palki-dispatches";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PalkiDispatchRepository palkiDispatchRepository;

    @Mock
    private PalkiDispatchRepository palkiDispatchRepositoryMock;

    @Autowired
    private PalkiDispatchMapper palkiDispatchMapper;

    @Mock
    private PalkiDispatchService palkiDispatchServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPalkiDispatchMockMvc;

    private PalkiDispatch palkiDispatch;

    private PalkiDispatch insertedPalkiDispatch;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PalkiDispatch createEntity() {
        return new PalkiDispatch()
            .dispatchNo(DEFAULT_DISPATCH_NO)
            .dispatchDate(DEFAULT_DISPATCH_DATE)
            .pickupTime(DEFAULT_PICKUP_TIME)
            .returnTime(DEFAULT_RETURN_TIME)
            .status(DEFAULT_STATUS)
            .requesterName(DEFAULT_REQUESTER_NAME)
            .phone(DEFAULT_PHONE)
            .address(DEFAULT_ADDRESS)
            .transportType(DEFAULT_TRANSPORT_TYPE)
            .vehicleNo(DEFAULT_VEHICLE_NO)
            .driverName(DEFAULT_DRIVER_NAME)
            .driverPhone(DEFAULT_DRIVER_PHONE)
            .dispatchedBy(DEFAULT_DISPATCHED_BY)
            .receivedBy(DEFAULT_RECEIVED_BY)
            .returnedReceivedBy(DEFAULT_RETURNED_RECEIVED_BY)
            .rumaleCount(DEFAULT_RUMALE_COUNT)
            .palkiItems(DEFAULT_PALKI_ITEMS)
            .dispatchCondition(DEFAULT_DISPATCH_CONDITION)
            .returnCondition(DEFAULT_RETURN_CONDITION)
            .securityDeposit(DEFAULT_SECURITY_DEPOSIT)
            .damageCharge(DEFAULT_DAMAGE_CHARGE)
            .notes(DEFAULT_NOTES)
            .extraData(DEFAULT_EXTRA_DATA)
            .createdDate(DEFAULT_CREATED_DATE)
            .createdBy(DEFAULT_CREATED_BY);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PalkiDispatch createUpdatedEntity() {
        return new PalkiDispatch()
            .dispatchNo(UPDATED_DISPATCH_NO)
            .dispatchDate(UPDATED_DISPATCH_DATE)
            .pickupTime(UPDATED_PICKUP_TIME)
            .returnTime(UPDATED_RETURN_TIME)
            .status(UPDATED_STATUS)
            .requesterName(UPDATED_REQUESTER_NAME)
            .phone(UPDATED_PHONE)
            .address(UPDATED_ADDRESS)
            .transportType(UPDATED_TRANSPORT_TYPE)
            .vehicleNo(UPDATED_VEHICLE_NO)
            .driverName(UPDATED_DRIVER_NAME)
            .driverPhone(UPDATED_DRIVER_PHONE)
            .dispatchedBy(UPDATED_DISPATCHED_BY)
            .receivedBy(UPDATED_RECEIVED_BY)
            .returnedReceivedBy(UPDATED_RETURNED_RECEIVED_BY)
            .rumaleCount(UPDATED_RUMALE_COUNT)
            .palkiItems(UPDATED_PALKI_ITEMS)
            .dispatchCondition(UPDATED_DISPATCH_CONDITION)
            .returnCondition(UPDATED_RETURN_CONDITION)
            .securityDeposit(UPDATED_SECURITY_DEPOSIT)
            .damageCharge(UPDATED_DAMAGE_CHARGE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
    }

    @BeforeEach
    void initTest() {
        palkiDispatch = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedPalkiDispatch != null) {
            palkiDispatchRepository.delete(insertedPalkiDispatch);
            insertedPalkiDispatch = null;
        }
    }

    @Test
    @Transactional
    void createPalkiDispatch() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);
        var returnedPalkiDispatchDTO = om.readValue(
            restPalkiDispatchMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(palkiDispatchDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PalkiDispatchDTO.class
        );

        // Validate the PalkiDispatch in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPalkiDispatch = palkiDispatchMapper.toEntity(returnedPalkiDispatchDTO);
        assertPalkiDispatchUpdatableFieldsEquals(returnedPalkiDispatch, getPersistedPalkiDispatch(returnedPalkiDispatch));

        insertedPalkiDispatch = returnedPalkiDispatch;
    }

    @Test
    @Transactional
    void createPalkiDispatchWithExistingId() throws Exception {
        // Create the PalkiDispatch with an existing ID
        palkiDispatch.setId(1L);
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPalkiDispatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(palkiDispatchDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkDispatchNoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        palkiDispatch.setDispatchNo(null);

        // Create the PalkiDispatch, which fails.
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        restPalkiDispatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(palkiDispatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkDispatchDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        palkiDispatch.setDispatchDate(null);

        // Create the PalkiDispatch, which fails.
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        restPalkiDispatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(palkiDispatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkStatusIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        palkiDispatch.setStatus(null);

        // Create the PalkiDispatch, which fails.
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        restPalkiDispatchMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(palkiDispatchDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPalkiDispatches() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList
        restPalkiDispatchMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(palkiDispatch.getId().intValue())))
            .andExpect(jsonPath("$.[*].dispatchNo").value(hasItem(DEFAULT_DISPATCH_NO)))
            .andExpect(jsonPath("$.[*].dispatchDate").value(hasItem(DEFAULT_DISPATCH_DATE.toString())))
            .andExpect(jsonPath("$.[*].pickupTime").value(hasItem(sameInstant(DEFAULT_PICKUP_TIME))))
            .andExpect(jsonPath("$.[*].returnTime").value(hasItem(sameInstant(DEFAULT_RETURN_TIME))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].requesterName").value(hasItem(DEFAULT_REQUESTER_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].transportType").value(hasItem(DEFAULT_TRANSPORT_TYPE)))
            .andExpect(jsonPath("$.[*].vehicleNo").value(hasItem(DEFAULT_VEHICLE_NO)))
            .andExpect(jsonPath("$.[*].driverName").value(hasItem(DEFAULT_DRIVER_NAME)))
            .andExpect(jsonPath("$.[*].driverPhone").value(hasItem(DEFAULT_DRIVER_PHONE)))
            .andExpect(jsonPath("$.[*].dispatchedBy").value(hasItem(DEFAULT_DISPATCHED_BY)))
            .andExpect(jsonPath("$.[*].receivedBy").value(hasItem(DEFAULT_RECEIVED_BY)))
            .andExpect(jsonPath("$.[*].returnedReceivedBy").value(hasItem(DEFAULT_RETURNED_RECEIVED_BY)))
            .andExpect(jsonPath("$.[*].rumaleCount").value(hasItem(DEFAULT_RUMALE_COUNT)))
            .andExpect(jsonPath("$.[*].palkiItems").value(hasItem(DEFAULT_PALKI_ITEMS)))
            .andExpect(jsonPath("$.[*].dispatchCondition").value(hasItem(DEFAULT_DISPATCH_CONDITION)))
            .andExpect(jsonPath("$.[*].returnCondition").value(hasItem(DEFAULT_RETURN_CONDITION)))
            .andExpect(jsonPath("$.[*].securityDeposit").value(hasItem(sameNumber(DEFAULT_SECURITY_DEPOSIT))))
            .andExpect(jsonPath("$.[*].damageCharge").value(hasItem(sameNumber(DEFAULT_DAMAGE_CHARGE))))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPalkiDispatchesWithEagerRelationshipsIsEnabled() throws Exception {
        when(palkiDispatchServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPalkiDispatchMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(palkiDispatchServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPalkiDispatchesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(palkiDispatchServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPalkiDispatchMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(palkiDispatchRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPalkiDispatch() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get the palkiDispatch
        restPalkiDispatchMockMvc
            .perform(get(ENTITY_API_URL_ID, palkiDispatch.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(palkiDispatch.getId().intValue()))
            .andExpect(jsonPath("$.dispatchNo").value(DEFAULT_DISPATCH_NO))
            .andExpect(jsonPath("$.dispatchDate").value(DEFAULT_DISPATCH_DATE.toString()))
            .andExpect(jsonPath("$.pickupTime").value(sameInstant(DEFAULT_PICKUP_TIME)))
            .andExpect(jsonPath("$.returnTime").value(sameInstant(DEFAULT_RETURN_TIME)))
            .andExpect(jsonPath("$.status").value(DEFAULT_STATUS.toString()))
            .andExpect(jsonPath("$.requesterName").value(DEFAULT_REQUESTER_NAME))
            .andExpect(jsonPath("$.phone").value(DEFAULT_PHONE))
            .andExpect(jsonPath("$.address").value(DEFAULT_ADDRESS))
            .andExpect(jsonPath("$.transportType").value(DEFAULT_TRANSPORT_TYPE))
            .andExpect(jsonPath("$.vehicleNo").value(DEFAULT_VEHICLE_NO))
            .andExpect(jsonPath("$.driverName").value(DEFAULT_DRIVER_NAME))
            .andExpect(jsonPath("$.driverPhone").value(DEFAULT_DRIVER_PHONE))
            .andExpect(jsonPath("$.dispatchedBy").value(DEFAULT_DISPATCHED_BY))
            .andExpect(jsonPath("$.receivedBy").value(DEFAULT_RECEIVED_BY))
            .andExpect(jsonPath("$.returnedReceivedBy").value(DEFAULT_RETURNED_RECEIVED_BY))
            .andExpect(jsonPath("$.rumaleCount").value(DEFAULT_RUMALE_COUNT))
            .andExpect(jsonPath("$.palkiItems").value(DEFAULT_PALKI_ITEMS))
            .andExpect(jsonPath("$.dispatchCondition").value(DEFAULT_DISPATCH_CONDITION))
            .andExpect(jsonPath("$.returnCondition").value(DEFAULT_RETURN_CONDITION))
            .andExpect(jsonPath("$.securityDeposit").value(sameNumber(DEFAULT_SECURITY_DEPOSIT)))
            .andExpect(jsonPath("$.damageCharge").value(sameNumber(DEFAULT_DAMAGE_CHARGE)))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES))
            .andExpect(jsonPath("$.extraData").value(DEFAULT_EXTRA_DATA))
            .andExpect(jsonPath("$.createdDate").value(DEFAULT_CREATED_DATE.toString()))
            .andExpect(jsonPath("$.createdBy").value(DEFAULT_CREATED_BY));
    }

    @Test
    @Transactional
    void getPalkiDispatchesByIdFiltering() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        Long id = palkiDispatch.getId();

        defaultPalkiDispatchFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPalkiDispatchFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPalkiDispatchFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchNo equals to
        defaultPalkiDispatchFiltering("dispatchNo.equals=" + DEFAULT_DISPATCH_NO, "dispatchNo.equals=" + UPDATED_DISPATCH_NO);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchNo in
        defaultPalkiDispatchFiltering(
            "dispatchNo.in=" + DEFAULT_DISPATCH_NO + "," + UPDATED_DISPATCH_NO,
            "dispatchNo.in=" + UPDATED_DISPATCH_NO
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchNo is not null
        defaultPalkiDispatchFiltering("dispatchNo.specified=true", "dispatchNo.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchNoContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchNo contains
        defaultPalkiDispatchFiltering("dispatchNo.contains=" + DEFAULT_DISPATCH_NO, "dispatchNo.contains=" + UPDATED_DISPATCH_NO);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchNo does not contain
        defaultPalkiDispatchFiltering(
            "dispatchNo.doesNotContain=" + UPDATED_DISPATCH_NO,
            "dispatchNo.doesNotContain=" + DEFAULT_DISPATCH_NO
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate equals to
        defaultPalkiDispatchFiltering("dispatchDate.equals=" + DEFAULT_DISPATCH_DATE, "dispatchDate.equals=" + UPDATED_DISPATCH_DATE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate in
        defaultPalkiDispatchFiltering(
            "dispatchDate.in=" + DEFAULT_DISPATCH_DATE + "," + UPDATED_DISPATCH_DATE,
            "dispatchDate.in=" + UPDATED_DISPATCH_DATE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate is not null
        defaultPalkiDispatchFiltering("dispatchDate.specified=true", "dispatchDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate is greater than or equal to
        defaultPalkiDispatchFiltering(
            "dispatchDate.greaterThanOrEqual=" + DEFAULT_DISPATCH_DATE,
            "dispatchDate.greaterThanOrEqual=" + UPDATED_DISPATCH_DATE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate is less than or equal to
        defaultPalkiDispatchFiltering(
            "dispatchDate.lessThanOrEqual=" + DEFAULT_DISPATCH_DATE,
            "dispatchDate.lessThanOrEqual=" + SMALLER_DISPATCH_DATE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate is less than
        defaultPalkiDispatchFiltering("dispatchDate.lessThan=" + UPDATED_DISPATCH_DATE, "dispatchDate.lessThan=" + DEFAULT_DISPATCH_DATE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchDate is greater than
        defaultPalkiDispatchFiltering(
            "dispatchDate.greaterThan=" + SMALLER_DISPATCH_DATE,
            "dispatchDate.greaterThan=" + DEFAULT_DISPATCH_DATE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime equals to
        defaultPalkiDispatchFiltering("pickupTime.equals=" + DEFAULT_PICKUP_TIME, "pickupTime.equals=" + UPDATED_PICKUP_TIME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime in
        defaultPalkiDispatchFiltering(
            "pickupTime.in=" + DEFAULT_PICKUP_TIME + "," + UPDATED_PICKUP_TIME,
            "pickupTime.in=" + UPDATED_PICKUP_TIME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime is not null
        defaultPalkiDispatchFiltering("pickupTime.specified=true", "pickupTime.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime is greater than or equal to
        defaultPalkiDispatchFiltering(
            "pickupTime.greaterThanOrEqual=" + DEFAULT_PICKUP_TIME,
            "pickupTime.greaterThanOrEqual=" + UPDATED_PICKUP_TIME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime is less than or equal to
        defaultPalkiDispatchFiltering(
            "pickupTime.lessThanOrEqual=" + DEFAULT_PICKUP_TIME,
            "pickupTime.lessThanOrEqual=" + SMALLER_PICKUP_TIME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime is less than
        defaultPalkiDispatchFiltering("pickupTime.lessThan=" + UPDATED_PICKUP_TIME, "pickupTime.lessThan=" + DEFAULT_PICKUP_TIME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPickupTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where pickupTime is greater than
        defaultPalkiDispatchFiltering("pickupTime.greaterThan=" + SMALLER_PICKUP_TIME, "pickupTime.greaterThan=" + DEFAULT_PICKUP_TIME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime equals to
        defaultPalkiDispatchFiltering("returnTime.equals=" + DEFAULT_RETURN_TIME, "returnTime.equals=" + UPDATED_RETURN_TIME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime in
        defaultPalkiDispatchFiltering(
            "returnTime.in=" + DEFAULT_RETURN_TIME + "," + UPDATED_RETURN_TIME,
            "returnTime.in=" + UPDATED_RETURN_TIME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime is not null
        defaultPalkiDispatchFiltering("returnTime.specified=true", "returnTime.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime is greater than or equal to
        defaultPalkiDispatchFiltering(
            "returnTime.greaterThanOrEqual=" + DEFAULT_RETURN_TIME,
            "returnTime.greaterThanOrEqual=" + UPDATED_RETURN_TIME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime is less than or equal to
        defaultPalkiDispatchFiltering(
            "returnTime.lessThanOrEqual=" + DEFAULT_RETURN_TIME,
            "returnTime.lessThanOrEqual=" + SMALLER_RETURN_TIME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime is less than
        defaultPalkiDispatchFiltering("returnTime.lessThan=" + UPDATED_RETURN_TIME, "returnTime.lessThan=" + DEFAULT_RETURN_TIME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnTimeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnTime is greater than
        defaultPalkiDispatchFiltering("returnTime.greaterThan=" + SMALLER_RETURN_TIME, "returnTime.greaterThan=" + DEFAULT_RETURN_TIME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByStatusIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where status equals to
        defaultPalkiDispatchFiltering("status.equals=" + DEFAULT_STATUS, "status.equals=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByStatusIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where status in
        defaultPalkiDispatchFiltering("status.in=" + DEFAULT_STATUS + "," + UPDATED_STATUS, "status.in=" + UPDATED_STATUS);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByStatusIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where status is not null
        defaultPalkiDispatchFiltering("status.specified=true", "status.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRequesterNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where requesterName equals to
        defaultPalkiDispatchFiltering("requesterName.equals=" + DEFAULT_REQUESTER_NAME, "requesterName.equals=" + UPDATED_REQUESTER_NAME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRequesterNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where requesterName in
        defaultPalkiDispatchFiltering(
            "requesterName.in=" + DEFAULT_REQUESTER_NAME + "," + UPDATED_REQUESTER_NAME,
            "requesterName.in=" + UPDATED_REQUESTER_NAME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRequesterNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where requesterName is not null
        defaultPalkiDispatchFiltering("requesterName.specified=true", "requesterName.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRequesterNameContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where requesterName contains
        defaultPalkiDispatchFiltering(
            "requesterName.contains=" + DEFAULT_REQUESTER_NAME,
            "requesterName.contains=" + UPDATED_REQUESTER_NAME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRequesterNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where requesterName does not contain
        defaultPalkiDispatchFiltering(
            "requesterName.doesNotContain=" + UPDATED_REQUESTER_NAME,
            "requesterName.doesNotContain=" + DEFAULT_REQUESTER_NAME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where phone equals to
        defaultPalkiDispatchFiltering("phone.equals=" + DEFAULT_PHONE, "phone.equals=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where phone in
        defaultPalkiDispatchFiltering("phone.in=" + DEFAULT_PHONE + "," + UPDATED_PHONE, "phone.in=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where phone is not null
        defaultPalkiDispatchFiltering("phone.specified=true", "phone.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where phone contains
        defaultPalkiDispatchFiltering("phone.contains=" + DEFAULT_PHONE, "phone.contains=" + UPDATED_PHONE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where phone does not contain
        defaultPalkiDispatchFiltering("phone.doesNotContain=" + UPDATED_PHONE, "phone.doesNotContain=" + DEFAULT_PHONE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByTransportTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where transportType equals to
        defaultPalkiDispatchFiltering("transportType.equals=" + DEFAULT_TRANSPORT_TYPE, "transportType.equals=" + UPDATED_TRANSPORT_TYPE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByTransportTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where transportType in
        defaultPalkiDispatchFiltering(
            "transportType.in=" + DEFAULT_TRANSPORT_TYPE + "," + UPDATED_TRANSPORT_TYPE,
            "transportType.in=" + UPDATED_TRANSPORT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByTransportTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where transportType is not null
        defaultPalkiDispatchFiltering("transportType.specified=true", "transportType.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByTransportTypeContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where transportType contains
        defaultPalkiDispatchFiltering(
            "transportType.contains=" + DEFAULT_TRANSPORT_TYPE,
            "transportType.contains=" + UPDATED_TRANSPORT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByTransportTypeNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where transportType does not contain
        defaultPalkiDispatchFiltering(
            "transportType.doesNotContain=" + UPDATED_TRANSPORT_TYPE,
            "transportType.doesNotContain=" + DEFAULT_TRANSPORT_TYPE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByVehicleNoIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where vehicleNo equals to
        defaultPalkiDispatchFiltering("vehicleNo.equals=" + DEFAULT_VEHICLE_NO, "vehicleNo.equals=" + UPDATED_VEHICLE_NO);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByVehicleNoIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where vehicleNo in
        defaultPalkiDispatchFiltering(
            "vehicleNo.in=" + DEFAULT_VEHICLE_NO + "," + UPDATED_VEHICLE_NO,
            "vehicleNo.in=" + UPDATED_VEHICLE_NO
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByVehicleNoIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where vehicleNo is not null
        defaultPalkiDispatchFiltering("vehicleNo.specified=true", "vehicleNo.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByVehicleNoContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where vehicleNo contains
        defaultPalkiDispatchFiltering("vehicleNo.contains=" + DEFAULT_VEHICLE_NO, "vehicleNo.contains=" + UPDATED_VEHICLE_NO);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByVehicleNoNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where vehicleNo does not contain
        defaultPalkiDispatchFiltering("vehicleNo.doesNotContain=" + UPDATED_VEHICLE_NO, "vehicleNo.doesNotContain=" + DEFAULT_VEHICLE_NO);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverNameIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverName equals to
        defaultPalkiDispatchFiltering("driverName.equals=" + DEFAULT_DRIVER_NAME, "driverName.equals=" + UPDATED_DRIVER_NAME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverNameIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverName in
        defaultPalkiDispatchFiltering(
            "driverName.in=" + DEFAULT_DRIVER_NAME + "," + UPDATED_DRIVER_NAME,
            "driverName.in=" + UPDATED_DRIVER_NAME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverNameIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverName is not null
        defaultPalkiDispatchFiltering("driverName.specified=true", "driverName.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverNameContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverName contains
        defaultPalkiDispatchFiltering("driverName.contains=" + DEFAULT_DRIVER_NAME, "driverName.contains=" + UPDATED_DRIVER_NAME);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverNameNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverName does not contain
        defaultPalkiDispatchFiltering(
            "driverName.doesNotContain=" + UPDATED_DRIVER_NAME,
            "driverName.doesNotContain=" + DEFAULT_DRIVER_NAME
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverPhoneIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverPhone equals to
        defaultPalkiDispatchFiltering("driverPhone.equals=" + DEFAULT_DRIVER_PHONE, "driverPhone.equals=" + UPDATED_DRIVER_PHONE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverPhoneIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverPhone in
        defaultPalkiDispatchFiltering(
            "driverPhone.in=" + DEFAULT_DRIVER_PHONE + "," + UPDATED_DRIVER_PHONE,
            "driverPhone.in=" + UPDATED_DRIVER_PHONE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverPhoneIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverPhone is not null
        defaultPalkiDispatchFiltering("driverPhone.specified=true", "driverPhone.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverPhoneContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverPhone contains
        defaultPalkiDispatchFiltering("driverPhone.contains=" + DEFAULT_DRIVER_PHONE, "driverPhone.contains=" + UPDATED_DRIVER_PHONE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDriverPhoneNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where driverPhone does not contain
        defaultPalkiDispatchFiltering(
            "driverPhone.doesNotContain=" + UPDATED_DRIVER_PHONE,
            "driverPhone.doesNotContain=" + DEFAULT_DRIVER_PHONE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchedBy equals to
        defaultPalkiDispatchFiltering("dispatchedBy.equals=" + DEFAULT_DISPATCHED_BY, "dispatchedBy.equals=" + UPDATED_DISPATCHED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchedBy in
        defaultPalkiDispatchFiltering(
            "dispatchedBy.in=" + DEFAULT_DISPATCHED_BY + "," + UPDATED_DISPATCHED_BY,
            "dispatchedBy.in=" + UPDATED_DISPATCHED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchedBy is not null
        defaultPalkiDispatchFiltering("dispatchedBy.specified=true", "dispatchedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchedBy contains
        defaultPalkiDispatchFiltering("dispatchedBy.contains=" + DEFAULT_DISPATCHED_BY, "dispatchedBy.contains=" + UPDATED_DISPATCHED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDispatchedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where dispatchedBy does not contain
        defaultPalkiDispatchFiltering(
            "dispatchedBy.doesNotContain=" + UPDATED_DISPATCHED_BY,
            "dispatchedBy.doesNotContain=" + DEFAULT_DISPATCHED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReceivedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where receivedBy equals to
        defaultPalkiDispatchFiltering("receivedBy.equals=" + DEFAULT_RECEIVED_BY, "receivedBy.equals=" + UPDATED_RECEIVED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReceivedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where receivedBy in
        defaultPalkiDispatchFiltering(
            "receivedBy.in=" + DEFAULT_RECEIVED_BY + "," + UPDATED_RECEIVED_BY,
            "receivedBy.in=" + UPDATED_RECEIVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReceivedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where receivedBy is not null
        defaultPalkiDispatchFiltering("receivedBy.specified=true", "receivedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReceivedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where receivedBy contains
        defaultPalkiDispatchFiltering("receivedBy.contains=" + DEFAULT_RECEIVED_BY, "receivedBy.contains=" + UPDATED_RECEIVED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReceivedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where receivedBy does not contain
        defaultPalkiDispatchFiltering(
            "receivedBy.doesNotContain=" + UPDATED_RECEIVED_BY,
            "receivedBy.doesNotContain=" + DEFAULT_RECEIVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnedReceivedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnedReceivedBy equals to
        defaultPalkiDispatchFiltering(
            "returnedReceivedBy.equals=" + DEFAULT_RETURNED_RECEIVED_BY,
            "returnedReceivedBy.equals=" + UPDATED_RETURNED_RECEIVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnedReceivedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnedReceivedBy in
        defaultPalkiDispatchFiltering(
            "returnedReceivedBy.in=" + DEFAULT_RETURNED_RECEIVED_BY + "," + UPDATED_RETURNED_RECEIVED_BY,
            "returnedReceivedBy.in=" + UPDATED_RETURNED_RECEIVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnedReceivedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnedReceivedBy is not null
        defaultPalkiDispatchFiltering("returnedReceivedBy.specified=true", "returnedReceivedBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnedReceivedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnedReceivedBy contains
        defaultPalkiDispatchFiltering(
            "returnedReceivedBy.contains=" + DEFAULT_RETURNED_RECEIVED_BY,
            "returnedReceivedBy.contains=" + UPDATED_RETURNED_RECEIVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByReturnedReceivedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where returnedReceivedBy does not contain
        defaultPalkiDispatchFiltering(
            "returnedReceivedBy.doesNotContain=" + UPDATED_RETURNED_RECEIVED_BY,
            "returnedReceivedBy.doesNotContain=" + DEFAULT_RETURNED_RECEIVED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount equals to
        defaultPalkiDispatchFiltering("rumaleCount.equals=" + DEFAULT_RUMALE_COUNT, "rumaleCount.equals=" + UPDATED_RUMALE_COUNT);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount in
        defaultPalkiDispatchFiltering(
            "rumaleCount.in=" + DEFAULT_RUMALE_COUNT + "," + UPDATED_RUMALE_COUNT,
            "rumaleCount.in=" + UPDATED_RUMALE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount is not null
        defaultPalkiDispatchFiltering("rumaleCount.specified=true", "rumaleCount.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount is greater than or equal to
        defaultPalkiDispatchFiltering(
            "rumaleCount.greaterThanOrEqual=" + DEFAULT_RUMALE_COUNT,
            "rumaleCount.greaterThanOrEqual=" + UPDATED_RUMALE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount is less than or equal to
        defaultPalkiDispatchFiltering(
            "rumaleCount.lessThanOrEqual=" + DEFAULT_RUMALE_COUNT,
            "rumaleCount.lessThanOrEqual=" + SMALLER_RUMALE_COUNT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount is less than
        defaultPalkiDispatchFiltering("rumaleCount.lessThan=" + UPDATED_RUMALE_COUNT, "rumaleCount.lessThan=" + DEFAULT_RUMALE_COUNT);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByRumaleCountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where rumaleCount is greater than
        defaultPalkiDispatchFiltering("rumaleCount.greaterThan=" + SMALLER_RUMALE_COUNT, "rumaleCount.greaterThan=" + DEFAULT_RUMALE_COUNT);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit equals to
        defaultPalkiDispatchFiltering(
            "securityDeposit.equals=" + DEFAULT_SECURITY_DEPOSIT,
            "securityDeposit.equals=" + UPDATED_SECURITY_DEPOSIT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit in
        defaultPalkiDispatchFiltering(
            "securityDeposit.in=" + DEFAULT_SECURITY_DEPOSIT + "," + UPDATED_SECURITY_DEPOSIT,
            "securityDeposit.in=" + UPDATED_SECURITY_DEPOSIT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit is not null
        defaultPalkiDispatchFiltering("securityDeposit.specified=true", "securityDeposit.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit is greater than or equal to
        defaultPalkiDispatchFiltering(
            "securityDeposit.greaterThanOrEqual=" + DEFAULT_SECURITY_DEPOSIT,
            "securityDeposit.greaterThanOrEqual=" + UPDATED_SECURITY_DEPOSIT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit is less than or equal to
        defaultPalkiDispatchFiltering(
            "securityDeposit.lessThanOrEqual=" + DEFAULT_SECURITY_DEPOSIT,
            "securityDeposit.lessThanOrEqual=" + SMALLER_SECURITY_DEPOSIT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit is less than
        defaultPalkiDispatchFiltering(
            "securityDeposit.lessThan=" + UPDATED_SECURITY_DEPOSIT,
            "securityDeposit.lessThan=" + DEFAULT_SECURITY_DEPOSIT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesBySecurityDepositIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where securityDeposit is greater than
        defaultPalkiDispatchFiltering(
            "securityDeposit.greaterThan=" + SMALLER_SECURITY_DEPOSIT,
            "securityDeposit.greaterThan=" + DEFAULT_SECURITY_DEPOSIT
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge equals to
        defaultPalkiDispatchFiltering("damageCharge.equals=" + DEFAULT_DAMAGE_CHARGE, "damageCharge.equals=" + UPDATED_DAMAGE_CHARGE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge in
        defaultPalkiDispatchFiltering(
            "damageCharge.in=" + DEFAULT_DAMAGE_CHARGE + "," + UPDATED_DAMAGE_CHARGE,
            "damageCharge.in=" + UPDATED_DAMAGE_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge is not null
        defaultPalkiDispatchFiltering("damageCharge.specified=true", "damageCharge.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge is greater than or equal to
        defaultPalkiDispatchFiltering(
            "damageCharge.greaterThanOrEqual=" + DEFAULT_DAMAGE_CHARGE,
            "damageCharge.greaterThanOrEqual=" + UPDATED_DAMAGE_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge is less than or equal to
        defaultPalkiDispatchFiltering(
            "damageCharge.lessThanOrEqual=" + DEFAULT_DAMAGE_CHARGE,
            "damageCharge.lessThanOrEqual=" + SMALLER_DAMAGE_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge is less than
        defaultPalkiDispatchFiltering("damageCharge.lessThan=" + UPDATED_DAMAGE_CHARGE, "damageCharge.lessThan=" + DEFAULT_DAMAGE_CHARGE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByDamageChargeIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where damageCharge is greater than
        defaultPalkiDispatchFiltering(
            "damageCharge.greaterThan=" + SMALLER_DAMAGE_CHARGE,
            "damageCharge.greaterThan=" + DEFAULT_DAMAGE_CHARGE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdDate equals to
        defaultPalkiDispatchFiltering("createdDate.equals=" + DEFAULT_CREATED_DATE, "createdDate.equals=" + UPDATED_CREATED_DATE);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdDate in
        defaultPalkiDispatchFiltering(
            "createdDate.in=" + DEFAULT_CREATED_DATE + "," + UPDATED_CREATED_DATE,
            "createdDate.in=" + UPDATED_CREATED_DATE
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdDate is not null
        defaultPalkiDispatchFiltering("createdDate.specified=true", "createdDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedByIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdBy equals to
        defaultPalkiDispatchFiltering("createdBy.equals=" + DEFAULT_CREATED_BY, "createdBy.equals=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedByIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdBy in
        defaultPalkiDispatchFiltering(
            "createdBy.in=" + DEFAULT_CREATED_BY + "," + UPDATED_CREATED_BY,
            "createdBy.in=" + UPDATED_CREATED_BY
        );
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedByIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdBy is not null
        defaultPalkiDispatchFiltering("createdBy.specified=true", "createdBy.specified=false");
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedByContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdBy contains
        defaultPalkiDispatchFiltering("createdBy.contains=" + DEFAULT_CREATED_BY, "createdBy.contains=" + UPDATED_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByCreatedByNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        // Get all the palkiDispatchList where createdBy does not contain
        defaultPalkiDispatchFiltering("createdBy.doesNotContain=" + UPDATED_CREATED_BY, "createdBy.doesNotContain=" + DEFAULT_CREATED_BY);
    }

    @Test
    @Transactional
    void getAllPalkiDispatchesByBookingIsEqualToSomething() throws Exception {
        Booking booking;
        if (TestUtil.findAll(em, Booking.class).isEmpty()) {
            palkiDispatchRepository.saveAndFlush(palkiDispatch);
            booking = BookingResourceIT.createEntity();
        } else {
            booking = TestUtil.findAll(em, Booking.class).get(0);
        }
        em.persist(booking);
        em.flush();
        palkiDispatch.setBooking(booking);
        palkiDispatchRepository.saveAndFlush(palkiDispatch);
        Long bookingId = booking.getId();
        // Get all the palkiDispatchList where booking equals to bookingId
        defaultPalkiDispatchShouldBeFound("bookingId.equals=" + bookingId);

        // Get all the palkiDispatchList where booking equals to (bookingId + 1)
        defaultPalkiDispatchShouldNotBeFound("bookingId.equals=" + (bookingId + 1));
    }

    private void defaultPalkiDispatchFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPalkiDispatchShouldBeFound(shouldBeFound);
        defaultPalkiDispatchShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPalkiDispatchShouldBeFound(String filter) throws Exception {
        restPalkiDispatchMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(palkiDispatch.getId().intValue())))
            .andExpect(jsonPath("$.[*].dispatchNo").value(hasItem(DEFAULT_DISPATCH_NO)))
            .andExpect(jsonPath("$.[*].dispatchDate").value(hasItem(DEFAULT_DISPATCH_DATE.toString())))
            .andExpect(jsonPath("$.[*].pickupTime").value(hasItem(sameInstant(DEFAULT_PICKUP_TIME))))
            .andExpect(jsonPath("$.[*].returnTime").value(hasItem(sameInstant(DEFAULT_RETURN_TIME))))
            .andExpect(jsonPath("$.[*].status").value(hasItem(DEFAULT_STATUS.toString())))
            .andExpect(jsonPath("$.[*].requesterName").value(hasItem(DEFAULT_REQUESTER_NAME)))
            .andExpect(jsonPath("$.[*].phone").value(hasItem(DEFAULT_PHONE)))
            .andExpect(jsonPath("$.[*].address").value(hasItem(DEFAULT_ADDRESS)))
            .andExpect(jsonPath("$.[*].transportType").value(hasItem(DEFAULT_TRANSPORT_TYPE)))
            .andExpect(jsonPath("$.[*].vehicleNo").value(hasItem(DEFAULT_VEHICLE_NO)))
            .andExpect(jsonPath("$.[*].driverName").value(hasItem(DEFAULT_DRIVER_NAME)))
            .andExpect(jsonPath("$.[*].driverPhone").value(hasItem(DEFAULT_DRIVER_PHONE)))
            .andExpect(jsonPath("$.[*].dispatchedBy").value(hasItem(DEFAULT_DISPATCHED_BY)))
            .andExpect(jsonPath("$.[*].receivedBy").value(hasItem(DEFAULT_RECEIVED_BY)))
            .andExpect(jsonPath("$.[*].returnedReceivedBy").value(hasItem(DEFAULT_RETURNED_RECEIVED_BY)))
            .andExpect(jsonPath("$.[*].rumaleCount").value(hasItem(DEFAULT_RUMALE_COUNT)))
            .andExpect(jsonPath("$.[*].palkiItems").value(hasItem(DEFAULT_PALKI_ITEMS)))
            .andExpect(jsonPath("$.[*].dispatchCondition").value(hasItem(DEFAULT_DISPATCH_CONDITION)))
            .andExpect(jsonPath("$.[*].returnCondition").value(hasItem(DEFAULT_RETURN_CONDITION)))
            .andExpect(jsonPath("$.[*].securityDeposit").value(hasItem(sameNumber(DEFAULT_SECURITY_DEPOSIT))))
            .andExpect(jsonPath("$.[*].damageCharge").value(hasItem(sameNumber(DEFAULT_DAMAGE_CHARGE))))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)))
            .andExpect(jsonPath("$.[*].extraData").value(hasItem(DEFAULT_EXTRA_DATA)))
            .andExpect(jsonPath("$.[*].createdDate").value(hasItem(DEFAULT_CREATED_DATE.toString())))
            .andExpect(jsonPath("$.[*].createdBy").value(hasItem(DEFAULT_CREATED_BY)));

        // Check, that the count call also returns 1
        restPalkiDispatchMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPalkiDispatchShouldNotBeFound(String filter) throws Exception {
        restPalkiDispatchMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPalkiDispatchMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPalkiDispatch() throws Exception {
        // Get the palkiDispatch
        restPalkiDispatchMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPalkiDispatch() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the palkiDispatch
        PalkiDispatch updatedPalkiDispatch = palkiDispatchRepository.findById(palkiDispatch.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPalkiDispatch are not directly saved in db
        em.detach(updatedPalkiDispatch);
        updatedPalkiDispatch
            .dispatchNo(UPDATED_DISPATCH_NO)
            .dispatchDate(UPDATED_DISPATCH_DATE)
            .pickupTime(UPDATED_PICKUP_TIME)
            .returnTime(UPDATED_RETURN_TIME)
            .status(UPDATED_STATUS)
            .requesterName(UPDATED_REQUESTER_NAME)
            .phone(UPDATED_PHONE)
            .address(UPDATED_ADDRESS)
            .transportType(UPDATED_TRANSPORT_TYPE)
            .vehicleNo(UPDATED_VEHICLE_NO)
            .driverName(UPDATED_DRIVER_NAME)
            .driverPhone(UPDATED_DRIVER_PHONE)
            .dispatchedBy(UPDATED_DISPATCHED_BY)
            .receivedBy(UPDATED_RECEIVED_BY)
            .returnedReceivedBy(UPDATED_RETURNED_RECEIVED_BY)
            .rumaleCount(UPDATED_RUMALE_COUNT)
            .palkiItems(UPDATED_PALKI_ITEMS)
            .dispatchCondition(UPDATED_DISPATCH_CONDITION)
            .returnCondition(UPDATED_RETURN_CONDITION)
            .securityDeposit(UPDATED_SECURITY_DEPOSIT)
            .damageCharge(UPDATED_DAMAGE_CHARGE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(updatedPalkiDispatch);

        restPalkiDispatchMockMvc
            .perform(
                put(ENTITY_API_URL_ID, palkiDispatchDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(palkiDispatchDTO))
            )
            .andExpect(status().isOk());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPalkiDispatchToMatchAllProperties(updatedPalkiDispatch);
    }

    @Test
    @Transactional
    void putNonExistingPalkiDispatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        palkiDispatch.setId(longCount.incrementAndGet());

        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPalkiDispatchMockMvc
            .perform(
                put(ENTITY_API_URL_ID, palkiDispatchDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(palkiDispatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPalkiDispatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        palkiDispatch.setId(longCount.incrementAndGet());

        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPalkiDispatchMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(palkiDispatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPalkiDispatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        palkiDispatch.setId(longCount.incrementAndGet());

        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPalkiDispatchMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(palkiDispatchDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePalkiDispatchWithPatch() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the palkiDispatch using partial update
        PalkiDispatch partialUpdatedPalkiDispatch = new PalkiDispatch();
        partialUpdatedPalkiDispatch.setId(palkiDispatch.getId());

        partialUpdatedPalkiDispatch
            .dispatchNo(UPDATED_DISPATCH_NO)
            .pickupTime(UPDATED_PICKUP_TIME)
            .phone(UPDATED_PHONE)
            .address(UPDATED_ADDRESS)
            .transportType(UPDATED_TRANSPORT_TYPE)
            .vehicleNo(UPDATED_VEHICLE_NO)
            .driverName(UPDATED_DRIVER_NAME)
            .dispatchedBy(UPDATED_DISPATCHED_BY)
            .receivedBy(UPDATED_RECEIVED_BY)
            .rumaleCount(UPDATED_RUMALE_COUNT)
            .notes(UPDATED_NOTES)
            .createdDate(UPDATED_CREATED_DATE);

        restPalkiDispatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPalkiDispatch.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPalkiDispatch))
            )
            .andExpect(status().isOk());

        // Validate the PalkiDispatch in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPalkiDispatchUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPalkiDispatch, palkiDispatch),
            getPersistedPalkiDispatch(palkiDispatch)
        );
    }

    @Test
    @Transactional
    void fullUpdatePalkiDispatchWithPatch() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the palkiDispatch using partial update
        PalkiDispatch partialUpdatedPalkiDispatch = new PalkiDispatch();
        partialUpdatedPalkiDispatch.setId(palkiDispatch.getId());

        partialUpdatedPalkiDispatch
            .dispatchNo(UPDATED_DISPATCH_NO)
            .dispatchDate(UPDATED_DISPATCH_DATE)
            .pickupTime(UPDATED_PICKUP_TIME)
            .returnTime(UPDATED_RETURN_TIME)
            .status(UPDATED_STATUS)
            .requesterName(UPDATED_REQUESTER_NAME)
            .phone(UPDATED_PHONE)
            .address(UPDATED_ADDRESS)
            .transportType(UPDATED_TRANSPORT_TYPE)
            .vehicleNo(UPDATED_VEHICLE_NO)
            .driverName(UPDATED_DRIVER_NAME)
            .driverPhone(UPDATED_DRIVER_PHONE)
            .dispatchedBy(UPDATED_DISPATCHED_BY)
            .receivedBy(UPDATED_RECEIVED_BY)
            .returnedReceivedBy(UPDATED_RETURNED_RECEIVED_BY)
            .rumaleCount(UPDATED_RUMALE_COUNT)
            .palkiItems(UPDATED_PALKI_ITEMS)
            .dispatchCondition(UPDATED_DISPATCH_CONDITION)
            .returnCondition(UPDATED_RETURN_CONDITION)
            .securityDeposit(UPDATED_SECURITY_DEPOSIT)
            .damageCharge(UPDATED_DAMAGE_CHARGE)
            .notes(UPDATED_NOTES)
            .extraData(UPDATED_EXTRA_DATA)
            .createdDate(UPDATED_CREATED_DATE)
            .createdBy(UPDATED_CREATED_BY);

        restPalkiDispatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPalkiDispatch.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPalkiDispatch))
            )
            .andExpect(status().isOk());

        // Validate the PalkiDispatch in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPalkiDispatchUpdatableFieldsEquals(partialUpdatedPalkiDispatch, getPersistedPalkiDispatch(partialUpdatedPalkiDispatch));
    }

    @Test
    @Transactional
    void patchNonExistingPalkiDispatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        palkiDispatch.setId(longCount.incrementAndGet());

        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPalkiDispatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, palkiDispatchDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(palkiDispatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPalkiDispatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        palkiDispatch.setId(longCount.incrementAndGet());

        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPalkiDispatchMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(palkiDispatchDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPalkiDispatch() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        palkiDispatch.setId(longCount.incrementAndGet());

        // Create the PalkiDispatch
        PalkiDispatchDTO palkiDispatchDTO = palkiDispatchMapper.toDto(palkiDispatch);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPalkiDispatchMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(palkiDispatchDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PalkiDispatch in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePalkiDispatch() throws Exception {
        // Initialize the database
        insertedPalkiDispatch = palkiDispatchRepository.saveAndFlush(palkiDispatch);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the palkiDispatch
        restPalkiDispatchMockMvc
            .perform(delete(ENTITY_API_URL_ID, palkiDispatch.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return palkiDispatchRepository.count();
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

    protected PalkiDispatch getPersistedPalkiDispatch(PalkiDispatch palkiDispatch) {
        return palkiDispatchRepository.findById(palkiDispatch.getId()).orElseThrow();
    }

    protected void assertPersistedPalkiDispatchToMatchAllProperties(PalkiDispatch expectedPalkiDispatch) {
        assertPalkiDispatchAllPropertiesEquals(expectedPalkiDispatch, getPersistedPalkiDispatch(expectedPalkiDispatch));
    }

    protected void assertPersistedPalkiDispatchToMatchUpdatableProperties(PalkiDispatch expectedPalkiDispatch) {
        assertPalkiDispatchAllUpdatablePropertiesEquals(expectedPalkiDispatch, getPersistedPalkiDispatch(expectedPalkiDispatch));
    }
}
