package com.example.Parking.slot.Manager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Parking.slot.Manager.model.Slot;
import com.example.Parking.slot.Manager.repository.SlotRepository;

import java.util.List;

@Service
public class SlotService {
    @Autowired
    private SlotRepository slotRepository;
    public void saveSlot(Slot slot) {
        slotRepository.save(slot);
    }
    
    public List<Slot> getAllSlots() {
        return slotRepository.findAll();
    }
    public Slot getSlotById(int id) {
        return slotRepository.findById(id).orElse(null);
    }

    public List<Slot> getAvailableSlots() {
        return slotRepository.findByStatus("Available");
    }
    public void updateSlotStatus(int slotId, String status) {
        Slot slot = getSlotById(slotId);
        if (slot != null) {
            slot.setStatus(status);
            slotRepository.save(slot);
        }
    }
    public void deleteSlot(int id) {
        slotRepository.deleteById(id);
    }
}

