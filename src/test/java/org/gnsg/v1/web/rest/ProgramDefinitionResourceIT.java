package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.ProgramDefinitionAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.gnsg.v1.web.rest.TestUtil.sameNumber;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.ProgramDefinition;
import org.gnsg.v1.domain.enumeration.BookingCategory;
import org.gnsg.v1.repository.ProgramDefinitionRepository;
import org.gnsg.v1.service.dto.ProgramDefinitionDTO;
import org.gnsg.v1.service.mapper.ProgramDefinitionMapper;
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
 * Integration tests for the {@link ProgramDefinitionResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class ProgramDefinitionResourceIT {

    private static final BookingCategory DEFAULT_CATEGORY = BookingCategory.AKHAND_PATH;
    private static final BookingCategory UPDATED_CATEGORY = BookingCategory.SEHAJ_PATH;

    private static final String DEFAULT_NAME_ENGLISH = "AAAAAAAAAA";
    private static final String UPDATED_NAME_ENGLISH = "BBBBBBBBBB";

    private static final String DEFAULT_NAME_PUNJABI = "AAAAAAAAAA";
    private static final String UPDATED_NAME_PUNJABI = "BBBBBBBBBB";

    private static final Integer DEFAULT_DEFAULT_DURATION_MINUTES = 1;
    private static final Integer UPDATED_DEFAULT_DURATION_MINUTES = 2;
    private static final Integer SMALLER_DEFAULT_DURATION_MINUTES = 1 - 1;

    private static final BigDecimal DEFAULT_DEFAULT_RATE = new BigDecimal(0);
    private static final BigDecimal UPDATED_DEFAULT_RATE = new BigDecimal(1);
    private static final BigDecimal SMALLER_DEFAULT_RATE = new BigDecimal(0 - 1);

    private static final Boolean DEFAULT_ACTIVE = false;
    private static final Boolean UPDATED_ACTIVE = true;

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/program-definitions";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ProgramDefinitionRepository programDefinitionRepository;

    @Autowired
    private ProgramDefinitionMapper programDefinitionMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restProgramDefinitionMockMvc;

    private ProgramDefinition programDefinition;

    private ProgramDefinition insertedProgramDefinition;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProgramDefinition createEntity() {
        return new ProgramDefinition()
            .category(DEFAULT_CATEGORY)
            .nameEnglish(DEFAULT_NAME_ENGLISH)
            .namePunjabi(DEFAULT_NAME_PUNJABI)
            .defaultDurationMinutes(DEFAULT_DEFAULT_DURATION_MINUTES)
            .defaultRate(DEFAULT_DEFAULT_RATE)
            .active(DEFAULT_ACTIVE)
            .notes(DEFAULT_NOTES);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ProgramDefinition createUpdatedEntity() {
        return new ProgramDefinition()
            .category(UPDATED_CATEGORY)
            .nameEnglish(UPDATED_NAME_ENGLISH)
            .namePunjabi(UPDATED_NAME_PUNJABI)
            .defaultDurationMinutes(UPDATED_DEFAULT_DURATION_MINUTES)
            .defaultRate(UPDATED_DEFAULT_RATE)
            .active(UPDATED_ACTIVE)
            .notes(UPDATED_NOTES);
    }

    @BeforeEach
    void initTest() {
        programDefinition = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedProgramDefinition != null) {
            programDefinitionRepository.delete(insertedProgramDefinition);
            insertedProgramDefinition = null;
        }
    }

    @Test
    @Transactional
    void createProgramDefinition() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);
        var returnedProgramDefinitionDTO = om.readValue(
            restProgramDefinitionMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programDefinitionDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ProgramDefinitionDTO.class
        );

        // Validate the ProgramDefinition in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedProgramDefinition = programDefinitionMapper.toEntity(returnedProgramDefinitionDTO);
        assertProgramDefinitionUpdatableFieldsEquals(returnedProgramDefinition, getPersistedProgramDefinition(returnedProgramDefinition));

        insertedProgramDefinition = returnedProgramDefinition;
    }

    @Test
    @Transactional
    void createProgramDefinitionWithExistingId() throws Exception {
        // Create the ProgramDefinition with an existing ID
        programDefinition.setId(1L);
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restProgramDefinitionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programDefinitionDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCategoryIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        programDefinition.setCategory(null);

        // Create the ProgramDefinition, which fails.
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        restProgramDefinitionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programDefinitionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkNameEnglishIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        programDefinition.setNameEnglish(null);

        // Create the ProgramDefinition, which fails.
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        restProgramDefinitionMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programDefinitionDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllProgramDefinitions() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList
        restProgramDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(programDefinition.getId().intValue())))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].nameEnglish").value(hasItem(DEFAULT_NAME_ENGLISH)))
            .andExpect(jsonPath("$.[*].namePunjabi").value(hasItem(DEFAULT_NAME_PUNJABI)))
            .andExpect(jsonPath("$.[*].defaultDurationMinutes").value(hasItem(DEFAULT_DEFAULT_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].defaultRate").value(hasItem(sameNumber(DEFAULT_DEFAULT_RATE))))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));
    }

    @Test
    @Transactional
    void getProgramDefinition() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get the programDefinition
        restProgramDefinitionMockMvc
            .perform(get(ENTITY_API_URL_ID, programDefinition.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(programDefinition.getId().intValue()))
            .andExpect(jsonPath("$.category").value(DEFAULT_CATEGORY.toString()))
            .andExpect(jsonPath("$.nameEnglish").value(DEFAULT_NAME_ENGLISH))
            .andExpect(jsonPath("$.namePunjabi").value(DEFAULT_NAME_PUNJABI))
            .andExpect(jsonPath("$.defaultDurationMinutes").value(DEFAULT_DEFAULT_DURATION_MINUTES))
            .andExpect(jsonPath("$.defaultRate").value(sameNumber(DEFAULT_DEFAULT_RATE)))
            .andExpect(jsonPath("$.active").value(DEFAULT_ACTIVE))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES));
    }

    @Test
    @Transactional
    void getProgramDefinitionsByIdFiltering() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        Long id = programDefinition.getId();

        defaultProgramDefinitionFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultProgramDefinitionFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultProgramDefinitionFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByCategoryIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where category equals to
        defaultProgramDefinitionFiltering("category.equals=" + DEFAULT_CATEGORY, "category.equals=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByCategoryIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where category in
        defaultProgramDefinitionFiltering("category.in=" + DEFAULT_CATEGORY + "," + UPDATED_CATEGORY, "category.in=" + UPDATED_CATEGORY);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByCategoryIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where category is not null
        defaultProgramDefinitionFiltering("category.specified=true", "category.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNameEnglishIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where nameEnglish equals to
        defaultProgramDefinitionFiltering("nameEnglish.equals=" + DEFAULT_NAME_ENGLISH, "nameEnglish.equals=" + UPDATED_NAME_ENGLISH);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNameEnglishIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where nameEnglish in
        defaultProgramDefinitionFiltering(
            "nameEnglish.in=" + DEFAULT_NAME_ENGLISH + "," + UPDATED_NAME_ENGLISH,
            "nameEnglish.in=" + UPDATED_NAME_ENGLISH
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNameEnglishIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where nameEnglish is not null
        defaultProgramDefinitionFiltering("nameEnglish.specified=true", "nameEnglish.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNameEnglishContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where nameEnglish contains
        defaultProgramDefinitionFiltering("nameEnglish.contains=" + DEFAULT_NAME_ENGLISH, "nameEnglish.contains=" + UPDATED_NAME_ENGLISH);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNameEnglishNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where nameEnglish does not contain
        defaultProgramDefinitionFiltering(
            "nameEnglish.doesNotContain=" + UPDATED_NAME_ENGLISH,
            "nameEnglish.doesNotContain=" + DEFAULT_NAME_ENGLISH
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNamePunjabiIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where namePunjabi equals to
        defaultProgramDefinitionFiltering("namePunjabi.equals=" + DEFAULT_NAME_PUNJABI, "namePunjabi.equals=" + UPDATED_NAME_PUNJABI);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNamePunjabiIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where namePunjabi in
        defaultProgramDefinitionFiltering(
            "namePunjabi.in=" + DEFAULT_NAME_PUNJABI + "," + UPDATED_NAME_PUNJABI,
            "namePunjabi.in=" + UPDATED_NAME_PUNJABI
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNamePunjabiIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where namePunjabi is not null
        defaultProgramDefinitionFiltering("namePunjabi.specified=true", "namePunjabi.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNamePunjabiContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where namePunjabi contains
        defaultProgramDefinitionFiltering("namePunjabi.contains=" + DEFAULT_NAME_PUNJABI, "namePunjabi.contains=" + UPDATED_NAME_PUNJABI);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByNamePunjabiNotContainsSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where namePunjabi does not contain
        defaultProgramDefinitionFiltering(
            "namePunjabi.doesNotContain=" + UPDATED_NAME_PUNJABI,
            "namePunjabi.doesNotContain=" + DEFAULT_NAME_PUNJABI
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes equals to
        defaultProgramDefinitionFiltering(
            "defaultDurationMinutes.equals=" + DEFAULT_DEFAULT_DURATION_MINUTES,
            "defaultDurationMinutes.equals=" + UPDATED_DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes in
        defaultProgramDefinitionFiltering(
            "defaultDurationMinutes.in=" + DEFAULT_DEFAULT_DURATION_MINUTES + "," + UPDATED_DEFAULT_DURATION_MINUTES,
            "defaultDurationMinutes.in=" + UPDATED_DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes is not null
        defaultProgramDefinitionFiltering("defaultDurationMinutes.specified=true", "defaultDurationMinutes.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes is greater than or equal to
        defaultProgramDefinitionFiltering(
            "defaultDurationMinutes.greaterThanOrEqual=" + DEFAULT_DEFAULT_DURATION_MINUTES,
            "defaultDurationMinutes.greaterThanOrEqual=" + UPDATED_DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes is less than or equal to
        defaultProgramDefinitionFiltering(
            "defaultDurationMinutes.lessThanOrEqual=" + DEFAULT_DEFAULT_DURATION_MINUTES,
            "defaultDurationMinutes.lessThanOrEqual=" + SMALLER_DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes is less than
        defaultProgramDefinitionFiltering(
            "defaultDurationMinutes.lessThan=" + UPDATED_DEFAULT_DURATION_MINUTES,
            "defaultDurationMinutes.lessThan=" + DEFAULT_DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultDurationMinutesIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultDurationMinutes is greater than
        defaultProgramDefinitionFiltering(
            "defaultDurationMinutes.greaterThan=" + SMALLER_DEFAULT_DURATION_MINUTES,
            "defaultDurationMinutes.greaterThan=" + DEFAULT_DEFAULT_DURATION_MINUTES
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate equals to
        defaultProgramDefinitionFiltering("defaultRate.equals=" + DEFAULT_DEFAULT_RATE, "defaultRate.equals=" + UPDATED_DEFAULT_RATE);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate in
        defaultProgramDefinitionFiltering(
            "defaultRate.in=" + DEFAULT_DEFAULT_RATE + "," + UPDATED_DEFAULT_RATE,
            "defaultRate.in=" + UPDATED_DEFAULT_RATE
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate is not null
        defaultProgramDefinitionFiltering("defaultRate.specified=true", "defaultRate.specified=false");
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsGreaterThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate is greater than or equal to
        defaultProgramDefinitionFiltering(
            "defaultRate.greaterThanOrEqual=" + DEFAULT_DEFAULT_RATE,
            "defaultRate.greaterThanOrEqual=" + UPDATED_DEFAULT_RATE
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsLessThanOrEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate is less than or equal to
        defaultProgramDefinitionFiltering(
            "defaultRate.lessThanOrEqual=" + DEFAULT_DEFAULT_RATE,
            "defaultRate.lessThanOrEqual=" + SMALLER_DEFAULT_RATE
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsLessThanSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate is less than
        defaultProgramDefinitionFiltering("defaultRate.lessThan=" + UPDATED_DEFAULT_RATE, "defaultRate.lessThan=" + DEFAULT_DEFAULT_RATE);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByDefaultRateIsGreaterThanSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where defaultRate is greater than
        defaultProgramDefinitionFiltering(
            "defaultRate.greaterThan=" + SMALLER_DEFAULT_RATE,
            "defaultRate.greaterThan=" + DEFAULT_DEFAULT_RATE
        );
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByActiveIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where active equals to
        defaultProgramDefinitionFiltering("active.equals=" + DEFAULT_ACTIVE, "active.equals=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByActiveIsInShouldWork() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where active in
        defaultProgramDefinitionFiltering("active.in=" + DEFAULT_ACTIVE + "," + UPDATED_ACTIVE, "active.in=" + UPDATED_ACTIVE);
    }

    @Test
    @Transactional
    void getAllProgramDefinitionsByActiveIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        // Get all the programDefinitionList where active is not null
        defaultProgramDefinitionFiltering("active.specified=true", "active.specified=false");
    }

    private void defaultProgramDefinitionFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultProgramDefinitionShouldBeFound(shouldBeFound);
        defaultProgramDefinitionShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultProgramDefinitionShouldBeFound(String filter) throws Exception {
        restProgramDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(programDefinition.getId().intValue())))
            .andExpect(jsonPath("$.[*].category").value(hasItem(DEFAULT_CATEGORY.toString())))
            .andExpect(jsonPath("$.[*].nameEnglish").value(hasItem(DEFAULT_NAME_ENGLISH)))
            .andExpect(jsonPath("$.[*].namePunjabi").value(hasItem(DEFAULT_NAME_PUNJABI)))
            .andExpect(jsonPath("$.[*].defaultDurationMinutes").value(hasItem(DEFAULT_DEFAULT_DURATION_MINUTES)))
            .andExpect(jsonPath("$.[*].defaultRate").value(hasItem(sameNumber(DEFAULT_DEFAULT_RATE))))
            .andExpect(jsonPath("$.[*].active").value(hasItem(DEFAULT_ACTIVE)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));

        // Check, that the count call also returns 1
        restProgramDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultProgramDefinitionShouldNotBeFound(String filter) throws Exception {
        restProgramDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restProgramDefinitionMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingProgramDefinition() throws Exception {
        // Get the programDefinition
        restProgramDefinitionMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingProgramDefinition() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the programDefinition
        ProgramDefinition updatedProgramDefinition = programDefinitionRepository.findById(programDefinition.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedProgramDefinition are not directly saved in db
        em.detach(updatedProgramDefinition);
        updatedProgramDefinition
            .category(UPDATED_CATEGORY)
            .nameEnglish(UPDATED_NAME_ENGLISH)
            .namePunjabi(UPDATED_NAME_PUNJABI)
            .defaultDurationMinutes(UPDATED_DEFAULT_DURATION_MINUTES)
            .defaultRate(UPDATED_DEFAULT_RATE)
            .active(UPDATED_ACTIVE)
            .notes(UPDATED_NOTES);
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(updatedProgramDefinition);

        restProgramDefinitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, programDefinitionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(programDefinitionDTO))
            )
            .andExpect(status().isOk());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedProgramDefinitionToMatchAllProperties(updatedProgramDefinition);
    }

    @Test
    @Transactional
    void putNonExistingProgramDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programDefinition.setId(longCount.incrementAndGet());

        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProgramDefinitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, programDefinitionDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(programDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchProgramDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programDefinition.setId(longCount.incrementAndGet());

        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramDefinitionMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(programDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamProgramDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programDefinition.setId(longCount.incrementAndGet());

        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramDefinitionMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(programDefinitionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateProgramDefinitionWithPatch() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the programDefinition using partial update
        ProgramDefinition partialUpdatedProgramDefinition = new ProgramDefinition();
        partialUpdatedProgramDefinition.setId(programDefinition.getId());

        partialUpdatedProgramDefinition.defaultDurationMinutes(UPDATED_DEFAULT_DURATION_MINUTES).active(UPDATED_ACTIVE);

        restProgramDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProgramDefinition.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProgramDefinition))
            )
            .andExpect(status().isOk());

        // Validate the ProgramDefinition in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProgramDefinitionUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedProgramDefinition, programDefinition),
            getPersistedProgramDefinition(programDefinition)
        );
    }

    @Test
    @Transactional
    void fullUpdateProgramDefinitionWithPatch() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the programDefinition using partial update
        ProgramDefinition partialUpdatedProgramDefinition = new ProgramDefinition();
        partialUpdatedProgramDefinition.setId(programDefinition.getId());

        partialUpdatedProgramDefinition
            .category(UPDATED_CATEGORY)
            .nameEnglish(UPDATED_NAME_ENGLISH)
            .namePunjabi(UPDATED_NAME_PUNJABI)
            .defaultDurationMinutes(UPDATED_DEFAULT_DURATION_MINUTES)
            .defaultRate(UPDATED_DEFAULT_RATE)
            .active(UPDATED_ACTIVE)
            .notes(UPDATED_NOTES);

        restProgramDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedProgramDefinition.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedProgramDefinition))
            )
            .andExpect(status().isOk());

        // Validate the ProgramDefinition in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertProgramDefinitionUpdatableFieldsEquals(
            partialUpdatedProgramDefinition,
            getPersistedProgramDefinition(partialUpdatedProgramDefinition)
        );
    }

    @Test
    @Transactional
    void patchNonExistingProgramDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programDefinition.setId(longCount.incrementAndGet());

        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restProgramDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, programDefinitionDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(programDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchProgramDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programDefinition.setId(longCount.incrementAndGet());

        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramDefinitionMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(programDefinitionDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamProgramDefinition() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        programDefinition.setId(longCount.incrementAndGet());

        // Create the ProgramDefinition
        ProgramDefinitionDTO programDefinitionDTO = programDefinitionMapper.toDto(programDefinition);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restProgramDefinitionMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(programDefinitionDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ProgramDefinition in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteProgramDefinition() throws Exception {
        // Initialize the database
        insertedProgramDefinition = programDefinitionRepository.saveAndFlush(programDefinition);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the programDefinition
        restProgramDefinitionMockMvc
            .perform(delete(ENTITY_API_URL_ID, programDefinition.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return programDefinitionRepository.count();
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

    protected ProgramDefinition getPersistedProgramDefinition(ProgramDefinition programDefinition) {
        return programDefinitionRepository.findById(programDefinition.getId()).orElseThrow();
    }

    protected void assertPersistedProgramDefinitionToMatchAllProperties(ProgramDefinition expectedProgramDefinition) {
        assertProgramDefinitionAllPropertiesEquals(expectedProgramDefinition, getPersistedProgramDefinition(expectedProgramDefinition));
    }

    protected void assertPersistedProgramDefinitionToMatchUpdatableProperties(ProgramDefinition expectedProgramDefinition) {
        assertProgramDefinitionAllUpdatablePropertiesEquals(
            expectedProgramDefinition,
            getPersistedProgramDefinition(expectedProgramDefinition)
        );
    }
}
