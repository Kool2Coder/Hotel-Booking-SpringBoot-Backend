package com.Hotel_booking_backend.Hotel_booking_backend.repository;

import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelListRepository extends JpaRepository<HotelList,Long> {
    List<HotelList> findAll();
    HotelList findByHotelId(int HotelId);
}
