package com.Hotel_booking_backend.Hotel_booking_backend.repository;

import com.Hotel_booking_backend.Hotel_booking_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(String role);
}
