package com.Hotel_booking_backend.Hotel_booking_backend.service;

import com.Hotel_booking_backend.Hotel_booking_backend.model.BookingDetails;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.BookingDetailsRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingDetailsService {

    BookingDetailsRepository bookingDetailsRepository;

    public BookingDetailsService(BookingDetailsRepository bookingDetailsRepository) {
        this.bookingDetailsRepository = bookingDetailsRepository;
    }
    public BookingDetails saveNewBooking(BookingDetails bookingDetails){
        return bookingDetailsRepository.save(bookingDetails);
    }
}
