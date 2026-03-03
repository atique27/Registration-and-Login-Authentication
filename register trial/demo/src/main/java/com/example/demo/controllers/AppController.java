package com.example.demo.controllers;

import com.example.demo.entity.User;
import com.example.demo.service.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AppController {

    @Autowired
    ServiceInterface service;
    @GetMapping("/regPage")
    public String openRegnPage(Model model){
        model.addAttribute("user",new User());
                return "register";
    }
    @PostMapping("/register")
    public String submitRegForm(@ModelAttribute("user")User user, Model model){
      Boolean status= service.registerUser(user);
      if(status) {
          model.addAttribute("successMsg","User Added successfully.");
          System.out.println("user added !");}
      else{
          model.addAttribute("errorMsg","Unable to Register due to some error !");
          System.out.println("User unable to add due to some error");}
    return "register";
    }

    @GetMapping("/loginPage")
    public String loginForm(Model model){
        model.addAttribute("user",new User());
        return "login";
    }
    @PostMapping("/submitLogin")
    public String checkLoginData(@ModelAttribute("user")User user, Model model){
        User validUser=service.findEmailandPassword(user.getEmail(), user.getPassword());
        if(validUser!=null){
            return "profile";
        }
        else{
            model.addAttribute("errorMsg","User not found");
            return "login";
        }
    }

}
