package com.jason.springboot.demosecurity.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;
import java.util.List;

@Configuration
public class DemoSecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
    // if the passwordEncoder provided , the prefix {bcrypt} is not required anymore.
    // The use of BCryptPasswordEncoder need this Bean also

    // add support for JDBC ... no more hardcoded users :-)
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {
        //return new JdbcUserDetailsManager(dataSource);
        // Tell Spring Security to use JDBC authentication with our data source
        // Spring Security will check the database each time during login


        // We configured Spring Security to use our custom database tables
        // custom table names and column names
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        // define query to retrieve a user by username
        // show how to find users
        // Regular SQL
        // Question mark "?" Parameter  value will be the username from login
        jdbcUserDetailsManager.setUsersByUsernameQuery("select user_id, pw, active from members where user_id=?");


        // define query to retrieve the authorities/roles by username
        // show how to find roles
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("select user_id, role from roles where user_id=?");
        return jdbcUserDetailsManager;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.authorizeHttpRequests(
                configurer -> configurer
                        .requestMatchers("/").hasRole("EMPLOYEE")
                        .requestMatchers("/leaders/**").hasRole("MANAGER")
                        .requestMatchers("/systems/**").hasRole("ADMIN")
                        .requestMatchers("/register/**").permitAll()
                        .anyRequest().authenticated()
                //所有 request 需要授權
        ).formLogin(
                form -> form.loginPage("/showMyLoginPage") //定義客制化 login page
                        .loginProcessingUrl("/authenticateTheUser") // 處理 login API (由 spring security 提供，不用自已寫)
                        .permitAll()//所有人都可以 access login page
        ).logout(LogoutConfigurer::permitAll)//所有人都可以 logout
                .exceptionHandling(
                        configurer -> configurer.accessDeniedPage("/access-denied")
                );
        return httpSecurity.build();
    }

        /*
    @Bean
    public InMemoryUserDetailsManager userDetailsManager(){
       // 建立 in memory  login user detail
        List<UserDetails> userlist = List.of(
                User.builder().username("John").password("{noop}test123").roles("EMPLOYEE").build(),
                User.builder().username("mary").password("{noop}test123").roles("EMPLOYEE", "MANAGER").build(),
                User.builder().username("susan").password("{noop}test123").roles("EMPLOYEE", "MANAGER", "ADMIN").build()
        );

        return new InMemoryUserDetailsManager(userlist);
    }*/

}
