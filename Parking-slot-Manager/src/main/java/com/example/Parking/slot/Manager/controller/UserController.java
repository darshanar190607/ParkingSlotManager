package com.example.Parking.slot.Manager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Parking.slot.Manager.model.User;
import com.example.Parking.slot.Manager.service.UserService;



@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Display user page
    @GetMapping
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users"; // loads users.html
    }

    // Add new user
    @PostMapping("/add")
    public String addUser(@RequestParam String name,
                          @RequestParam String email,
                          @RequestParam(required = false) String contact) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setContact(contact);
        userService.saveUser(user);
        return "redirect:/users";
    }

    // Delete user (optional)
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
}
