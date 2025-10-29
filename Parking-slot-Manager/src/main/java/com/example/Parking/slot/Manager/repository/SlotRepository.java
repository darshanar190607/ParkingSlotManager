package com.example.Parking.slot.Manager.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Parking.slot.Manager.model.Slot;
public interface SlotRepository extends JpaRepository<Slot, Integer> {
    List<Slot> findByStatus(String status);
}
