package com.jason.springboot.cruddemo.dao;

import com.jason.springboot.cruddemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


//@RepositoryRestResource(path = "members")
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // that's it ... no need to write any code LOL!
    // for the update api
    //  ..../employees/{id}
    // for the delete api
    // response:
//    {
//        "firstName": "Leslie",
//            "lastName": "Andrews",
//            "email": "leslie@luv2code.com",
//            "_links": {
//        "self": {
//            "href": "http://localhost:8080/magic-api/employees/1"
//        },
//        "employee": {
//            "href": "http://localhost:8080/magic-api/employees/1"
//        }
//    }
//    }

    // for the list api
    //sort asc and desc
    // http://localhost:8080/magic-api/employees?sort=lastName,desc
    // pagination
    //http://localhost:8080/magic-api/employees?page=0&size=1

}
