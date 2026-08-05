package com.jason.springboot.thy.controller;

import com.jason.springboot.thy.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${languages}")
    private List<String> languages;

    @Value("${systems}")
    private  List<String> systems;

    @GetMapping("/showStudentForm")
    public String showForm(Model theModel){
        // create s student object
        Student theStudent = new Student();

        // add student object to the model
        theModel.addAttribute("student", theStudent);

       // List<String> countries = List.of("Brazil", "France", "Germany", "India");
        theModel.addAttribute("country", this.countries);

       // List<String> favoriteLanguages = List.of("Go" , "Java" , "Python");
        theModel.addAttribute("favoriteLanguage" , this.languages);

       // List<String> favoriteSystems = List.of("Linux","masOS","Microsoft Windows");
        theModel.addAttribute("favoriteSystems", this.systems);
        return "student-form";
    }

    @PostMapping("/processStudentForm")
    public String processForm(@ModelAttribute("student")Student theStudent) {
        //等同於=model.addAttribute("student",theStudent);

        // log the input data
        System.out.println("theStudent: "+ theStudent.getFirstName()+ " " +theStudent.getLastName() );
        return "student-confirmation";
    }
}
