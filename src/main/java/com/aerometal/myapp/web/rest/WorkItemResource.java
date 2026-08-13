package com.aerometal.myapp.web.rest;

import com.aerometal.myapp.repository.WorkItemRepository;
import com.aerometal.myapp.service.WorkItemService;
import com.aerometal.myapp.service.dto.WorkItemDTO;
import com.aerometal.myapp.web.rest.errors.BadRequestAlertException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link com.aerometal.myapp.domain.WorkItem}.
 */
@RestController
@RequestMapping("/api/work-items")
public class WorkItemResource {

    private static final Logger LOG = LoggerFactory.getLogger(WorkItemResource.class);

    private static final String ENTITY_NAME = "workItem";

    @Value("${jhipster.clientApp.name:projectWorkItemEmployee}")
    private String applicationName;

    private final WorkItemService workItemService;

    private final WorkItemRepository workItemRepository;

    public WorkItemResource(WorkItemService workItemService, WorkItemRepository workItemRepository) {
        this.workItemService = workItemService;
        this.workItemRepository = workItemRepository;
    }

    /**
     * {@code POST  /work-items} : Create a new workItem.
     *
     * @param workItemDTO the workItemDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new workItemDTO, or with status {@code 400 (Bad Request)} if the workItem has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<WorkItemDTO> createWorkItem(@RequestBody WorkItemDTO workItemDTO) throws URISyntaxException {
        LOG.debug("REST request to save WorkItem : {}", workItemDTO);
        if (workItemDTO.getId() != null) {
            throw new BadRequestAlertException("A new workItem cannot already have an ID", ENTITY_NAME, "idexists");
        }
        workItemDTO = workItemService.save(workItemDTO);
        return ResponseEntity.created(new URI("/api/work-items/" + workItemDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, workItemDTO.getId().toString()))
            .body(workItemDTO);
    }

    /**
     * {@code PUT  /work-items/:id} : Updates an existing workItem.
     *
     * @param id the id of the workItemDTO to save.
     * @param workItemDTO the workItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workItemDTO,
     * or with status {@code 400 (Bad Request)} if the workItemDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the workItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<WorkItemDTO> updateWorkItem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkItemDTO workItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update WorkItem : {}, {}", id, workItemDTO);
        if (workItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        workItemDTO = workItemService.update(workItemDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workItemDTO.getId().toString()))
            .body(workItemDTO);
    }

    /**
     * {@code PATCH  /work-items/:id} : Partial updates given fields of an existing workItem, field will ignore if it is null
     *
     * @param id the id of the workItemDTO to save.
     * @param workItemDTO the workItemDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated workItemDTO,
     * or with status {@code 400 (Bad Request)} if the workItemDTO is not valid,
     * or with status {@code 404 (Not Found)} if the workItemDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the workItemDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<WorkItemDTO> partialUpdateWorkItem(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody WorkItemDTO workItemDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update WorkItem partially : {}, {}", id, workItemDTO);
        if (workItemDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, workItemDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!workItemRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<WorkItemDTO> result = workItemService.partialUpdate(workItemDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, workItemDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /work-items} : get all the Work Items.
     *
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Work Items in body.
     */
    @GetMapping("")
    public List<WorkItemDTO> getAllWorkItems() {
        LOG.debug("REST request to get all WorkItems");
        return workItemService.findAll();
    }

    /**
     * {@code GET  /work-items/:id} : get the "id" workItem.
     *
     * @param id the id of the workItemDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the workItemDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<WorkItemDTO> getWorkItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to get WorkItem : {}", id);
        Optional<WorkItemDTO> workItemDTO = workItemService.findOne(id);
        return ResponseUtil.wrapOrNotFound(workItemDTO);
    }

    /**
     * {@code DELETE  /work-items/:id} : delete the "id" workItem.
     *
     * @param id the id of the workItemDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkItem(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete WorkItem : {}", id);
        workItemService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
