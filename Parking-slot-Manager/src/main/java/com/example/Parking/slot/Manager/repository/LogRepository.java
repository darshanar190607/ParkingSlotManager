package com.example.Parking.slot.Manager.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.Parking.slot.Manager.model.Log;
public interface LogRepository extends JpaRepository<Log, Integer> {
    List<Log> findByVehicle_VehicleId(int vehicleId);
    Log findBySlot_SlotIdAndStatus(int slotId, String status);
    List<Log> findByStatus(String status);
    List<Log> findAllByOrderByEntryTimeAsc();
    List<Log> findAllByOrderByEntryTimeDesc();
    @Query("SELECT l FROM Log l WHERE l.vehicle.licensePlate LIKE %:licensePlate%")
    List<Log> findByVehicleLicensePlateContaining(@Param("licensePlate") String licensePlate);
}
