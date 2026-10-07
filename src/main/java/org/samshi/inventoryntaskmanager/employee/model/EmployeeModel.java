package org.samshi.inventoryntaskmanager.employee.model;

import org.samshi.inventoryntaskmanager.employee.constant.Department;

import java.time.LocalDate;

public class EmployeeModel {
   private Long id;
   private String firstName;
   private String lastName;


    private String designation;
   private LocalDate joiningDate;
   private Department department;

    public EmployeeModel() {}
    public EmployeeModel(Long id, String firstName, String lastName  ,String designation, LocalDate joiningDate, Department department) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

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

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

}
