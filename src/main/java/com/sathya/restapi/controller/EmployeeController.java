package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.model.EmployeeModel;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping("/save")
	public ResponseEntity<EmployeeModel> saveEmployeeData(@Valid @RequestBody EmployeeModel employeeModel){
		EmployeeModel savedEmployeeModel = employeeService.saveEmployeeData(employeeModel);
		return ResponseEntity.status(HttpStatus.CREATED)
				              .header("info", "data saved sucessfully")
				              .body(savedEmployeeModel);
	}
	@GetMapping("/getAll")
	public ResponseEntity<List<EmployeeModel>> getEmployee() {
	    List<EmployeeModel> employees = employeeService.getEmployee();
	    return ResponseEntity
	            .status(HttpStatus.OK)
	            .header("info", "Data retrieved successfully")
	            .body(employees);
	}
	@GetMapping("/greet")
	public String greeting() {
		return "Welcome to rest api classes";
	}
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeModel> getEmployeeById(@PathVariable("id") Long id) {
	    EmployeeModel employee = employeeService.getEmployeeById(id); // call service
	    return ResponseEntity
	            .ok() // shorthand for status 200
	            .header("info", "Employee retrieved successfully")
	            .body(employee);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployeeById(@PathVariable("id") Long id) {
	    employeeService.deleteEmployeeById(id);
	    return ResponseEntity
	            .status(HttpStatus.NO_CONTENT) // 204 No Content (best practice for delete)
	            .header("info", "Employee deleted successfully")
	            .build();
	}
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeModel> updateEmployee(
	        @PathVariable Long id,
	        @RequestBody EmployeeModel updateemployeeData) {

	    EmployeeModel updatedEmployee = employeeService.updateEmployee(id, updateemployeeData);

	    return ResponseEntity
	            .status(HttpStatus.OK)
	            .header("info", "Employee updated successfully")
	            .body(updatedEmployee);
	}
	@PatchMapping("/{id}")
	public ResponseEntity<EmployeeModel> updateEmployeePartially(
	        @PathVariable Long id,
	        @RequestBody Map<String, Object> updates) {

	    EmployeeModel updatedEmployee = employeeService.updateEmployeePartially(id, updates);

	    return ResponseEntity.status(HttpStatus.OK)
	                         .header("info", "Employee updated successfully")
	                         .body(updatedEmployee);
	}
	 @PostMapping("/saveAll")
	    public ResponseEntity<List<@Valid  EmployeeModel>> saveAllEmployees(@RequestBody List<EmployeeModel> employees) {
	        List<EmployeeModel> savedEmployees = employeeService.saveAllEmployees(employees);
	        return ResponseEntity.status(HttpStatus.CREATED)
	                             .header("info", "All employees saved successfully")
	                             .body(savedEmployees);
	    }
	 @GetMapping("/count")
	    public ResponseEntity<Long> getEmployeeCount() {
	        long count = employeeService.countEmployees();
	        return ResponseEntity
	                .status(HttpStatus.OK)
	                .header("info", "Employee count retrieved successfully")
	                .body(count);
	    }
	 @DeleteMapping("/deleteAll")
	    public ResponseEntity<String> deleteAllEmployees() {
	        employeeService.deleteAllEmployees();
	        return ResponseEntity
	                .status(HttpStatus.OK)
	                .header("info", "All employees deleted successfully")
	                .body("All employees deleted successfully");
	    }


	





}
 

