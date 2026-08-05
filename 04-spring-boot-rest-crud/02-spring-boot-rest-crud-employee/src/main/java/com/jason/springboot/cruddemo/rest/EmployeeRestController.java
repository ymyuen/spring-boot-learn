package com.jason.springboot.cruddemo.rest;

import com.jason.springboot.cruddemo.dao.EmployeeDAO;
import com.jason.springboot.cruddemo.entity.Employee;
import com.jason.springboot.cruddemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    //inject employee dao
    private EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // expose "/employees" and return a list of employees
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    // add mapping for GET /employees/{employeeId}
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){
        Employee theEmployee = employeeService.findById(employeeId);
        if (theEmployee == null)
            throw  new RuntimeException("Employee id not found - " + employeeId);
        return theEmployee;
    }

    // add mapping for POST /employees
    @PostMapping("/employees")
    public  Employee addEmployee(@RequestBody Employee theEmployee) {

        //also just in case they pass an id in JSON ... set id dto 0
        // this isto force s save of new item ... instead of update

        theEmployee.setId(0);

        Employee dbEmployee = employeeService.save(theEmployee);
        return  dbEmployee;
    }

    //add mapping for /employees - update existing employee
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee) {
        Employee dbEmplopyee = employeeService.save(theEmployee);
        return dbEmplopyee;
    }

    // add mapping for DELETE /employees/{employeeId} - delete employee
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {
        Employee temployee = employeeService.findById(employeeId);
        if (temployee == null)
            throw  new RuntimeException("Employee id not found -" + employeeId);

        employeeService.deletedById(employeeId);
        return "Deleted employee id - " + employeeId;
    }
}
