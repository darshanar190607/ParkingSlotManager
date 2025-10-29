package com.example.Parking.slot.Manager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Parking.slot.Manager.model.User;
import com.example.Parking.slot.Manager.model.Vehicle;
import com.example.Parking.slot.Manager.repository.UserRepository;
import com.example.Parking.slot.Manager.repository.VehicleRepository;

import java.util.List;

@Service
public class VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private UserRepository userRepository;
    public void addVehicle(int userId, String licensePlate, String type, String modelName) {
        User owner = userRepository.findById(userId).orElse(null);
        if (owner != null) {
            Vehicle vehicle = new Vehicle();
            vehicle.setLicensePlate(licensePlate);
            vehicle.setType(type);
            vehicle.setModel(modelName);
            vehicle.setOwner(owner);
            vehicleRepository.save(vehicle);
        }
    }
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }
    public Vehicle getVehicleById(int vehicleId) {
        return vehicleRepository.findById(vehicleId).orElse(null);
    }
    public List<Vehicle> getVehiclesByUser(User user) {
        return vehicleRepository.findByOwner(user);
    }
    public void deleteVehicle(int id) {
        vehicleRepository.deleteById(id);
    }
}


