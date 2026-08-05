package com.jason.demo.rest;

import com.jason.demo.entity.Student;
import com.jason.demo.entity.StudentErrorResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> theStudents;

    // define @PostConstruct to load the student data ... only once!
    // 在初始化的过程中，执行完一个Bean的构造方法后会执行该Bean的@PostConstruct方法（如果有），然后初始化下一个Bean。
    @PostConstruct
    public void loadData(){
        this.theStudents = new ArrayList<Student>();
        theStudents.add(new Student("Poornima" , "Patel"));
        theStudents.add(new Student("Mario" , "Rossi"));
        theStudents.add(new Student("Mary" , "Smith"));
    }

    // define endpoint for "/students" - return all student
    @GetMapping("students")
    public List<Student> getStudents(){
        return this.theStudents;
    }

    // define endpoint or "/student/{studentId}" - return student at index
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId) {

        //check the studentId again list size
        if (studentId >= theStudents.size() || studentId < 0 )
            throw  new StudentNotFoundException("Student Id not found - " + studentId);

        return theStudents.get(studentId);
    }
}
