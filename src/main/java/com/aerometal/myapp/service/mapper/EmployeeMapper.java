package com.aerometal.myapp.service.mapper;

import com.aerometal.myapp.domain.Employee;
import com.aerometal.myapp.domain.WorkItem;
import com.aerometal.myapp.service.dto.EmployeeDTO;
import com.aerometal.myapp.service.dto.WorkItemDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Employee} and its DTO {@link EmployeeDTO}.
 */
@Mapper(componentModel = "spring")
public interface EmployeeMapper extends EntityMapper<EmployeeDTO, Employee> {
    @Mapping(target = "workItem", source = "workItem", qualifiedByName = "workItemId")
    EmployeeDTO toDto(Employee s);

    @Named("workItemId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkItemDTO toDtoWorkItemId(WorkItem workItem);
}
