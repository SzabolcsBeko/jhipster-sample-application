package com.aerometal.myapp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A WorkItem.
 */
@Entity
@Table(name = "work_item")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class WorkItem implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "work_item_name")
    private String workItemName;

    @Column(name = "work_hour")
    private Integer workHour;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "workItem")
    @Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
    @JsonIgnoreProperties(value = { "workItem" }, allowSetters = true)
    private Set<Employee> employees = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "workItems" }, allowSetters = true)
    private Project project;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public WorkItem id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWorkItemName() {
        return this.workItemName;
    }

    public WorkItem workItemName(String workItemName) {
        this.setWorkItemName(workItemName);
        return this;
    }

    public void setWorkItemName(String workItemName) {
        this.workItemName = workItemName;
    }

    public Integer getWorkHour() {
        return this.workHour;
    }

    public WorkItem workHour(Integer workHour) {
        this.setWorkHour(workHour);
        return this;
    }

    public void setWorkHour(Integer workHour) {
        this.workHour = workHour;
    }

    public Set<Employee> getEmployees() {
        return this.employees;
    }

    public void setEmployees(Set<Employee> employees) {
        if (this.employees != null) {
            this.employees.forEach(i -> i.setWorkItem(null));
        }
        if (employees != null) {
            employees.forEach(i -> i.setWorkItem(this));
        }
        this.employees = employees;
    }

    public WorkItem employees(Set<Employee> employees) {
        this.setEmployees(employees);
        return this;
    }

    public WorkItem addEmployee(Employee employee) {
        this.employees.add(employee);
        employee.setWorkItem(this);
        return this;
    }

    public WorkItem removeEmployee(Employee employee) {
        this.employees.remove(employee);
        employee.setWorkItem(null);
        return this;
    }

    public Project getProject() {
        return this.project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public WorkItem project(Project project) {
        this.setProject(project);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkItem)) {
            return false;
        }
        return getId() != null && getId().equals(((WorkItem) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "WorkItem{" +
            "id=" + getId() +
            ", workItemName='" + getWorkItemName() + "'" +
            ", workHour=" + getWorkHour() +
            "}";
    }
}
