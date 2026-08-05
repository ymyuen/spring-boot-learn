package com.jason.aopdemo;

import com.jason.aopdemo.dao.AccountDAO;
import com.jason.aopdemo.dao.MembershipDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AopdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(AopdemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AccountDAO accountDAO, MembershipDAO membershipDAO) {
		return runner -> {

			demoTheBeforeAdvice(accountDAO, membershipDAO);
		};
	}

	private void demoTheBeforeAdvice(AccountDAO accountDAO, MembershipDAO membershipDAO) {
		// call the business method
		accountDAO.addAccount(new Account(), true);
		accountDAO.doWork();

		// call the membership business method
		membershipDAO.addAccount();
		membershipDAO.goToSleep();

		//System.out.println("\n Let's call it again !");

		//accountDAO.addAccount();
	}
}
