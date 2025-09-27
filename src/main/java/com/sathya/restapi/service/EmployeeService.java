package com.sathya.restapi.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.exceptionhandling.EmployeeNotFoundException;
import com.sathya.restapi.exceptionhandling.IllegalDeptArgumentException;
import com.sathya.restapi.model.EmployeeModel;
import com.sathya.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Save employee to DB and return the saved entity
    public EmployeeModel saveEmployeeData(EmployeeModel employee) {
    	 // Validate department
        String dept = employee.getDept().toUpperCase(); // normalize
        if (!dept.equals("HR") && !dept.equals("DEV") && !dept.equals("TEST")) {
            throw new IllegalDeptArgumentException("Department is not valid. Must be HR, DEV, or TEST.");
        }
        
        
        // Normalize department: first letter capital, rest lowercase
         dept = employee.getDept();
        if (dept != null && !dept.isEmpty()) {
            dept = dept.substring(0, 1).toUpperCase() + dept.substring(1).toLowerCase();
            employee.setDept(dept);
        }
        
        //  Add bonus if salary > 3000
        if (employee.getSalary() > 3000) {
            double newSalary = employee.getSalary() + 10000; // add bonus
            employee.setSalary(newSalary);
        }

        //  Calculate PF 5% of the final salary
        double pf = employee.getSalary() * 0.05; // use updated salary
        employee.setPf(pf); // save PF
        

        //  Calculate Tax 30%
        double tax = employee.getSalary() * 0.30;
        employee.setTax(tax); // save Tax in EmployeeModel
        
        // 2️⃣ Validate gender: only M or F allowed
        String gender = employee.getGender();
        if (gender == null || !(gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F"))) {
            throw new IllegalArgumentException("Gender must be 'M' or 'F'");
        }
        employee.setGender(gender.toUpperCase()); // store as uppercase M or F
 
        
    EmployeeModel employees= employeeRepository.save(employee);
    return (employees);
    }
    public List<EmployeeModel> getEmployee(){
    	List<EmployeeModel> employees=employeeRepository.findAll();
    			return employees;
    }
  

    public EmployeeModel getEmployeeById(Long id) {
        Optional<EmployeeModel> optionalEmployee= employeeRepository.findById(id);
         return optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
       
    }
    public void deleteEmployeeById(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        } else {
            throw new RuntimeException("Employee not found with id: " + id);
        }
    }
    public EmployeeModel updateEmployee(Long id, EmployeeModel updateemployeeData) {
        EmployeeModel existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        // Update fields
        existingEmployee.setName(updateemployeeData.getName());
        existingEmployee.setSalary(updateemployeeData.getSalary());
        existingEmployee.setDept(updateemployeeData.getDept());
        existingEmployee.setGender(updateemployeeData.getGender());

        // Save updated employee
        return employeeRepository.save(existingEmployee);
    }
    public EmployeeModel updateEmployeePartially(Long id, Map<String, Object> updates) {
        EmployeeModel employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        // Loop over fields from request body
        updates.forEach((field, value) -> {
            switch (field) {
                case "name":
                    employee.setName((String) value);
                    break;

                case "dept":
                    String dept = ((String) value).toUpperCase();
                    if (!dept.equals("HR") && !dept.equals("DEV") && !dept.equals("TEST")) {
                        throw new IllegalArgumentException("Invalid department: " + dept);
                    }
                    employee.setDept(dept);
                    break;

                case "salary":
                    double salary = Double.parseDouble(value.toString());
                    if (salary > 3000) {
                        salary += 10000; // bonus
                    }
                    employee.setSalary(salary);
                    // Update PF & Tax
                    employee.setPf(salary * 0.05);
                    employee.setTax(salary * 0.30);
                    break;

                case "gender":
                    String gender = ((String) value).toUpperCase();
                    if (!(gender.equals("M") || gender.equals("F"))) {
                        throw new IllegalArgumentException("Gender must be 'M' or 'F'");
                    }
                    employee.setGender(gender);
                    break;

                default:
                    throw new RuntimeException("Field '" + field + "' is not updatable");
            }
        });

        return employeeRepository.save(employee);
    }
    public List<EmployeeModel> saveAllEmployees(List<EmployeeModel> employees) {

        // ✅ Apply your business logic for each employee before saving
        for (EmployeeModel employee : employees) {
            
            // Normalize department
            String dept = employee.getDept();
            if (dept != null && !dept.isEmpty()) {
                dept = dept.substring(0, 1).toUpperCase() + dept.substring(1).toLowerCase();
                employee.setDept(dept);
            }

            // Bonus if salary > 3000
            if (employee.getSalary() > 3000) {
                double newSalary = employee.getSalary() + 10000;
                employee.setSalary(newSalary);
            }

            // PF 5%
            double pf = employee.getSalary() * 0.05;
            employee.setPf(pf);

            // Tax 30%
            double tax = employee.getSalary() * 0.30;
            employee.setTax(tax);

            // Validate gender
            String gender = employee.getGender();
            if (gender == null || !(gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F"))) {
                throw new IllegalArgumentException("Gender must be 'M' or 'F'");
            }
            employee.setGender(gender.toUpperCase());
        }

        // ✅ Save all employees at once
        return employeeRepository.saveAll(employees);
    }
    // Count employees
    public long countEmployees() {
        long empCount= employeeRepository.count();
        return empCount;
    }
 // delete all employees
    public void deleteAllEmployees() {
        employeeRepository.deleteAll();
    }
  


    
    


}
