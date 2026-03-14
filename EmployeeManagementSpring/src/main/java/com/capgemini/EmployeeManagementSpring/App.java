package com.capgemini.EmployeeManagementSpring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.EmployeeManagementSpring.service.EmployeeService;

/**
 * Hello world!
 */


public class App {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        EmployeeService service =
                (EmployeeService) context.getBean("employeeService");

        service.addEmployee();
        service.getEmployee();
    }
}