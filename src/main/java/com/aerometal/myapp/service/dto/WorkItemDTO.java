package com.aerometal.myapp.service.dto;

import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link com.aerometal.myapp.domain.WorkItem} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkItemDTO implements Serializable {

    private Long id;

    private String workItemName;

    private Integer workHour;

    private ProjectDTO project;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWorkItemName() {
        return workItemName;
    }

    public void setWorkItemName(String workItemName) {
        this.workItemName = workItemName;
    }

    public Integer getWorkHour() {
        return workHour;
    }

    public void setWorkHour(Integer workHour) {
        this.workHour = workHour;
    }

    public ProjectDTO getProject() {
        return project;
    }

    public void setProject(ProjectDTO project) {
        this.project = project;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkItemDTO)) {
            return false;
        }

        WorkItemDTO workItemDTO = (WorkItemDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, workItemDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkItemDTO{" +
            "id=" + getId() +
            ", workItemName='" + getWorkItemName() + "'" +
            ", workHour=" + getWorkHour() +
            ", project=" + getProject() +
            "}";
    }
}
