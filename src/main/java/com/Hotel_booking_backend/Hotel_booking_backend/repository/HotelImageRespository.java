package com.Hotel_booking_backend.Hotel_booking_backend.repository;

import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelImages;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelImageRespository extends JpaRepository<HotelImages,Long> {
    List<HotelImages> findByHotelId(int HotelId);
}
