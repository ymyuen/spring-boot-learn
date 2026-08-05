package com.jason.cruddemo;

import com.jason.cruddemo.dao.StudentDAO;
import com.jason.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO) {
		return runner ->{
			//createStudent(studentDAO);
			createMultiStudent(studentDAO);
			//readStudent(studentDAO);
			//queryForStudents(studentDAO);
			//queryForStudentsByLastName(studentDAO);
			//updateStudent(studentDAO);
			//deleteStudent(studentDAO);
			//deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO) {
		System.out.println("Delete all students");
		int numRowsDeleted = studentDAO.deleteAll();
		System.out.println("Deleted row count:" + numRowsDeleted);
	}

	private void deleteStudent(StudentDAO studentDAO) {

		int studentId = 3;
		System.out.println("Deleting student id: " + studentId);
		studentDAO.delete(studentId);
	}

	private void updateStudent(StudentDAO studentDAO) {

		// retrieve student based on the id
		int studentId = 1;
		System.out.println("Getting student with id:  "+ studentId);
		Student myStudent = studentDAO.findById(studentId);

		// change first name to "Scooby"
		System.out.println("Updating student ...");
		myStudent.setFirstName("Scooby");

		// update the student
		studentDAO.update(myStudent);

		//display the updated student
		 System.out.println("update student: " + myStudent);
	}

	private void queryForStudentsByLastName(StudentDAO studentDAO) {
		// get a list of students
		List<Student> theStudents = studentDAO.findByLastName("Doe");
		theStudents.forEach(System.out::println);
	}

	private void queryForStudents(StudentDAO studentDAO) {
		//get a list of student
		List<Student> theStudents = studentDAO.findAll();
		//display list of students
		theStudents.forEach(System.out::println);
	}


	private void readStudent(StudentDAO studentDAO) {
		//create a student object
		System.out.println("create new student object....");
		Student temStudent = new Student("Daffy", "Duck","daffy@luv2code.com");

		//save the student
		System.out.println("saving the student ...");
		studentDAO.save(temStudent);

		//display id of the saved student
		int theId = temStudent.getId();
		System.out.println("Saved the student. Generated id: "+ theId);

		//retrieve student based on the id: primary key
		System.out.println("Retrieving student with id " + theId);
		Student myStudent =  studentDAO.findById(theId);

		//display student
		System.out.println("Found the student:" + myStudent);
	}

	private void createMultiStudent(StudentDAO studentDAO){
		System.out.println("create three new student object ...");
		List<Student> studentList = List.of(
				new Student("John", "Doe", "John@luv2code.com"),
				new Student("Mary", "Public", "Mary@luv2code.com"),
				new Student("Bonita", "Applebum", "Bonita@luv2code.com")
		);

		System.out.println("save student object ....");
		studentList.forEach( student -> {
			studentDAO.save(student);
			System.out.println("Saved student. Generated Id " +student.getId());
		});
	}

	private void createStudent(StudentDAO studentDAO){
		// create the student object
		System.out.println("create new student object ...");
		Student tempStudent = new Student("Paul", "Doe", "paul@luv2code.com");

		// save the student object
		System.out.println("Saving the student");
		studentDAO.save(tempStudent);

		// display id of the saved student
		System.out.println("Saved student. Generated Id " + tempStudent.getId());
	}
}
