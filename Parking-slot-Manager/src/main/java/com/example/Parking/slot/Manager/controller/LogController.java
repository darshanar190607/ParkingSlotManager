package com.example.Parking.slot.Manager.controller;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.Parking.slot.Manager.service.LogService;

import java.util.List;
import com.example.Parking.slot.Manager.model.Log;



@Controller
@RequestMapping("/logs")
public class LogController {

    @Autowired
    private LogService logService;

    // Display all parking logs with optional filtering, sorting, and searching
    @GetMapping
    public String logsPage(Model model,
                           @RequestParam(required = false) String status,
                           @RequestParam(required = false) String sort,
                           @RequestParam(required = false) String search) {
        List<Log> logs;

        if (search != null && !search.trim().isEmpty()) {
            logs = logService.searchLogsByLicensePlate(search.trim());
        } else if (status != null && !status.isEmpty()) {
            logs = logService.getLogsByStatus(status);
        } else if ("asc".equals(sort)) {
            logs = logService.getLogsSortedByEntryTime(true);
        } else if ("desc".equals(sort)) {
            logs = logService.getLogsSortedByEntryTime(false);
        } else {
            logs = logService.getAllLogs();
        }

        model.addAttribute("logs", logs);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedSort", sort);
        model.addAttribute("searchQuery", search);
        return "logs"; // loads logs.html
    }
}

