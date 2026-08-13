package com.aerometal.myapp.web.rest;

import static com.aerometal.myapp.domain.WorkItemAsserts.*;
import static com.aerometal.myapp.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.aerometal.myapp.IntegrationTest;
import com.aerometal.myapp.domain.WorkItem;
import com.aerometal.myapp.repository.WorkItemRepository;
import com.aerometal.myapp.service.dto.WorkItemDTO;
import com.aerometal.myapp.service.mapper.WorkItemMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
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
 * Integration tests for the {@link WorkItemResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class WorkItemResourceIT {

    private static final String DEFAULT_WORK_ITEM_NAME = "AAAAAAAAAA";
    private static final String UPDATED_WORK_ITEM_NAME = "BBBBBBBBBB";

    private static final Integer DEFAULT_WORK_HOUR = 1;
    private static final Integer UPDATED_WORK_HOUR = 2;

    private static final String ENTITY_API_URL = "/api/work-items";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private WorkItemRepository workItemRepository;

    @Autowired
    private WorkItemMapper workItemMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restWorkItemMockMvc;

    private WorkItem workItem;

    private WorkItem insertedWorkItem;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkItem createEntity() {
        return new WorkItem().workItemName(DEFAULT_WORK_ITEM_NAME).workHour(DEFAULT_WORK_HOUR);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static WorkItem createUpdatedEntity() {
        return new WorkItem().workItemName(UPDATED_WORK_ITEM_NAME).workHour(UPDATED_WORK_HOUR);
    }

    @BeforeEach
    void initTest() {
        workItem = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedWorkItem != null) {
            workItemRepository.delete(insertedWorkItem);
            insertedWorkItem = null;
        }
    }

    @Test
    @Transactional
    void createWorkItem() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);
        var returnedWorkItemDTO = om.readValue(
            restWorkItemMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workItemDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            WorkItemDTO.class
        );

        // Validate the WorkItem in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedWorkItem = workItemMapper.toEntity(returnedWorkItemDTO);
        assertWorkItemUpdatableFieldsEquals(returnedWorkItem, getPersistedWorkItem(returnedWorkItem));

        insertedWorkItem = returnedWorkItem;
    }

    @Test
    @Transactional
    void createWorkItemWithExistingId() throws Exception {
        // Create the WorkItem with an existing ID
        workItem.setId(1L);
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restWorkItemMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workItemDTO)))
            .andExpect(status().isBadRequest());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void getAllWorkItems() throws Exception {
        // Initialize the database
        insertedWorkItem = workItemRepository.saveAndFlush(workItem);

        // Get all the workItemList
        restWorkItemMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(workItem.getId().intValue())))
            .andExpect(jsonPath("$.[*].workItemName").value(hasItem(DEFAULT_WORK_ITEM_NAME)))
            .andExpect(jsonPath("$.[*].workHour").value(hasItem(DEFAULT_WORK_HOUR)));
    }

    @Test
    @Transactional
    void getWorkItem() throws Exception {
        // Initialize the database
        insertedWorkItem = workItemRepository.saveAndFlush(workItem);

        // Get the workItem
        restWorkItemMockMvc
            .perform(get(ENTITY_API_URL_ID, workItem.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(workItem.getId().intValue()))
            .andExpect(jsonPath("$.workItemName").value(DEFAULT_WORK_ITEM_NAME))
            .andExpect(jsonPath("$.workHour").value(DEFAULT_WORK_HOUR));
    }

    @Test
    @Transactional
    void getNonExistingWorkItem() throws Exception {
        // Get the workItem
        restWorkItemMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingWorkItem() throws Exception {
        // Initialize the database
        insertedWorkItem = workItemRepository.saveAndFlush(workItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workItem
        WorkItem updatedWorkItem = workItemRepository.findById(workItem.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedWorkItem are not directly saved in db
        em.detach(updatedWorkItem);
        updatedWorkItem.workItemName(UPDATED_WORK_ITEM_NAME).workHour(UPDATED_WORK_HOUR);
        WorkItemDTO workItemDTO = workItemMapper.toDto(updatedWorkItem);

        restWorkItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workItemDTO))
            )
            .andExpect(status().isOk());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedWorkItemToMatchAllProperties(updatedWorkItem);
    }

    @Test
    @Transactional
    void putNonExistingWorkItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workItem.setId(longCount.incrementAndGet());

        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, workItemDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchWorkItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workItem.setId(longCount.incrementAndGet());

        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkItemMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(workItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamWorkItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workItem.setId(longCount.incrementAndGet());

        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkItemMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(workItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateWorkItemWithPatch() throws Exception {
        // Initialize the database
        insertedWorkItem = workItemRepository.saveAndFlush(workItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workItem using partial update
        WorkItem partialUpdatedWorkItem = new WorkItem();
        partialUpdatedWorkItem.setId(workItem.getId());

        partialUpdatedWorkItem.workItemName(UPDATED_WORK_ITEM_NAME).workHour(UPDATED_WORK_HOUR);

        restWorkItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkItem))
            )
            .andExpect(status().isOk());

        // Validate the WorkItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkItemUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedWorkItem, workItem), getPersistedWorkItem(workItem));
    }

    @Test
    @Transactional
    void fullUpdateWorkItemWithPatch() throws Exception {
        // Initialize the database
        insertedWorkItem = workItemRepository.saveAndFlush(workItem);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the workItem using partial update
        WorkItem partialUpdatedWorkItem = new WorkItem();
        partialUpdatedWorkItem.setId(workItem.getId());

        partialUpdatedWorkItem.workItemName(UPDATED_WORK_ITEM_NAME).workHour(UPDATED_WORK_HOUR);

        restWorkItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedWorkItem.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedWorkItem))
            )
            .andExpect(status().isOk());

        // Validate the WorkItem in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertWorkItemUpdatableFieldsEquals(partialUpdatedWorkItem, getPersistedWorkItem(partialUpdatedWorkItem));
    }

    @Test
    @Transactional
    void patchNonExistingWorkItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workItem.setId(longCount.incrementAndGet());

        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restWorkItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, workItemDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchWorkItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workItem.setId(longCount.incrementAndGet());

        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkItemMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(workItemDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamWorkItem() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        workItem.setId(longCount.incrementAndGet());

        // Create the WorkItem
        WorkItemDTO workItemDTO = workItemMapper.toDto(workItem);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restWorkItemMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(workItemDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the WorkItem in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteWorkItem() throws Exception {
        // Initialize the database
        insertedWorkItem = workItemRepository.saveAndFlush(workItem);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the workItem
        restWorkItemMockMvc
            .perform(delete(ENTITY_API_URL_ID, workItem.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return workItemRepository.count();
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

    protected WorkItem getPersistedWorkItem(WorkItem workItem) {
        return workItemRepository.findById(workItem.getId()).orElseThrow();
    }

    protected void assertPersistedWorkItemToMatchAllProperties(WorkItem expectedWorkItem) {
        assertWorkItemAllPropertiesEquals(expectedWorkItem, getPersistedWorkItem(expectedWorkItem));
    }

    protected void assertPersistedWorkItemToMatchUpdatableProperties(WorkItem expectedWorkItem) {
        assertWorkItemAllUpdatablePropertiesEquals(expectedWorkItem, getPersistedWorkItem(expectedWorkItem));
    }
}
