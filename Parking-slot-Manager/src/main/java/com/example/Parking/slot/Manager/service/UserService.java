package com.example.Parking.slot.Manager.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.Parking.slot.Manager.model.User;
import com.example.Parking.slot.Manager.repository.UserRepository;
import java.util.List;
@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    // ✅ Save a new user
    public void saveUser(User user) {
        userRepository.save(user);
    }
    // ✅ Get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    // ✅ Get user by ID
    public User getUserById(int id) {
        return userRepository.findById(id).orElse(null);
    }
    // ✅ Delete user
    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }
}
