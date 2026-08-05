package com.jason.curddemo;

import com.jason.curddemo.entity.*;
import com.jason.curddemo.dao.AppDAO;
import org.hibernate.query.sqm.tree.domain.SqmPluralPartJoin;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CurddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CurddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO) {
		return runner -> {
			//createCourseAndStudent(appDAO);

			//findCourseAndStudents(appDAO);

			//findStudentAndCourses(appDAO);

			// addMoreCoursesForStudent(appDAO);

			// deleteCourse(appDAO);

			deleteStudent(appDAO);
		};
	}

	private void deleteStudent(AppDAO appDAO) {
		int theId = 2 ;

		System.out.println("Deleting student id: " + theId);
		appDAO.deleteStudentById(theId);

		System.out.println("Done !");
	}

	private void addMoreCoursesForStudent(AppDAO appDAO) {

		int theId = 2;
		Student student = appDAO.findStudentAndCoursesByStudentId(theId);

		//create more courses
		List<Course> courseList = List.of(
				new Course("Rubik's Cube - How to Speed Cube"),
				new Course("Atari 2600 - Game Development")
		);

		courseList.forEach(student::addCourse);

		System.out.println("Updating student "+ student);
		System.out.println("associated courses:" + student.getCourses());

		appDAO.update(student);
		System.out.println("Done !");
	}

	private void findStudentAndCourses(AppDAO appDAO) {

		int theId = 2;
		Student tempStudent = appDAO.findStudentAndCoursesByStudentId(theId);

		System.out.println("Loaded student "+ tempStudent);
		System.out.println("Courses  "+tempStudent.getCourses());

		System.out.println("Done !");
	}

	private void findCourseAndStudents(AppDAO appDAO) {

		int theId = 10;
		Course temCourse = appDAO.findCourseAndStudentByCourseId(theId);

		System.out.println("Loaded course:" + temCourse);
		System.out.println("Students: "+ temCourse.getStudents());

		System.out.println("Done!");
	}


	private void createCourseAndStudent(AppDAO appDAO) {
		// create a course
		Course course = new Course("Pacman - How To Score One Million Points");

		// create the student
		List<Student> students = List.of(
				new Student("John","Doe","john@luv2code.com"),
				new Student("Mary","Public","mary@luv2code.com")
		);
		// add students to the course
		students.forEach(course::addStudent);

		// save the course and associated students
		System.out.println("Saving the course: "+ course);
		System.out.println("associated students: "+ course.getStudents());

		appDAO.save(course);
	}

	private void deleteCourseAndReviews(AppDAO appDAO) {

		int theId = 10;

		System.out.println("Deleting course id: "+ theId);

		appDAO.deleteCourseById(theId);

		System.out.println("DONE !");

	}

	private void retrieveCourseAndReviews(AppDAO appDAO) {
		// get the course and reviews
		int theId = 10;
		Course temCourse = appDAO.findCourseAndReviewByCourseId(theId);

		// print the course
		System.out.println(temCourse);

		// print the reviews
		System.out.println(temCourse.getReviews());

		System.out.println("DONE!");
	}

	private void createCourseAndReviews(AppDAO appDAO) {
		// create a course
		Course course = new Course("Pacman - How To Score One Million Points");

		// add some reviews
		List<Review> reviews = List.of(
				new Review("Great course ... loved it!"),
				new Review("Cool course, job well done."),
				new Review("What a dumb course, you are an idiot!")
		);
		reviews.forEach(course::addReview);

		// save the course ... and leverage the cascade all
		System.out.println("Saving the course");
		System.out.println(course);
		System.out.println(course.getReviews());
		appDAO.save(course);
	}

	private void deleteCourse(AppDAO appDAO) {

		int theId = 10;

		System.out.println("Deleting course id: "+ theId);
		appDAO.deleteCourseById(theId);
		System.out.println("Done!");
	}

	private void updateCourse(AppDAO appDAO) {

		int theId = 10;

		// find the course
		System.out.println("Finding course id: "+ theId);
		Course tempCourse = appDAO.findCourseById(theId);

		// update the course
		System.out.println("Updating course id: "+ theId);
		tempCourse.setTitle("Enjoy the Simple Things");

		appDAO.update(tempCourse);

		System.out.println("Done!");
	}

	private void updateInstructor(AppDAO appDAO) {

		int theId = 1;

		//find the instructor
		System.out.println("Finding instructor id: "+ theId);
		Instructor tempInstructor = appDAO.findInstructorById(theId);

		//update the instructor
		System.out.println("Updating instructor id" + theId);
		tempInstructor.setLastName("TESTER");

		appDAO.update(tempInstructor);
		System.out.println("Done");
	}


	private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {
		int theId = 1;

		//find the instructor
		System.out.println("Finding instructor id: "+ theId);
		Instructor instructor = appDAO.findInstructorByIdJoinFetch(theId);

		System.out.println("temInstructor: " + instructor);
		System.out.println("the associated courses: " + instructor.getCourses());

		System.out.println("Done!");
	}

	private void findCoursesForInstructor(AppDAO appDAO) {
		int theId = 2;
		System.out.println("Finding instructor id:"+ theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);
		System.out.println("tempInstructor: " + tempInstructor);

		System.out.println("Finding courses for instructor id: "+ theId);
		//List<Course> courses = appDAO.findCoursesByInstructorId(theId);

		//tempInstructor.setCourses(courses);
		System.out.println("The associated courses: "+ tempInstructor.getCourses());

	}


	private void findInstructorWithCourse(AppDAO appDAO) {
		int theId = 1;
		System.out.println("Finding instructor id:"+ theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);
		System.out.println("tempInstructor: " + tempInstructor);
		System.out.println("the associated courses: " + tempInstructor.getCourses());
	}

	private void createInstructorWithCourses(AppDAO appDAO) {
		// create the instructor
		Instructor tempInstructor = new Instructor("Susan", "Public", "susan.public@luv2code.com");

		// create the instructor detail
		InstructorDetail temInstructorDetail = new InstructorDetail("http://www.youtube.com" , "Video Games");

		// associate the object
		tempInstructor.setInstructorDetail(temInstructorDetail);

		List<Course> courseList = List.of(
				new Course("Air Guitar - The Ultimate Guide"),
				new Course( "The Pinball Masterclass")
		);
		courseList.forEach(tempInstructor::add);

		// save the instructor
		//
		//NOTE: this will ALSO save the courses
		//because of CascadeType.PERSIST
		//
		System.out.println("Saving instructor: " + tempInstructor);
		System.out.println("The courses: " + tempInstructor.getCourses());
		appDAO.save(tempInstructor);
		System.out.println("Done !");
	}

	private void deleteInstructorDetail(AppDAO appDAO) {

		int theId = 4;
		System.out.println("Deleting instructor detail id: "+ theId);
		appDAO.deleteInstructorDetailById(theId);
		System.out.println("Done");
	}

	private void findInstructorDetail(AppDAO appDAO) {
		// get the instructor detail object
		int theId = 2;
		InstructorDetail temInstructorDetail = appDAO.findInstructorDetailById(theId);

		// print the instructor detail
		 System.out.println("tempInstructorDetail: "+ temInstructorDetail);

		// print the associated instructor
		System.out.println("the associated instructor: " +  temInstructorDetail.getInstructor());

		System.out.println("Done ");
	}

	private void deleteInstructor(AppDAO appDAO) {

		int theId = 2;
		System.out.println("Deleting instructor id:"+ theId);

		appDAO.deleteInstructorById(theId);
		System.out.println("Done !");
	}

	private void findInstructor(AppDAO appDAO) {

		int theId = 2;
		System.out.println("Finding instructor id: "+ theId);

		Instructor temInstructor = appDAO.findInstructorById(theId);

		System.out.println("tempInstructor: " + temInstructor);
		System.out.println("the associated instructor only: " + temInstructor.getInstructorDetail());

	}

	private void createInstructor(AppDAO appDAO) {

//		// create the instructor
//		Instructor tempInstructor = new Instructor("Chad", "Darby", "darby@luv2code.com");
//
//		// create the instructor detail
//		InstructorDetail temInstructorDetail = new InstructorDetail("http://www.luv2code.com/youtube" , "Luv 2 code !!!");

		// create the instructor
		Instructor tempInstructor = new Instructor("Madhu", "Patel", "medhu@luv2code.com");

		// create the instructor detail
		InstructorDetail temInstructorDetail = new InstructorDetail("http://www.luv2code.com/youtube" , "Guitar");

		// associate the object
		tempInstructor.setInstructorDetail(temInstructorDetail);

		// save the instructor
		//
		// NOTE: this will ALSO save the detail object
		// because of CascadeType.ALL
		System.out.println("Saving instructor: "+ tempInstructor);
		appDAO.save(tempInstructor);

	}
}
