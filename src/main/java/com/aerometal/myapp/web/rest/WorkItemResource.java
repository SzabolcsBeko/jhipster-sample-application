package com.aerometal.myapp.web.rest;

import com.aerometal.myapp.domain.WorkItem;
import com.aerometal.myapp.repository.WorkItemRepository;
import com.aerometal.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.aerometal.myapp.domain.WorkItem}.
 */
@RestController
@RequestMapping("/api/work-items")
@Transactional
public class WorkItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkItemResource.class);

    private static final String ENTITY_NAME = "workItem";

    @Value("${jhipster.clientApp.name:projectWorkItemEmployee}")
    private String applicationName;

    private final WorkItemRepository workItemRepository;

    public WorkItemResource(WorkItemRepository workItemRepository) {
        this.workItemRepository = workItemRepository;
    }

    /**
     * {@code POST  /work-items} : Create a new workItem.
     *
     * @param workItem the workItem to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workItem, or with status {@code 400 (Bad Request)} if the workItem has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkItem> createWorkItem(@RequestBody WorkItem workItem) throws URISyntaxException {
        LOG.debug("REST request to save WorkItem : {}", workItem);
        if (workItem.getId() != null) {
            throw new BadRequestAlertException("A new workItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workItem = workItemRepository.save(workItem);
        return ResponseEntity.created(new URI("/api/work-items/" + workItem.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workItem.getId().toString()))
            .body(workItem);
    }

    /**
     * {@code PUT  /work-items/:id} : Updates an existing workItem.
     *
     * @param id the id of the workItem to save.
     * @param workItem the workItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workItem,
     * or with status {@code 400 (Bad Request)} if the workItem is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkItem> updateWorkItem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkItem workItem
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkItem : {}, {}", id, workItem);
        if (workItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workItem = workItemRepository.save(workItem);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workItem.getId().toString()))
            .body(workItem);
    }

    /**
     * {@code PATCH  /work-items/:id} : Partial updates given fields of an existing workItem, field will ignore if it is null
     *
     * @param id the id of the workItem to save.
     * @param workItem the workItem to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workItem,
     * or with status {@code 400 (Bad Request)} if the workItem is not valid,
     * or with status {@code 404 (Not Found)} if the workItem is not found,
     * or with status {@code 500 (Internal Server Error)} if the workItem couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkItem> partialUpdateWorkItem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkItem workItem
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update WorkItem partially : {}, {}", id, workItem);
        if (workItem.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workItem.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkItem> result = workItemRepository
            .findById(workItem.getId())
            .map(existingWorkItem -> {
                updateIfPresent(existingWorkItem::setWorkItemName, workItem.getWorkItemName());
                updateIfPresent(existingWorkItem::setWorkHour, workItem.getWorkHour());

                return existingWorkItem;
            })
            .map(workItemRepository::save);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workItem.getId().toString())
        );
    }

    /**
     * {@code GET  /work-items} : get all the Work Items.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Items in body.
     */
    @GetMapping("")
    public List<WorkItem> getAllWorkItems() {
        LOG.debug("REST request to get all WorkItems");
        return workItemRepository.findAll();
    }

    /**
     * {@code GET  /work-items/:id} : get the "id" workItem.
     *
     * @param id the id of the workItem to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workItem, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkItem> getWorkItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkItem : {}", id);
        Optional<WorkItem> workItem = workItemRepository.findById(id);
        return ResponseUtil.wrapOrNotFound(workItem);
    }

    /**
     * {@code DELETE  /work-items/:id} : delete the "id" workItem.
     *
     * @param id the id of the workItem to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkItem : {}", id);
        workItemRepository.deleteById(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    private <T> void updateIfPresent(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
