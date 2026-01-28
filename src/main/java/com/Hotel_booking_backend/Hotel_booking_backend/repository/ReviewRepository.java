package com.Hotel_booking_backend.Hotel_booking_backend.repository;

import com.Hotel_booking_backend.Hotel_booking_backend.model.Reviews;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Reviews,Long> {
     List<Reviews> findByHotelId(int HotelId);
}
