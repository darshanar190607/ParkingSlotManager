package com.example.Parking.slot.Manager.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Parking.slot.Manager.model.User;
public interface UserRepository extends JpaRepository<User, Integer> { }
