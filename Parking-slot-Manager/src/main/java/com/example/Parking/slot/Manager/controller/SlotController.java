package com.example.Parking.slot.Manager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Parking.slot.Manager.model.Slot;
import com.example.Parking.slot.Manager.model.Log;
import com.example.Parking.slot.Manager.service.LogService;
import com.example.Parking.slot.Manager.service.SlotService;
import com.example.Parking.slot.Manager.service.VehicleService;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/slots")
public class SlotController {

    @Autowired
    private SlotService slotService;

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private LogService logService;

    // Display all slots
    @GetMapping
    public String slotsPage(Model model) {
        model.addAttribute("slots", slotService.getAllSlots());
        return "slots"; // loads slots.html
    }

    // Add new slot
    @PostMapping("/add")
    public String addSlot(@RequestParam String slotNumber,
                          @RequestParam(required = false) String type,
                          @RequestParam(required = false) String floor) {
        Slot slot = new Slot();
        slot.setSlotNumber(slotNumber);
        slot.setType(type);
        slot.setFloor(floor);
        slot.setStatus("Available");
        slotService.saveSlot(slot);
        return "redirect:/slots";
    }

    // Assign slot to a vehicle (optional extension)
    @PostMapping("/assign")
    public String assignSlot(@RequestParam int slotId, @RequestParam int vehicleId) {
        Slot slot = slotService.getSlotById(slotId);
        if (slot != null && slot.getStatus().equalsIgnoreCase("Available")) {
            slot.setStatus("Occupied");
            slotService.saveSlot(slot);

            Log log = new Log();
            log.setSlot(slot);
            log.setVehicle(vehicleService.getVehicleById(vehicleId));
            log.setEntryTime(LocalDateTime.now());
            log.setStatus("Occupied");
            logService.saveLog(log);
        }
        return "redirect:/slots";
    }

    // Release slot (optional extension)
    @PostMapping("/release")
    public String releaseSlot(@RequestParam int slotId) {
        Slot slot = slotService.getSlotById(slotId);
        if (slot != null && slot.getStatus().equalsIgnoreCase("Occupied")) {
            slot.setStatus("Available");
            slotService.saveSlot(slot);

            Log log = logService.findActiveLogBySlot(slotId);
            if (log != null) {
                log.setExitTime(LocalDateTime.now());
                log.setStatus("Completed");
                logService.saveLog(log);
            }
        }
        return "redirect:/slots";
    }

    // Delete slot
    @PostMapping("/delete")
    public String deleteSlot(@RequestParam int slotId) {
        slotService.deleteSlot(slotId);
        return "redirect:/slots";
    }
}
