package com.example.Parking.slot.Manager.web;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Parking.slot.Manager.model.User;
import com.example.Parking.slot.Manager.service.LogService;
import com.example.Parking.slot.Manager.service.SlotService;
import com.example.Parking.slot.Manager.service.UserService;
import com.example.Parking.slot.Manager.service.VehicleService;

@Controller
public class WebController {

    @Autowired
    private UserService userService;

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private SlotService slotService;

    @Autowired
    private LogService logService;

    // 🏠 HOME PAGE
    @GetMapping("/")
    public String home() {
        return "home";  // loads home.html
    }

    // 👤 USERS PAGE
    @GetMapping("/web/users")
    public String usersPage(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users"; // loads users.html
    }

    @PostMapping("/web/users/add")
    public String addUser(@RequestParam String name,
                          @RequestParam String email,
                          @RequestParam(required = false) String contact) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setContact(contact);
        userService.saveUser(user);
        return "redirect:/web/users";
    }

    // 🚗 VEHICLES PAGE
    @GetMapping("/web/vehicles")
    public String vehiclesPage(Model model) {
        model.addAttribute("vehicles", vehicleService.getAllVehicles());
        return "vehicles"; // loads vehicles.html
    }

    @PostMapping("/web/vehicles/add")
    public String addVehicle(@RequestParam int userId,
                             @RequestParam String licensePlate,
                             @RequestParam(required = false) String type,
                             @RequestParam(required = false) String modelName) {
        vehicleService.addVehicle(userId, licensePlate, type, modelName);
        return "redirect:/web/vehicles";
    }

    // 🅿️ SLOTS PAGE
    @GetMapping("/web/slots")
    public String slotsPage(Model model) {
        model.addAttribute("slots", slotService.getAllSlots());
        return "slots"; // loads slots.html
    }

    @PostMapping("/web/slots/add")
    public String addSlot(@RequestParam String slotNumber,
                          @RequestParam(required = false) String type,
                          @RequestParam(required = false) String floor) {
        com.example.Parking.slot.Manager.model.Slot slot = new com.example.Parking.slot.Manager.model.Slot();
        slot.setSlotNumber(slotNumber);
        slot.setType(type);
        slot.setFloor(floor);
        slot.setStatus("Available");
        slotService.saveSlot(slot);
        return "redirect:/web/slots";
    }

    // 📜 LOGS PAGE
    @GetMapping("/web/logs")
    public String logsPage(Model model) {
        model.addAttribute("logs", logService.getAllLogs());
        return "logs"; // loads logs.html
    }
}
