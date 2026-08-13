package com.aerometal.myapp.service.mapper;

import com.aerometal.myapp.domain.Project;
import com.aerometal.myapp.service.dto.ProjectDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Project} and its DTO {@link ProjectDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProjectMapper extends EntityMapper<ProjectDTO, Project> {}
