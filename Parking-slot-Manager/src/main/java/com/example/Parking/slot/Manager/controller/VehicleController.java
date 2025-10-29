package com.example.Parking.slot.Manager.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.Parking.slot.Manager.service.VehicleService;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;
    // Display vehicle page
    @GetMapping
    public String vehiclesPage(Model model) {
        model.addAttribute("vehicles", vehicleService.getAllVehicles());
        return "vehicles"; // loads vehicles.html
    }
    // Add new vehicle
    @PostMapping("/add")
    public String addVehicle(@RequestParam int userId,
                             @RequestParam String licensePlate,
                             @RequestParam(required = false) String type,
                             @RequestParam(required = false) String modelName) {
        vehicleService.addVehicle(userId, licensePlate, type, modelName);
        return "redirect:/vehicles";
    }
    // Delete vehicle (optional)
    @GetMapping("/delete/{id}")
    public String deleteVehicle(@PathVariable int id) {
        vehicleService.deleteVehicle(id);
        return "redirect:/vehicles";
    }
}
