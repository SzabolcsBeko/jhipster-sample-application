package com.aerometal.myapp.service.dto;

import com.aerometal.myapp.domain.enumeration.InspectorSkill;
import com.aerometal.myapp.domain.enumeration.TechnicalSkill;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * A DTO for the {@link com.aerometal.myapp.domain.Employee} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EmployeeDTO implements Serializable {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private LocalDate hireDate;

    private Float salary;

    private Boolean active;

    private Integer workHours;

    private TechnicalSkill techSkillSet;

    private InspectorSkill authSkillSet;

    private WorkItemDTO workItem;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public Float getSalary() {
        return salary;
    }

    public void setSalary(Float salary) {
        this.salary = salary;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getWorkHours() {
        return workHours;
    }

    public void setWorkHours(Integer workHours) {
        this.workHours = workHours;
    }

    public TechnicalSkill getTechSkillSet() {
        return techSkillSet;
    }

    public void setTechSkillSet(TechnicalSkill techSkillSet) {
        this.techSkillSet = techSkillSet;
    }

    public InspectorSkill getAuthSkillSet() {
        return authSkillSet;
    }

    public void setAuthSkillSet(InspectorSkill authSkillSet) {
        this.authSkillSet = authSkillSet;
    }

    public WorkItemDTO getWorkItem() {
        return workItem;
    }

    public void setWorkItem(WorkItemDTO workItem) {
        this.workItem = workItem;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EmployeeDTO)) {
            return false;
        }

        EmployeeDTO employeeDTO = (EmployeeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, employeeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EmployeeDTO{" +
            "id=" + getId() +
            ", firstName='" + getFirstName() + "'" +
            ", lastName='" + getLastName() + "'" +
            ", email='" + getEmail() + "'" +
            ", phoneNumber='" + getPhoneNumber() + "'" +
            ", hireDate='" + getHireDate() + "'" +
            ", salary=" + getSalary() +
            ", active='" + getActive() + "'" +
            ", workHours=" + getWorkHours() +
            ", techSkillSet='" + getTechSkillSet() + "'" +
            ", authSkillSet='" + getAuthSkillSet() + "'" +
            ", workItem=" + getWorkItem() +
            "}";
    }
}
