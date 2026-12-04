/*
 * File: EmployeePayrollAppApplicationTests.java
 * Description: Integration tests verifying that the Spring Boot
 *              application context loads and core beans are registered.
 *
 * Name: Utakarsh Jain
 * Date: 16/11/2026
 */

package com.bridgelabz.employeepayrollapp;

import com.bridgelabz.employeepayrollapp.controller.EmployeePayrollController;
import com.bridgelabz.employeepayrollapp.service.EmployeePayrollService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EmployeePayrollAppApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	// Verify that the Spring application context starts and registers core beans.
	@Test
	void contextLoads() {
		assertNotNull(applicationContext);
		assertNotNull(applicationContext.getBean(EmployeePayrollController.class));
		assertNotNull(applicationContext.getBean(EmployeePayrollService.class));
	}

}
