package com.jason.springboot.cruddemo.dao;

import com.jason.springboot.cruddemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOJpaImpl implements  EmployeeDAO{

    //define field for entityManager
    private  EntityManager entityManager;

    @Autowired
    public EmployeeDAOJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {
        //create a
        TypedQuery<Employee> theQuery = entityManager.createQuery("FROM Employee", Employee.class);
        //execute query and get result
        List<Employee> employees = theQuery.getResultList();
        // return and results
        return employees;
    }

    @Override
    public Employee findById(int theId) {
        // get employee
        Employee theEmployee = entityManager.find(Employee.class, theId);
        //return employee
        return theEmployee;
    }

    @Override
    public Employee save(Employee theEmployee) {
        //save employee
        Employee dbEmployee = entityManager.merge(theEmployee);
        // update or create employee
        // if id == 0 : create db employee
        // if id != 0 : update db employee
        return dbEmployee;
    }

    @Override
    public void deletedById(int theId) {
        //find employee by id
        Employee theEmployee = entityManager.find(Employee.class, theId);
        //remove the Employee
        entityManager.remove(theEmployee);
    }
}
