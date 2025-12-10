package com.tcs.assign.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.tcs.assign.entity.Account;
import com.tcs.assign.entity.User;
import com.tcs.assign.service.UserService;
 
@Controller
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService){ this.userService = userService; }
 
    @GetMapping("/")
    public String index(){ return "redirect:/login"; }
 
    @GetMapping("/register")
    public String showRegisterForm(Model m){
        m.addAttribute("user", new User());
        return "register";
    }
 
    @PostMapping("/register")
    public String register(
    		@RequestParam String name,
    		@RequestParam String email, 
    		@RequestParam String password, Model m){
        Account acct = userService.registerUser(name, email, password);
        m.addAttribute("message", "Registered. Account no: " + acct.getAccountNumber());
        m.addAttribute("accountNumber", acct.getAccountNumber());
        return "register-success";
    }
 
    @GetMapping("/login")
    public String loginForm(){
    	return "login"; }
 
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model){
        try {
            User u = userService.login(email, password);
           
            model.addAttribute("user", u);
            return "home";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            return "login";
        }
    }
}
 