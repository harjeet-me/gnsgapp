package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.PaymentLineAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.domain.PaymentBatch;
import org.gnsg.v1.domain.PaymentLine;
import org.gnsg.v1.domain.RosterDuty;
import org.gnsg.v1.domain.enumeration.PaymentLineType;
import org.gnsg.v1.repository.PaymentLineRepository;
import org.gnsg.v1.service.PaymentLineService;
import org.gnsg.v1.service.dto.PaymentLineDTO;
import org.gnsg.v1.service.mapper.PaymentLineMapper;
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
 * Integration tests for the {@link PaymentLineResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class PaymentLineResourceIT {

    private static final PaymentLineType DEFAULT_LINE_TYPE = PaymentLineType.DUTY;
    private static final PaymentLineType UPDATED_LINE_TYPE = PaymentLineType.PROGRAM;

    private static final LocalDate DEFAULT_LINE_DATE = LocalDate.ofEpochDay(0L);
    private static final LocalDate UPDATED_LINE_DATE = LocalDate.now(ZoneId.systemDefault());
    private static final LocalDate SMALLER_LINE_DATE = LocalDate.ofEpochDay(-1L);

    private static final String DEFAULT_DESCRIPTION = "AAAAAAAAAA";
    private static final String UPDATED_DESCRIPTION = "BBBBBBBBBB";

    private static final BigDecimal DEFAULT_QUANTITY = new BigDecimal(0);
    private static final BigDecimal UPDATED_QUANTITY = new BigDecimal(1);
    private static final BigDecimal SMALLER_QUANTITY = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_RATE = new BigDecimal(0);
    private static final BigDecimal UPDATED_RATE = new BigDecimal(1);
    private static final BigDecimal SMALLER_RATE = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_AMOUNT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_TAX_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_TAX_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_TAX_AMOUNT = new BigDecimal(0 - 1);

    private static final BigDecimal DEFAULT_NET_AMOUNT = new BigDecimal(0);
    private static final BigDecimal UPDATED_NET_AMOUNT = new BigDecimal(1);
    private static final BigDecimal SMALLER_NET_AMOUNT = new BigDecimal(0 - 1);

    private static final Boolean DEFAULT_VISIBLE_TO_GRANTHI = false;
    private static final Boolean UPDATED_VISIBLE_TO_GRANTHI = true;

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/payment-lines";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private PaymentLineRepository paymentLineRepository;

    @Mock
    private PaymentLineRepository paymentLineRepositoryMock;

    @Autowired
    private PaymentLineMapper paymentLineMapper;

    @Mock
    private PaymentLineService paymentLineServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restPaymentLineMockMvc;

    private PaymentLine paymentLine;

    private PaymentLine insertedPaymentLine;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PaymentLine createEntity(EntityManager em) {
        PaymentLine paymentLine = new PaymentLine()
            .lineType(DEFAULT_LINE_TYPE)
            .lineDate(DEFAULT_LINE_DATE)
            .description(DEFAULT_DESCRIPTION)
            .quantity(DEFAULT_QUANTITY)
            .rate(DEFAULT_RATE)
            .amount(DEFAULT_AMOUNT)
            .taxAmount(DEFAULT_TAX_AMOUNT)
            .netAmount(DEFAULT_NET_AMOUNT)
            .visibleToGranthi(DEFAULT_VISIBLE_TO_GRANTHI)
            .notes(DEFAULT_NOTES);
        // Add required entity
        PaymentBatch paymentBatch;
        if (TestUtil.findAll(em, PaymentBatch.class).isEmpty()) {
            paymentBatch = PaymentBatchResourceIT.createEntity();
            em.persist(paymentBatch);
            em.flush();
        } else {
            paymentBatch = TestUtil.findAll(em, PaymentBatch.class).get(0);
        }
        paymentLine.setPaymentBatch(paymentBatch);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        paymentLine.setGranthi(granthiSingh);
        return paymentLine;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static PaymentLine createUpdatedEntity(EntityManager em) {
        PaymentLine updatedPaymentLine = new PaymentLine()
            .lineType(UPDATED_LINE_TYPE)
            .lineDate(UPDATED_LINE_DATE)
            .description(UPDATED_DESCRIPTION)
            .quantity(UPDATED_QUANTITY)
            .rate(UPDATED_RATE)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .netAmount(UPDATED_NET_AMOUNT)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .notes(UPDATED_NOTES);
        // Add required entity
        PaymentBatch paymentBatch;
        if (TestUtil.findAll(em, PaymentBatch.class).isEmpty()) {
            paymentBatch = PaymentBatchResourceIT.createUpdatedEntity();
            em.persist(paymentBatch);
            em.flush();
        } else {
            paymentBatch = TestUtil.findAll(em, PaymentBatch.class).get(0);
        }
        updatedPaymentLine.setPaymentBatch(paymentBatch);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createUpdatedEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        updatedPaymentLine.setGranthi(granthiSingh);
        return updatedPaymentLine;
    }

    @BeforeEach
    void initTest() {
        paymentLine = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedPaymentLine != null) {
            paymentLineRepository.delete(insertedPaymentLine);
            insertedPaymentLine = null;
        }
    }

    @Test
    @Transactional
    void createPaymentLine() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);
        var returnedPaymentLineDTO = om.readValue(
            restPaymentLineMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentLineDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            PaymentLineDTO.class
        );

        // Validate the PaymentLine in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedPaymentLine = paymentLineMapper.toEntity(returnedPaymentLineDTO);
        assertPaymentLineUpdatableFieldsEquals(returnedPaymentLine, getPersistedPaymentLine(returnedPaymentLine));

        insertedPaymentLine = returnedPaymentLine;
    }

    @Test
    @Transactional
    void createPaymentLineWithExistingId() throws Exception {
        // Create the PaymentLine with an existing ID
        paymentLine.setId(1L);
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restPaymentLineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentLineDTO)))
            .andExpect(status().isBadRequest());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkLineTypeIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentLine.setLineType(null);

        // Create the PaymentLine, which fails.
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        restPaymentLineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentLineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkLineDateIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentLine.setLineDate(null);

        // Create the PaymentLine, which fails.
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        restPaymentLineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentLineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkAmountIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        paymentLine.setAmount(null);

        // Create the PaymentLine, which fails.
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        restPaymentLineMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentLineDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllPaymentLines() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList
        restPaymentLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(paymentLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].lineType").value(hasItem(DEFAULT_LINE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].lineDate").value(hasItem(DEFAULT_LINE_DATE.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].rate").value(hasItem(sameNumber(DEFAULT_RATE))))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].taxAmount").value(hasItem(sameNumber(DEFAULT_TAX_AMOUNT))))
            .andExpect(jsonPath("$.[*].netAmount").value(hasItem(sameNumber(DEFAULT_NET_AMOUNT))))
            .andExpect(jsonPath("$.[*].visibleToGranthi").value(hasItem(DEFAULT_VISIBLE_TO_GRANTHI)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPaymentLinesWithEagerRelationshipsIsEnabled() throws Exception {
        when(paymentLineServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPaymentLineMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(paymentLineServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllPaymentLinesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(paymentLineServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restPaymentLineMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(paymentLineRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getPaymentLine() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get the paymentLine
        restPaymentLineMockMvc
            .perform(get(ENTITY_API_URL_ID, paymentLine.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(paymentLine.getId().intValue()))
            .andExpect(jsonPath("$.lineType").value(DEFAULT_LINE_TYPE.toString()))
            .andExpect(jsonPath("$.lineDate").value(DEFAULT_LINE_DATE.toString()))
            .andExpect(jsonPath("$.description").value(DEFAULT_DESCRIPTION))
            .andExpect(jsonPath("$.quantity").value(sameNumber(DEFAULT_QUANTITY)))
            .andExpect(jsonPath("$.rate").value(sameNumber(DEFAULT_RATE)))
            .andExpect(jsonPath("$.amount").value(sameNumber(DEFAULT_AMOUNT)))
            .andExpect(jsonPath("$.taxAmount").value(sameNumber(DEFAULT_TAX_AMOUNT)))
            .andExpect(jsonPath("$.netAmount").value(sameNumber(DEFAULT_NET_AMOUNT)))
            .andExpect(jsonPath("$.visibleToGranthi").value(DEFAULT_VISIBLE_TO_GRANTHI))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES));
    }

    @Test
    @Transactional
    void getPaymentLinesByIdFiltering() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        Long id = paymentLine.getId();

        defaultPaymentLineFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultPaymentLineFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultPaymentLineFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineTypeIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineType equals to
        defaultPaymentLineFiltering("lineType.equals=" + DEFAULT_LINE_TYPE, "lineType.equals=" + UPDATED_LINE_TYPE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineTypeIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineType in
        defaultPaymentLineFiltering("lineType.in=" + DEFAULT_LINE_TYPE + "," + UPDATED_LINE_TYPE, "lineType.in=" + UPDATED_LINE_TYPE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineTypeIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineType is not null
        defaultPaymentLineFiltering("lineType.specified=true", "lineType.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate equals to
        defaultPaymentLineFiltering("lineDate.equals=" + DEFAULT_LINE_DATE, "lineDate.equals=" + UPDATED_LINE_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate in
        defaultPaymentLineFiltering("lineDate.in=" + DEFAULT_LINE_DATE + "," + UPDATED_LINE_DATE, "lineDate.in=" + UPDATED_LINE_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate is not null
        defaultPaymentLineFiltering("lineDate.specified=true", "lineDate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate is greater than or equal to
        defaultPaymentLineFiltering("lineDate.greaterThanOrEqual=" + DEFAULT_LINE_DATE, "lineDate.greaterThanOrEqual=" + UPDATED_LINE_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate is less than or equal to
        defaultPaymentLineFiltering("lineDate.lessThanOrEqual=" + DEFAULT_LINE_DATE, "lineDate.lessThanOrEqual=" + SMALLER_LINE_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate is less than
        defaultPaymentLineFiltering("lineDate.lessThan=" + UPDATED_LINE_DATE, "lineDate.lessThan=" + DEFAULT_LINE_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByLineDateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where lineDate is greater than
        defaultPaymentLineFiltering("lineDate.greaterThan=" + SMALLER_LINE_DATE, "lineDate.greaterThan=" + DEFAULT_LINE_DATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByDescriptionIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where description equals to
        defaultPaymentLineFiltering("description.equals=" + DEFAULT_DESCRIPTION, "description.equals=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByDescriptionIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where description in
        defaultPaymentLineFiltering(
            "description.in=" + DEFAULT_DESCRIPTION + "," + UPDATED_DESCRIPTION,
            "description.in=" + UPDATED_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPaymentLinesByDescriptionIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where description is not null
        defaultPaymentLineFiltering("description.specified=true", "description.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByDescriptionContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where description contains
        defaultPaymentLineFiltering("description.contains=" + DEFAULT_DESCRIPTION, "description.contains=" + UPDATED_DESCRIPTION);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByDescriptionNotContainsSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where description does not contain
        defaultPaymentLineFiltering(
            "description.doesNotContain=" + UPDATED_DESCRIPTION,
            "description.doesNotContain=" + DEFAULT_DESCRIPTION
        );
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity equals to
        defaultPaymentLineFiltering("quantity.equals=" + DEFAULT_QUANTITY, "quantity.equals=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity in
        defaultPaymentLineFiltering("quantity.in=" + DEFAULT_QUANTITY + "," + UPDATED_QUANTITY, "quantity.in=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity is not null
        defaultPaymentLineFiltering("quantity.specified=true", "quantity.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity is greater than or equal to
        defaultPaymentLineFiltering("quantity.greaterThanOrEqual=" + DEFAULT_QUANTITY, "quantity.greaterThanOrEqual=" + UPDATED_QUANTITY);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity is less than or equal to
        defaultPaymentLineFiltering("quantity.lessThanOrEqual=" + DEFAULT_QUANTITY, "quantity.lessThanOrEqual=" + SMALLER_QUANTITY);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity is less than
        defaultPaymentLineFiltering("quantity.lessThan=" + UPDATED_QUANTITY, "quantity.lessThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByQuantityIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where quantity is greater than
        defaultPaymentLineFiltering("quantity.greaterThan=" + SMALLER_QUANTITY, "quantity.greaterThan=" + DEFAULT_QUANTITY);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate equals to
        defaultPaymentLineFiltering("rate.equals=" + DEFAULT_RATE, "rate.equals=" + UPDATED_RATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate in
        defaultPaymentLineFiltering("rate.in=" + DEFAULT_RATE + "," + UPDATED_RATE, "rate.in=" + UPDATED_RATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate is not null
        defaultPaymentLineFiltering("rate.specified=true", "rate.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate is greater than or equal to
        defaultPaymentLineFiltering("rate.greaterThanOrEqual=" + DEFAULT_RATE, "rate.greaterThanOrEqual=" + UPDATED_RATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate is less than or equal to
        defaultPaymentLineFiltering("rate.lessThanOrEqual=" + DEFAULT_RATE, "rate.lessThanOrEqual=" + SMALLER_RATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate is less than
        defaultPaymentLineFiltering("rate.lessThan=" + UPDATED_RATE, "rate.lessThan=" + DEFAULT_RATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where rate is greater than
        defaultPaymentLineFiltering("rate.greaterThan=" + SMALLER_RATE, "rate.greaterThan=" + DEFAULT_RATE);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount equals to
        defaultPaymentLineFiltering("amount.equals=" + DEFAULT_AMOUNT, "amount.equals=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount in
        defaultPaymentLineFiltering("amount.in=" + DEFAULT_AMOUNT + "," + UPDATED_AMOUNT, "amount.in=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount is not null
        defaultPaymentLineFiltering("amount.specified=true", "amount.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount is greater than or equal to
        defaultPaymentLineFiltering("amount.greaterThanOrEqual=" + DEFAULT_AMOUNT, "amount.greaterThanOrEqual=" + UPDATED_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount is less than or equal to
        defaultPaymentLineFiltering("amount.lessThanOrEqual=" + DEFAULT_AMOUNT, "amount.lessThanOrEqual=" + SMALLER_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount is less than
        defaultPaymentLineFiltering("amount.lessThan=" + UPDATED_AMOUNT, "amount.lessThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where amount is greater than
        defaultPaymentLineFiltering("amount.greaterThan=" + SMALLER_AMOUNT, "amount.greaterThan=" + DEFAULT_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount equals to
        defaultPaymentLineFiltering("taxAmount.equals=" + DEFAULT_TAX_AMOUNT, "taxAmount.equals=" + UPDATED_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount in
        defaultPaymentLineFiltering("taxAmount.in=" + DEFAULT_TAX_AMOUNT + "," + UPDATED_TAX_AMOUNT, "taxAmount.in=" + UPDATED_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount is not null
        defaultPaymentLineFiltering("taxAmount.specified=true", "taxAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount is greater than or equal to
        defaultPaymentLineFiltering(
            "taxAmount.greaterThanOrEqual=" + DEFAULT_TAX_AMOUNT,
            "taxAmount.greaterThanOrEqual=" + UPDATED_TAX_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount is less than or equal to
        defaultPaymentLineFiltering("taxAmount.lessThanOrEqual=" + DEFAULT_TAX_AMOUNT, "taxAmount.lessThanOrEqual=" + SMALLER_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount is less than
        defaultPaymentLineFiltering("taxAmount.lessThan=" + UPDATED_TAX_AMOUNT, "taxAmount.lessThan=" + DEFAULT_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByTaxAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where taxAmount is greater than
        defaultPaymentLineFiltering("taxAmount.greaterThan=" + SMALLER_TAX_AMOUNT, "taxAmount.greaterThan=" + DEFAULT_TAX_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount equals to
        defaultPaymentLineFiltering("netAmount.equals=" + DEFAULT_NET_AMOUNT, "netAmount.equals=" + UPDATED_NET_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount in
        defaultPaymentLineFiltering("netAmount.in=" + DEFAULT_NET_AMOUNT + "," + UPDATED_NET_AMOUNT, "netAmount.in=" + UPDATED_NET_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount is not null
        defaultPaymentLineFiltering("netAmount.specified=true", "netAmount.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount is greater than or equal to
        defaultPaymentLineFiltering(
            "netAmount.greaterThanOrEqual=" + DEFAULT_NET_AMOUNT,
            "netAmount.greaterThanOrEqual=" + UPDATED_NET_AMOUNT
        );
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount is less than or equal to
        defaultPaymentLineFiltering("netAmount.lessThanOrEqual=" + DEFAULT_NET_AMOUNT, "netAmount.lessThanOrEqual=" + SMALLER_NET_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount is less than
        defaultPaymentLineFiltering("netAmount.lessThan=" + UPDATED_NET_AMOUNT, "netAmount.lessThan=" + DEFAULT_NET_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByNetAmountIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where netAmount is greater than
        defaultPaymentLineFiltering("netAmount.greaterThan=" + SMALLER_NET_AMOUNT, "netAmount.greaterThan=" + DEFAULT_NET_AMOUNT);
    }

    @Test
    @Transactional
    void getAllPaymentLinesByVisibleToGranthiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where visibleToGranthi equals to
        defaultPaymentLineFiltering(
            "visibleToGranthi.equals=" + DEFAULT_VISIBLE_TO_GRANTHI,
            "visibleToGranthi.equals=" + UPDATED_VISIBLE_TO_GRANTHI
        );
    }

    @Test
    @Transactional
    void getAllPaymentLinesByVisibleToGranthiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where visibleToGranthi in
        defaultPaymentLineFiltering(
            "visibleToGranthi.in=" + DEFAULT_VISIBLE_TO_GRANTHI + "," + UPDATED_VISIBLE_TO_GRANTHI,
            "visibleToGranthi.in=" + UPDATED_VISIBLE_TO_GRANTHI
        );
    }

    @Test
    @Transactional
    void getAllPaymentLinesByVisibleToGranthiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        // Get all the paymentLineList where visibleToGranthi is not null
        defaultPaymentLineFiltering("visibleToGranthi.specified=true", "visibleToGranthi.specified=false");
    }

    @Test
    @Transactional
    void getAllPaymentLinesByPaymentBatchIsEqualToSomething() throws Exception {
        PaymentBatch paymentBatch;
        if (TestUtil.findAll(em, PaymentBatch.class).isEmpty()) {
            paymentLineRepository.saveAndFlush(paymentLine);
            paymentBatch = PaymentBatchResourceIT.createEntity();
        } else {
            paymentBatch = TestUtil.findAll(em, PaymentBatch.class).get(0);
        }
        em.persist(paymentBatch);
        em.flush();
        paymentLine.setPaymentBatch(paymentBatch);
        paymentLineRepository.saveAndFlush(paymentLine);
        Long paymentBatchId = paymentBatch.getId();
        // Get all the paymentLineList where paymentBatch equals to paymentBatchId
        defaultPaymentLineShouldBeFound("paymentBatchId.equals=" + paymentBatchId);

        // Get all the paymentLineList where paymentBatch equals to (paymentBatchId + 1)
        defaultPaymentLineShouldNotBeFound("paymentBatchId.equals=" + (paymentBatchId + 1));
    }

    @Test
    @Transactional
    void getAllPaymentLinesByGranthiIsEqualToSomething() throws Exception {
        GranthiSingh granthi;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            paymentLineRepository.saveAndFlush(paymentLine);
            granthi = GranthiSinghResourceIT.createEntity();
        } else {
            granthi = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        em.persist(granthi);
        em.flush();
        paymentLine.setGranthi(granthi);
        paymentLineRepository.saveAndFlush(paymentLine);
        Long granthiId = granthi.getId();
        // Get all the paymentLineList where granthi equals to granthiId
        defaultPaymentLineShouldBeFound("granthiId.equals=" + granthiId);

        // Get all the paymentLineList where granthi equals to (granthiId + 1)
        defaultPaymentLineShouldNotBeFound("granthiId.equals=" + (granthiId + 1));
    }

    @Test
    @Transactional
    void getAllPaymentLinesByRosterDutyIsEqualToSomething() throws Exception {
        RosterDuty rosterDuty;
        if (TestUtil.findAll(em, RosterDuty.class).isEmpty()) {
            paymentLineRepository.saveAndFlush(paymentLine);
            rosterDuty = RosterDutyResourceIT.createEntity(em);
        } else {
            rosterDuty = TestUtil.findAll(em, RosterDuty.class).get(0);
        }
        em.persist(rosterDuty);
        em.flush();
        paymentLine.setRosterDuty(rosterDuty);
        paymentLineRepository.saveAndFlush(paymentLine);
        Long rosterDutyId = rosterDuty.getId();
        // Get all the paymentLineList where rosterDuty equals to rosterDutyId
        defaultPaymentLineShouldBeFound("rosterDutyId.equals=" + rosterDutyId);

        // Get all the paymentLineList where rosterDuty equals to (rosterDutyId + 1)
        defaultPaymentLineShouldNotBeFound("rosterDutyId.equals=" + (rosterDutyId + 1));
    }

    private void defaultPaymentLineFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultPaymentLineShouldBeFound(shouldBeFound);
        defaultPaymentLineShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultPaymentLineShouldBeFound(String filter) throws Exception {
        restPaymentLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(paymentLine.getId().intValue())))
            .andExpect(jsonPath("$.[*].lineType").value(hasItem(DEFAULT_LINE_TYPE.toString())))
            .andExpect(jsonPath("$.[*].lineDate").value(hasItem(DEFAULT_LINE_DATE.toString())))
            .andExpect(jsonPath("$.[*].description").value(hasItem(DEFAULT_DESCRIPTION)))
            .andExpect(jsonPath("$.[*].quantity").value(hasItem(sameNumber(DEFAULT_QUANTITY))))
            .andExpect(jsonPath("$.[*].rate").value(hasItem(sameNumber(DEFAULT_RATE))))
            .andExpect(jsonPath("$.[*].amount").value(hasItem(sameNumber(DEFAULT_AMOUNT))))
            .andExpect(jsonPath("$.[*].taxAmount").value(hasItem(sameNumber(DEFAULT_TAX_AMOUNT))))
            .andExpect(jsonPath("$.[*].netAmount").value(hasItem(sameNumber(DEFAULT_NET_AMOUNT))))
            .andExpect(jsonPath("$.[*].visibleToGranthi").value(hasItem(DEFAULT_VISIBLE_TO_GRANTHI)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));

        // Check, that the count call also returns 1
        restPaymentLineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultPaymentLineShouldNotBeFound(String filter) throws Exception {
        restPaymentLineMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restPaymentLineMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingPaymentLine() throws Exception {
        // Get the paymentLine
        restPaymentLineMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingPaymentLine() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the paymentLine
        PaymentLine updatedPaymentLine = paymentLineRepository.findById(paymentLine.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedPaymentLine are not directly saved in db
        em.detach(updatedPaymentLine);
        updatedPaymentLine
            .lineType(UPDATED_LINE_TYPE)
            .lineDate(UPDATED_LINE_DATE)
            .description(UPDATED_DESCRIPTION)
            .quantity(UPDATED_QUANTITY)
            .rate(UPDATED_RATE)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .netAmount(UPDATED_NET_AMOUNT)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .notes(UPDATED_NOTES);
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(updatedPaymentLine);

        restPaymentLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, paymentLineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(paymentLineDTO))
            )
            .andExpect(status().isOk());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedPaymentLineToMatchAllProperties(updatedPaymentLine);
    }

    @Test
    @Transactional
    void putNonExistingPaymentLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentLine.setId(longCount.incrementAndGet());

        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPaymentLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, paymentLineDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(paymentLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchPaymentLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentLine.setId(longCount.incrementAndGet());

        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentLineMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(paymentLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamPaymentLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentLine.setId(longCount.incrementAndGet());

        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentLineMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(paymentLineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdatePaymentLineWithPatch() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the paymentLine using partial update
        PaymentLine partialUpdatedPaymentLine = new PaymentLine();
        partialUpdatedPaymentLine.setId(paymentLine.getId());

        partialUpdatedPaymentLine
            .lineType(UPDATED_LINE_TYPE)
            .lineDate(UPDATED_LINE_DATE)
            .description(UPDATED_DESCRIPTION)
            .quantity(UPDATED_QUANTITY)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .netAmount(UPDATED_NET_AMOUNT)
            .notes(UPDATED_NOTES);

        restPaymentLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPaymentLine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPaymentLine))
            )
            .andExpect(status().isOk());

        // Validate the PaymentLine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPaymentLineUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedPaymentLine, paymentLine),
            getPersistedPaymentLine(paymentLine)
        );
    }

    @Test
    @Transactional
    void fullUpdatePaymentLineWithPatch() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the paymentLine using partial update
        PaymentLine partialUpdatedPaymentLine = new PaymentLine();
        partialUpdatedPaymentLine.setId(paymentLine.getId());

        partialUpdatedPaymentLine
            .lineType(UPDATED_LINE_TYPE)
            .lineDate(UPDATED_LINE_DATE)
            .description(UPDATED_DESCRIPTION)
            .quantity(UPDATED_QUANTITY)
            .rate(UPDATED_RATE)
            .amount(UPDATED_AMOUNT)
            .taxAmount(UPDATED_TAX_AMOUNT)
            .netAmount(UPDATED_NET_AMOUNT)
            .visibleToGranthi(UPDATED_VISIBLE_TO_GRANTHI)
            .notes(UPDATED_NOTES);

        restPaymentLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedPaymentLine.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedPaymentLine))
            )
            .andExpect(status().isOk());

        // Validate the PaymentLine in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPaymentLineUpdatableFieldsEquals(partialUpdatedPaymentLine, getPersistedPaymentLine(partialUpdatedPaymentLine));
    }

    @Test
    @Transactional
    void patchNonExistingPaymentLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentLine.setId(longCount.incrementAndGet());

        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restPaymentLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, paymentLineDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(paymentLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchPaymentLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentLine.setId(longCount.incrementAndGet());

        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentLineMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(paymentLineDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamPaymentLine() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        paymentLine.setId(longCount.incrementAndGet());

        // Create the PaymentLine
        PaymentLineDTO paymentLineDTO = paymentLineMapper.toDto(paymentLine);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restPaymentLineMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(paymentLineDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the PaymentLine in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deletePaymentLine() throws Exception {
        // Initialize the database
        insertedPaymentLine = paymentLineRepository.saveAndFlush(paymentLine);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the paymentLine
        restPaymentLineMockMvc
            .perform(delete(ENTITY_API_URL_ID, paymentLine.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return paymentLineRepository.count();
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

    protected PaymentLine getPersistedPaymentLine(PaymentLine paymentLine) {
        return paymentLineRepository.findById(paymentLine.getId()).orElseThrow();
    }

    protected void assertPersistedPaymentLineToMatchAllProperties(PaymentLine expectedPaymentLine) {
        assertPaymentLineAllPropertiesEquals(expectedPaymentLine, getPersistedPaymentLine(expectedPaymentLine));
    }

    protected void assertPersistedPaymentLineToMatchUpdatableProperties(PaymentLine expectedPaymentLine) {
        assertPaymentLineAllUpdatablePropertiesEquals(expectedPaymentLine, getPersistedPaymentLine(expectedPaymentLine));
    }
}
