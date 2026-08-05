package com.jason.curddemo;

import com.jason.curddemo.entity.Instructor;
import com.jason.curddemo.entity.InstructorDetail;
import com.jason.curddemo.dao.AppDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CurddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CurddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO) {
		return runner -> {
			//createInstructor(appDAO);
			// findInstructor(appDAO);
			// deleteInstructor(appDAO);
			// findInstructorDetail(appDAO);
			deleteInstructorDetail(appDAO);
		};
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

		int theId = 3;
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
