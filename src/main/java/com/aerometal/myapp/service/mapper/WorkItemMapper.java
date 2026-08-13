package com.aerometal.myapp.service.mapper;

import com.aerometal.myapp.domain.Project;
import com.aerometal.myapp.domain.WorkItem;
import com.aerometal.myapp.service.dto.ProjectDTO;
import com.aerometal.myapp.service.dto.WorkItemDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkItem} and its DTO {@link WorkItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkItemMapper extends EntityMapper<WorkItemDTO, WorkItem> {
    @Mapping(target = "project", source = "project", qualifiedByName = "projectId")
    WorkItemDTO toDto(WorkItem s);

    @Named("projectId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    ProjectDTO toDtoProjectId(Project project);
}
