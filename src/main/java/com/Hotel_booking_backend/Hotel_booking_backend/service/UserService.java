package com.Hotel_booking_backend.Hotel_booking_backend.service;

import com.Hotel_booking_backend.Hotel_booking_backend.model.User;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUserByRole(String role){
        List<User> users = userRepository.findByRole(role);
        return users;
    }
}
