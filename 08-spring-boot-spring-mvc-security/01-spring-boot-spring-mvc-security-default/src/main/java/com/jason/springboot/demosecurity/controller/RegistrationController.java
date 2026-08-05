package com.jason.springboot.demosecurity.controller;

import com.jason.springboot.demosecurity.dao.MemberDao;
import com.jason.springboot.demosecurity.entity.Member;
import com.jason.springboot.demosecurity.exception.UserExistingException;
import com.jason.springboot.demosecurity.services.MemberService;
import com.jason.springboot.demosecurity.user.WebUser;
import jakarta.validation.Valid;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    private MemberService memberService;

    private Logger logger = Logger.getLogger(getClass().getName());


    public RegistrationController(MemberService memberService){this.memberService = memberService;}

    @InitBinder
    public void initBinder(WebDataBinder dataBinder){

        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);

        dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
    }

    @GetMapping("/showRegistrationForm")
    public String showRegistrationForm(Model theModel){
        theModel.addAttribute("webUser", new WebUser());

        return "register/registration-form";
    }

    @PostMapping("/processRegistrationForm")
    public String processRegistrationForm(@Valid @ModelAttribute("webUser") WebUser webUser, BindingResult bindingResult, Model theModel) {
        String userName = webUser.getUserName();
        logger.info("Processing registration form for :" + userName);

        // form validation
        if (bindingResult.hasErrors()) {
            return "register/registration-form";
        }
        try {
            memberService.addUser(webUser);
        } catch (UserExistingException ex) {
            theModel.addAttribute("webUser", new WebUser());
            theModel.addAttribute("registrationError" , "User name already exists");
            logger.warning("User name already exists");
            return "register/registration-form";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        logger.info("Successfully create user:"+ userName);
        return "register/registration-confirmation";
    }
}
