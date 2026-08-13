package com.aerometal.myapp.service;

import com.aerometal.myapp.domain.WorkItem;
import com.aerometal.myapp.repository.WorkItemRepository;
import com.aerometal.myapp.service.dto.WorkItemDTO;
import com.aerometal.myapp.service.mapper.WorkItemMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.aerometal.myapp.domain.WorkItem}.
 */
@Service
@Transactional
public class WorkItemService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkItemService.class);

    private final WorkItemRepository workItemRepository;

    private final WorkItemMapper workItemMapper;

    public WorkItemService(WorkItemRepository workItemRepository, WorkItemMapper workItemMapper) {
        this.workItemRepository = workItemRepository;
        this.workItemMapper = workItemMapper;
    }

    /**
     * Save a workItem.
     *
     * @param workItemDTO the entity to save.
     * @return the persisted entity.
     */
    public WorkItemDTO save(WorkItemDTO workItemDTO) {
        LOG.debug("Request to save WorkItem : {}", workItemDTO);
        WorkItem workItem = workItemMapper.toEntity(workItemDTO);
        workItem = workItemRepository.save(workItem);
        return workItemMapper.toDto(workItem);
    }

    /**
     * Update a workItem.
     *
     * @param workItemDTO the entity to save.
     * @return the persisted entity.
     */
    public WorkItemDTO update(WorkItemDTO workItemDTO) {
        LOG.debug("Request to update WorkItem : {}", workItemDTO);
        WorkItem workItem = workItemMapper.toEntity(workItemDTO);
        workItem = workItemRepository.save(workItem);
        return workItemMapper.toDto(workItem);
    }

    /**
     * Partially update a workItem.
     *
     * @param workItemDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<WorkItemDTO> partialUpdate(WorkItemDTO workItemDTO) {
        LOG.debug("Request to partially update WorkItem : {}", workItemDTO);

        return workItemRepository
            .findById(workItemDTO.getId())
            .map(existingWorkItem -> {
                workItemMapper.partialUpdate(existingWorkItem, workItemDTO);

                return existingWorkItem;
            })
            .map(workItemRepository::save)
            .map(workItemMapper::toDto);
    }

    /**
     * Get all the workItems.
     *
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkItemDTO> findAll() {
        LOG.debug("Request to get all WorkItems");
        return workItemRepository.findAll().stream().map(workItemMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one workItem by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<WorkItemDTO> findOne(Long id) {
        LOG.debug("Request to get WorkItem : {}", id);
        return workItemRepository.findById(id).map(workItemMapper::toDto);
    }

    /**
     * Delete the workItem by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete WorkItem : {}", id);
        workItemRepository.deleteById(id);
    }
}
