package com.example.Parking.slot.Manager.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class Homecontroller {
    // Home page
    @GetMapping("/home")
    public String homePage() {
        return "home"; // loads home.html
    }
}