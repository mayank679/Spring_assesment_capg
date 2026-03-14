package com.capgemini.EmployeeManagementSpring.service;

import com.capgemini.EmployeeManagementSpring.model.Employee;

public class EmployeeServiceImpl implements EmployeeService {

    private Employee employee;

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    @Override
    public void addEmployee() {
        System.out.println("Employee Added Successfully");
        employee.displayEmployee();
    }

    @Override
    public void updateEmployee() {
        System.out.println("Employee Updated Successfully");
    }

    @Override
    public void deleteEmployee() {
        System.out.println("Employee Deleted Successfully");
    }

    @Override
    public void getEmployee() {
        System.out.println("\nThe Employee details are: ");
        employee.displayEmployee();
    }
}
