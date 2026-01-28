package com.Hotel_booking_backend.Hotel_booking_backend.repository;

import com.Hotel_booking_backend.Hotel_booking_backend.model.BookingDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingDetailsRepository extends JpaRepository<BookingDetails,Long> {

}
