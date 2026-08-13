package com.aerometal.myapp.domain;

import com.aerometal.myapp.domain.enumeration.InspectorSkill;
import com.aerometal.myapp.domain.enumeration.TechnicalSkill;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Employee.
 */
@Entity
@Table(name = "employee")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Employee implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "salary")
    private Float salary;

    @Column(name = "active")
    private Boolean active;

    @Column(name = "work_hours")
    private Integer workHours;

    @Enumerated(EnumType.STRING)
    @Column(name = "tech_skill_set")
    private TechnicalSkill techSkillSet;

    @Enumerated(EnumType.STRING)
    @Column(name = "auth_skill_set")
    private InspectorSkill authSkillSet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnoreProperties(value = { "employees", "project" }, allowSetters = true)
    private WorkItem workItem;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Employee id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public Employee firstName(String firstName) {
        this.setFirstName(firstName);
        return this;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Employee lastName(String lastName) {
        this.setLastName(lastName);
        return this;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public Employee email(String email) {
        this.setEmail(email);
        return this;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public Employee phoneNumber(String phoneNumber) {
        this.setPhoneNumber(phoneNumber);
        return this;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getHireDate() {
        return this.hireDate;
    }

    public Employee hireDate(LocalDate hireDate) {
        this.setHireDate(hireDate);
        return this;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public Float getSalary() {
        return this.salary;
    }

    public Employee salary(Float salary) {
        this.setSalary(salary);
        return this;
    }

    public void setSalary(Float salary) {
        this.salary = salary;
    }

    public Boolean getActive() {
        return this.active;
    }

    public Employee active(Boolean active) {
        this.setActive(active);
        return this;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getWorkHours() {
        return this.workHours;
    }

    public Employee workHours(Integer workHours) {
        this.setWorkHours(workHours);
        return this;
    }

    public void setWorkHours(Integer workHours) {
        this.workHours = workHours;
    }

    public TechnicalSkill getTechSkillSet() {
        return this.techSkillSet;
    }

    public Employee techSkillSet(TechnicalSkill techSkillSet) {
        this.setTechSkillSet(techSkillSet);
        return this;
    }

    public void setTechSkillSet(TechnicalSkill techSkillSet) {
        this.techSkillSet = techSkillSet;
    }

    public InspectorSkill getAuthSkillSet() {
        return this.authSkillSet;
    }

    public Employee authSkillSet(InspectorSkill authSkillSet) {
        this.setAuthSkillSet(authSkillSet);
        return this;
    }

    public void setAuthSkillSet(InspectorSkill authSkillSet) {
        this.authSkillSet = authSkillSet;
    }

    public WorkItem getWorkItem() {
        return this.workItem;
    }

    public void setWorkItem(WorkItem workItem) {
        this.workItem = workItem;
    }

    public Employee workItem(WorkItem workItem) {
        this.setWorkItem(workItem);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Employee)) {
            return false;
        }
        return getId() != null && getId().equals(((Employee) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Employee{" +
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
            "}";
    }
}
