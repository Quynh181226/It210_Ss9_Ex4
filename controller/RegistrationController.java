package com.Ss9.Ex4.controller;

import com.Ss9.Ex4.model.ShopRegistrationForm;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("registrationForm")
public class RegistrationController {

    @ModelAttribute("registrationForm")
    public ShopRegistrationForm setupForm() {
        return new ShopRegistrationForm();
    }

    @GetMapping("/step1")
    public String step1() { return "step1-personal-info"; }

    @PostMapping("/step2")
    public String step2(@ModelAttribute("registrationForm") ShopRegistrationForm form) {

        return "step2-shop-info";
    }

    @PostMapping("/step3")
    public String step3(@ModelAttribute("registrationForm") ShopRegistrationForm form) {
        return "step3-confirm";
    }

    @PostMapping("/complete")
    public String complete(@ModelAttribute("registrationForm") ShopRegistrationForm form, SessionStatus sessionStatus) {
        sessionStatus.setComplete();

        return "success-page";
    }


}