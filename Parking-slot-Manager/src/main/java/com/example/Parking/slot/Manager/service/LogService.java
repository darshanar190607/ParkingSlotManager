package com.example.Parking.slot.Manager.service;






import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Parking.slot.Manager.model.Log;
import com.example.Parking.slot.Manager.repository.LogRepository;

import java.util.List;


@Service
public class LogService {

    @Autowired
    private LogRepository logRepository;
    public void saveLog(Log log) {
        logRepository.save(log);
    }

    public List<Log> getAllLogs() {
        return logRepository.findAll();
    }
    public Log findActiveLogBySlot(int slotId) {
        return logRepository.findBySlot_SlotIdAndStatus(slotId, "Occupied");
    }
    public List<Log> getLogsByVehicle(int vehicleId) {
        return logRepository.findByVehicle_VehicleId(vehicleId);
    }

    public List<Log> getLogsByStatus(String status) {
        return logRepository.findByStatus(status);
    }

    public List<Log> getLogsSortedByEntryTime(boolean ascending) {
        if (ascending) {
            return logRepository.findAllByOrderByEntryTimeAsc();
        } else {
            return logRepository.findAllByOrderByEntryTimeDesc();
        }
    }

    public List<Log> searchLogsByLicensePlate(String licensePlate) {
        return logRepository.findByVehicleLicensePlateContaining(licensePlate);
    }
}
