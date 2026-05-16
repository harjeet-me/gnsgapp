package org.gnsg.v1.web.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.gnsg.v1.domain.GranthiPortalPreferenceAsserts.*;
import static org.gnsg.v1.web.rest.TestUtil.createUpdateProxyForBean;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.gnsg.v1.IntegrationTest;
import org.gnsg.v1.domain.GranthiPortalPreference;
import org.gnsg.v1.domain.GranthiSingh;
import org.gnsg.v1.repository.GranthiPortalPreferenceRepository;
import org.gnsg.v1.service.GranthiPortalPreferenceService;
import org.gnsg.v1.service.dto.GranthiPortalPreferenceDTO;
import org.gnsg.v1.service.mapper.GranthiPortalPreferenceMapper;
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
 * Integration tests for the {@link GranthiPortalPreferenceResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class GranthiPortalPreferenceResourceIT {

    private static final String DEFAULT_LOGIN_EMAIL = "AAAAAAAAAA";
    private static final String UPDATED_LOGIN_EMAIL = "BBBBBBBBBB";

    private static final Boolean DEFAULT_ALLOW_EMAIL_NOTIFICATION = false;
    private static final Boolean UPDATED_ALLOW_EMAIL_NOTIFICATION = true;

    private static final Boolean DEFAULT_ALLOW_SMS_NOTIFICATION = false;
    private static final Boolean UPDATED_ALLOW_SMS_NOTIFICATION = true;

    private static final Boolean DEFAULT_ALLOW_WHATSAPP_NOTIFICATION = false;
    private static final Boolean UPDATED_ALLOW_WHATSAPP_NOTIFICATION = true;

    private static final Boolean DEFAULT_SHOW_UPCOMING_PAYMENTS = false;
    private static final Boolean UPDATED_SHOW_UPCOMING_PAYMENTS = true;

    private static final String DEFAULT_NOTES = "AAAAAAAAAA";
    private static final String UPDATED_NOTES = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/granthi-portal-preferences";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static Random random = new Random();
    private static AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));

    @Autowired
    private ObjectMapper om;

    @Autowired
    private GranthiPortalPreferenceRepository granthiPortalPreferenceRepository;

    @Mock
    private GranthiPortalPreferenceRepository granthiPortalPreferenceRepositoryMock;

    @Autowired
    private GranthiPortalPreferenceMapper granthiPortalPreferenceMapper;

    @Mock
    private GranthiPortalPreferenceService granthiPortalPreferenceServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restGranthiPortalPreferenceMockMvc;

    private GranthiPortalPreference granthiPortalPreference;

    private GranthiPortalPreference insertedGranthiPortalPreference;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static GranthiPortalPreference createEntity(EntityManager em) {
        GranthiPortalPreference granthiPortalPreference = new GranthiPortalPreference()
            .loginEmail(DEFAULT_LOGIN_EMAIL)
            .allowEmailNotification(DEFAULT_ALLOW_EMAIL_NOTIFICATION)
            .allowSmsNotification(DEFAULT_ALLOW_SMS_NOTIFICATION)
            .allowWhatsappNotification(DEFAULT_ALLOW_WHATSAPP_NOTIFICATION)
            .showUpcomingPayments(DEFAULT_SHOW_UPCOMING_PAYMENTS)
            .notes(DEFAULT_NOTES);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        granthiPortalPreference.setGranthi(granthiSingh);
        return granthiPortalPreference;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static GranthiPortalPreference createUpdatedEntity(EntityManager em) {
        GranthiPortalPreference updatedGranthiPortalPreference = new GranthiPortalPreference()
            .loginEmail(UPDATED_LOGIN_EMAIL)
            .allowEmailNotification(UPDATED_ALLOW_EMAIL_NOTIFICATION)
            .allowSmsNotification(UPDATED_ALLOW_SMS_NOTIFICATION)
            .allowWhatsappNotification(UPDATED_ALLOW_WHATSAPP_NOTIFICATION)
            .showUpcomingPayments(UPDATED_SHOW_UPCOMING_PAYMENTS)
            .notes(UPDATED_NOTES);
        // Add required entity
        GranthiSingh granthiSingh;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiSingh = GranthiSinghResourceIT.createUpdatedEntity();
            em.persist(granthiSingh);
            em.flush();
        } else {
            granthiSingh = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        updatedGranthiPortalPreference.setGranthi(granthiSingh);
        return updatedGranthiPortalPreference;
    }

    @BeforeEach
    void initTest() {
        granthiPortalPreference = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedGranthiPortalPreference != null) {
            granthiPortalPreferenceRepository.delete(insertedGranthiPortalPreference);
            insertedGranthiPortalPreference = null;
        }
    }

    @Test
    @Transactional
    void createGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);
        var returnedGranthiPortalPreferenceDTO = om.readValue(
            restGranthiPortalPreferenceMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            GranthiPortalPreferenceDTO.class
        );

        // Validate the GranthiPortalPreference in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedGranthiPortalPreference = granthiPortalPreferenceMapper.toEntity(returnedGranthiPortalPreferenceDTO);
        assertGranthiPortalPreferenceUpdatableFieldsEquals(
            returnedGranthiPortalPreference,
            getPersistedGranthiPortalPreference(returnedGranthiPortalPreference)
        );

        insertedGranthiPortalPreference = returnedGranthiPortalPreference;
    }

    @Test
    @Transactional
    void createGranthiPortalPreferenceWithExistingId() throws Exception {
        // Create the GranthiPortalPreference with an existing ID
        granthiPortalPreference.setId(1L);
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restGranthiPortalPreferenceMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiPortalPreferenceDTO)))
            .andExpect(status().isBadRequest());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferences() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList
        restGranthiPortalPreferenceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(granthiPortalPreference.getId().intValue())))
            .andExpect(jsonPath("$.[*].loginEmail").value(hasItem(DEFAULT_LOGIN_EMAIL)))
            .andExpect(jsonPath("$.[*].allowEmailNotification").value(hasItem(DEFAULT_ALLOW_EMAIL_NOTIFICATION)))
            .andExpect(jsonPath("$.[*].allowSmsNotification").value(hasItem(DEFAULT_ALLOW_SMS_NOTIFICATION)))
            .andExpect(jsonPath("$.[*].allowWhatsappNotification").value(hasItem(DEFAULT_ALLOW_WHATSAPP_NOTIFICATION)))
            .andExpect(jsonPath("$.[*].showUpcomingPayments").value(hasItem(DEFAULT_SHOW_UPCOMING_PAYMENTS)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllGranthiPortalPreferencesWithEagerRelationshipsIsEnabled() throws Exception {
        when(granthiPortalPreferenceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restGranthiPortalPreferenceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(granthiPortalPreferenceServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllGranthiPortalPreferencesWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(granthiPortalPreferenceServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restGranthiPortalPreferenceMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(granthiPortalPreferenceRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getGranthiPortalPreference() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get the granthiPortalPreference
        restGranthiPortalPreferenceMockMvc
            .perform(get(ENTITY_API_URL_ID, granthiPortalPreference.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(granthiPortalPreference.getId().intValue()))
            .andExpect(jsonPath("$.loginEmail").value(DEFAULT_LOGIN_EMAIL))
            .andExpect(jsonPath("$.allowEmailNotification").value(DEFAULT_ALLOW_EMAIL_NOTIFICATION))
            .andExpect(jsonPath("$.allowSmsNotification").value(DEFAULT_ALLOW_SMS_NOTIFICATION))
            .andExpect(jsonPath("$.allowWhatsappNotification").value(DEFAULT_ALLOW_WHATSAPP_NOTIFICATION))
            .andExpect(jsonPath("$.showUpcomingPayments").value(DEFAULT_SHOW_UPCOMING_PAYMENTS))
            .andExpect(jsonPath("$.notes").value(DEFAULT_NOTES));
    }

    @Test
    @Transactional
    void getGranthiPortalPreferencesByIdFiltering() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        Long id = granthiPortalPreference.getId();

        defaultGranthiPortalPreferenceFiltering("id.equals=" + id, "id.notEquals=" + id);

        defaultGranthiPortalPreferenceFiltering("id.greaterThanOrEqual=" + id, "id.greaterThan=" + id);

        defaultGranthiPortalPreferenceFiltering("id.lessThanOrEqual=" + id, "id.lessThan=" + id);
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByLoginEmailIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where loginEmail equals to
        defaultGranthiPortalPreferenceFiltering("loginEmail.equals=" + DEFAULT_LOGIN_EMAIL, "loginEmail.equals=" + UPDATED_LOGIN_EMAIL);
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByLoginEmailIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where loginEmail in
        defaultGranthiPortalPreferenceFiltering(
            "loginEmail.in=" + DEFAULT_LOGIN_EMAIL + "," + UPDATED_LOGIN_EMAIL,
            "loginEmail.in=" + UPDATED_LOGIN_EMAIL
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByLoginEmailIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where loginEmail is not null
        defaultGranthiPortalPreferenceFiltering("loginEmail.specified=true", "loginEmail.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByLoginEmailContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where loginEmail contains
        defaultGranthiPortalPreferenceFiltering("loginEmail.contains=" + DEFAULT_LOGIN_EMAIL, "loginEmail.contains=" + UPDATED_LOGIN_EMAIL);
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByLoginEmailNotContainsSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where loginEmail does not contain
        defaultGranthiPortalPreferenceFiltering(
            "loginEmail.doesNotContain=" + UPDATED_LOGIN_EMAIL,
            "loginEmail.doesNotContain=" + DEFAULT_LOGIN_EMAIL
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowEmailNotificationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowEmailNotification equals to
        defaultGranthiPortalPreferenceFiltering(
            "allowEmailNotification.equals=" + DEFAULT_ALLOW_EMAIL_NOTIFICATION,
            "allowEmailNotification.equals=" + UPDATED_ALLOW_EMAIL_NOTIFICATION
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowEmailNotificationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowEmailNotification in
        defaultGranthiPortalPreferenceFiltering(
            "allowEmailNotification.in=" + DEFAULT_ALLOW_EMAIL_NOTIFICATION + "," + UPDATED_ALLOW_EMAIL_NOTIFICATION,
            "allowEmailNotification.in=" + UPDATED_ALLOW_EMAIL_NOTIFICATION
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowEmailNotificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowEmailNotification is not null
        defaultGranthiPortalPreferenceFiltering("allowEmailNotification.specified=true", "allowEmailNotification.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowSmsNotificationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowSmsNotification equals to
        defaultGranthiPortalPreferenceFiltering(
            "allowSmsNotification.equals=" + DEFAULT_ALLOW_SMS_NOTIFICATION,
            "allowSmsNotification.equals=" + UPDATED_ALLOW_SMS_NOTIFICATION
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowSmsNotificationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowSmsNotification in
        defaultGranthiPortalPreferenceFiltering(
            "allowSmsNotification.in=" + DEFAULT_ALLOW_SMS_NOTIFICATION + "," + UPDATED_ALLOW_SMS_NOTIFICATION,
            "allowSmsNotification.in=" + UPDATED_ALLOW_SMS_NOTIFICATION
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowSmsNotificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowSmsNotification is not null
        defaultGranthiPortalPreferenceFiltering("allowSmsNotification.specified=true", "allowSmsNotification.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowWhatsappNotificationIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowWhatsappNotification equals to
        defaultGranthiPortalPreferenceFiltering(
            "allowWhatsappNotification.equals=" + DEFAULT_ALLOW_WHATSAPP_NOTIFICATION,
            "allowWhatsappNotification.equals=" + UPDATED_ALLOW_WHATSAPP_NOTIFICATION
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowWhatsappNotificationIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowWhatsappNotification in
        defaultGranthiPortalPreferenceFiltering(
            "allowWhatsappNotification.in=" + DEFAULT_ALLOW_WHATSAPP_NOTIFICATION + "," + UPDATED_ALLOW_WHATSAPP_NOTIFICATION,
            "allowWhatsappNotification.in=" + UPDATED_ALLOW_WHATSAPP_NOTIFICATION
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByAllowWhatsappNotificationIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where allowWhatsappNotification is not null
        defaultGranthiPortalPreferenceFiltering("allowWhatsappNotification.specified=true", "allowWhatsappNotification.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByShowUpcomingPaymentsIsEqualToSomething() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where showUpcomingPayments equals to
        defaultGranthiPortalPreferenceFiltering(
            "showUpcomingPayments.equals=" + DEFAULT_SHOW_UPCOMING_PAYMENTS,
            "showUpcomingPayments.equals=" + UPDATED_SHOW_UPCOMING_PAYMENTS
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByShowUpcomingPaymentsIsInShouldWork() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where showUpcomingPayments in
        defaultGranthiPortalPreferenceFiltering(
            "showUpcomingPayments.in=" + DEFAULT_SHOW_UPCOMING_PAYMENTS + "," + UPDATED_SHOW_UPCOMING_PAYMENTS,
            "showUpcomingPayments.in=" + UPDATED_SHOW_UPCOMING_PAYMENTS
        );
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByShowUpcomingPaymentsIsNullOrNotNull() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        // Get all the granthiPortalPreferenceList where showUpcomingPayments is not null
        defaultGranthiPortalPreferenceFiltering("showUpcomingPayments.specified=true", "showUpcomingPayments.specified=false");
    }

    @Test
    @Transactional
    void getAllGranthiPortalPreferencesByGranthiIsEqualToSomething() throws Exception {
        GranthiSingh granthi;
        if (TestUtil.findAll(em, GranthiSingh.class).isEmpty()) {
            granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);
            granthi = GranthiSinghResourceIT.createEntity();
        } else {
            granthi = TestUtil.findAll(em, GranthiSingh.class).get(0);
        }
        em.persist(granthi);
        em.flush();
        granthiPortalPreference.setGranthi(granthi);
        granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);
        Long granthiId = granthi.getId();
        // Get all the granthiPortalPreferenceList where granthi equals to granthiId
        defaultGranthiPortalPreferenceShouldBeFound("granthiId.equals=" + granthiId);

        // Get all the granthiPortalPreferenceList where granthi equals to (granthiId + 1)
        defaultGranthiPortalPreferenceShouldNotBeFound("granthiId.equals=" + (granthiId + 1));
    }

    private void defaultGranthiPortalPreferenceFiltering(String shouldBeFound, String shouldNotBeFound) throws Exception {
        defaultGranthiPortalPreferenceShouldBeFound(shouldBeFound);
        defaultGranthiPortalPreferenceShouldNotBeFound(shouldNotBeFound);
    }

    /**
     * Executes the search, and checks that the default entity is returned.
     */
    private void defaultGranthiPortalPreferenceShouldBeFound(String filter) throws Exception {
        restGranthiPortalPreferenceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(granthiPortalPreference.getId().intValue())))
            .andExpect(jsonPath("$.[*].loginEmail").value(hasItem(DEFAULT_LOGIN_EMAIL)))
            .andExpect(jsonPath("$.[*].allowEmailNotification").value(hasItem(DEFAULT_ALLOW_EMAIL_NOTIFICATION)))
            .andExpect(jsonPath("$.[*].allowSmsNotification").value(hasItem(DEFAULT_ALLOW_SMS_NOTIFICATION)))
            .andExpect(jsonPath("$.[*].allowWhatsappNotification").value(hasItem(DEFAULT_ALLOW_WHATSAPP_NOTIFICATION)))
            .andExpect(jsonPath("$.[*].showUpcomingPayments").value(hasItem(DEFAULT_SHOW_UPCOMING_PAYMENTS)))
            .andExpect(jsonPath("$.[*].notes").value(hasItem(DEFAULT_NOTES)));

        // Check, that the count call also returns 1
        restGranthiPortalPreferenceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("1"));
    }

    /**
     * Executes the search, and checks that the default entity is not returned.
     */
    private void defaultGranthiPortalPreferenceShouldNotBeFound(String filter) throws Exception {
        restGranthiPortalPreferenceMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$").isEmpty());

        // Check, that the count call also returns 0
        restGranthiPortalPreferenceMockMvc
            .perform(get(ENTITY_API_URL + "/count?sort=id,desc&" + filter))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(content().string("0"));
    }

    @Test
    @Transactional
    void getNonExistingGranthiPortalPreference() throws Exception {
        // Get the granthiPortalPreference
        restGranthiPortalPreferenceMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingGranthiPortalPreference() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the granthiPortalPreference
        GranthiPortalPreference updatedGranthiPortalPreference = granthiPortalPreferenceRepository
            .findById(granthiPortalPreference.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedGranthiPortalPreference are not directly saved in db
        em.detach(updatedGranthiPortalPreference);
        updatedGranthiPortalPreference
            .loginEmail(UPDATED_LOGIN_EMAIL)
            .allowEmailNotification(UPDATED_ALLOW_EMAIL_NOTIFICATION)
            .allowSmsNotification(UPDATED_ALLOW_SMS_NOTIFICATION)
            .allowWhatsappNotification(UPDATED_ALLOW_WHATSAPP_NOTIFICATION)
            .showUpcomingPayments(UPDATED_SHOW_UPCOMING_PAYMENTS)
            .notes(UPDATED_NOTES);
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(updatedGranthiPortalPreference);

        restGranthiPortalPreferenceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, granthiPortalPreferenceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
            )
            .andExpect(status().isOk());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedGranthiPortalPreferenceToMatchAllProperties(updatedGranthiPortalPreference);
    }

    @Test
    @Transactional
    void putNonExistingGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiPortalPreference.setId(longCount.incrementAndGet());

        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGranthiPortalPreferenceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, granthiPortalPreferenceDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiPortalPreference.setId(longCount.incrementAndGet());

        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiPortalPreferenceMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiPortalPreference.setId(longCount.incrementAndGet());

        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiPortalPreferenceMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(granthiPortalPreferenceDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateGranthiPortalPreferenceWithPatch() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the granthiPortalPreference using partial update
        GranthiPortalPreference partialUpdatedGranthiPortalPreference = new GranthiPortalPreference();
        partialUpdatedGranthiPortalPreference.setId(granthiPortalPreference.getId());

        partialUpdatedGranthiPortalPreference
            .allowEmailNotification(UPDATED_ALLOW_EMAIL_NOTIFICATION)
            .allowWhatsappNotification(UPDATED_ALLOW_WHATSAPP_NOTIFICATION)
            .notes(UPDATED_NOTES);

        restGranthiPortalPreferenceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGranthiPortalPreference.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGranthiPortalPreference))
            )
            .andExpect(status().isOk());

        // Validate the GranthiPortalPreference in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGranthiPortalPreferenceUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedGranthiPortalPreference, granthiPortalPreference),
            getPersistedGranthiPortalPreference(granthiPortalPreference)
        );
    }

    @Test
    @Transactional
    void fullUpdateGranthiPortalPreferenceWithPatch() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the granthiPortalPreference using partial update
        GranthiPortalPreference partialUpdatedGranthiPortalPreference = new GranthiPortalPreference();
        partialUpdatedGranthiPortalPreference.setId(granthiPortalPreference.getId());

        partialUpdatedGranthiPortalPreference
            .loginEmail(UPDATED_LOGIN_EMAIL)
            .allowEmailNotification(UPDATED_ALLOW_EMAIL_NOTIFICATION)
            .allowSmsNotification(UPDATED_ALLOW_SMS_NOTIFICATION)
            .allowWhatsappNotification(UPDATED_ALLOW_WHATSAPP_NOTIFICATION)
            .showUpcomingPayments(UPDATED_SHOW_UPCOMING_PAYMENTS)
            .notes(UPDATED_NOTES);

        restGranthiPortalPreferenceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedGranthiPortalPreference.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedGranthiPortalPreference))
            )
            .andExpect(status().isOk());

        // Validate the GranthiPortalPreference in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertGranthiPortalPreferenceUpdatableFieldsEquals(
            partialUpdatedGranthiPortalPreference,
            getPersistedGranthiPortalPreference(partialUpdatedGranthiPortalPreference)
        );
    }

    @Test
    @Transactional
    void patchNonExistingGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiPortalPreference.setId(longCount.incrementAndGet());

        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restGranthiPortalPreferenceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, granthiPortalPreferenceDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiPortalPreference.setId(longCount.incrementAndGet());

        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiPortalPreferenceMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamGranthiPortalPreference() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        granthiPortalPreference.setId(longCount.incrementAndGet());

        // Create the GranthiPortalPreference
        GranthiPortalPreferenceDTO granthiPortalPreferenceDTO = granthiPortalPreferenceMapper.toDto(granthiPortalPreference);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restGranthiPortalPreferenceMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(granthiPortalPreferenceDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the GranthiPortalPreference in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteGranthiPortalPreference() throws Exception {
        // Initialize the database
        insertedGranthiPortalPreference = granthiPortalPreferenceRepository.saveAndFlush(granthiPortalPreference);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the granthiPortalPreference
        restGranthiPortalPreferenceMockMvc
            .perform(delete(ENTITY_API_URL_ID, granthiPortalPreference.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return granthiPortalPreferenceRepository.count();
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

    protected GranthiPortalPreference getPersistedGranthiPortalPreference(GranthiPortalPreference granthiPortalPreference) {
        return granthiPortalPreferenceRepository.findById(granthiPortalPreference.getId()).orElseThrow();
    }

    protected void assertPersistedGranthiPortalPreferenceToMatchAllProperties(GranthiPortalPreference expectedGranthiPortalPreference) {
        assertGranthiPortalPreferenceAllPropertiesEquals(
            expectedGranthiPortalPreference,
            getPersistedGranthiPortalPreference(expectedGranthiPortalPreference)
        );
    }

    protected void assertPersistedGranthiPortalPreferenceToMatchUpdatableProperties(
        GranthiPortalPreference expectedGranthiPortalPreference
    ) {
        assertGranthiPortalPreferenceAllUpdatablePropertiesEquals(
            expectedGranthiPortalPreference,
            getPersistedGranthiPortalPreference(expectedGranthiPortalPreference)
        );
    }
}
