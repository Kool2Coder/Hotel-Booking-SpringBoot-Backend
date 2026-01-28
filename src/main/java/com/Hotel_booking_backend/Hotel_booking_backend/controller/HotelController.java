package com.Hotel_booking_backend.Hotel_booking_backend.controller;

import com.Hotel_booking_backend.Hotel_booking_backend.dto.HotelDetailsByID;
import com.Hotel_booking_backend.Hotel_booking_backend.dto.HotelListAndImageDTO;
import com.Hotel_booking_backend.Hotel_booking_backend.model.BookingDetails;
import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelList;
import com.Hotel_booking_backend.Hotel_booking_backend.model.User;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.UserRepository;
import com.Hotel_booking_backend.Hotel_booking_backend.service.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HotelController {
    UserService userService;
    HotelListService hotelListService;
    HotelListAndImageService hotelListAndImageService;
    HotelDetailsByIDService hotelDetailsByIDService;
    BookingDetailsService bookingDetailsService;

    public HotelController(UserService userService, HotelListService hotelListService, HotelListAndImageService hotelListAndImageService, HotelDetailsByIDService hotelDetailsByIDService, BookingDetailsService bookingDetailsService) {
        this.userService = userService;
        this.hotelListService = hotelListService;
        this.hotelListAndImageService = hotelListAndImageService;
        this.hotelDetailsByIDService = hotelDetailsByIDService;
        this.bookingDetailsService = bookingDetailsService;
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<User>> getUserByRole(@PathVariable String role){
        List<User> users = userService.getUserByRole(role);
        return ResponseEntity.ok(users);
    }
    @GetMapping("/hotel-booking/hotelList")
    public ResponseEntity<List<HotelList>> getListOfAllHotels(){
        List<HotelList> hotelLists = hotelListService.getHotelList();
        return ResponseEntity.ok(hotelLists);
    }
    @GetMapping("/hotel-booking/hotelListWithImages")
    public ResponseEntity<List<HotelListAndImageDTO>> getAllHotelsWithImages(){
        List<HotelListAndImageDTO> hotelListAndImageDTOList = hotelListAndImageService.getAllHotelsWithImages();
        return ResponseEntity.ok(hotelListAndImageDTOList);
    }
    @GetMapping("/hotel-booking/hotelDetailsById/{hotelId}")
    public ResponseEntity<HotelDetailsByID> getHotelDetailsById(@PathVariable int hotelId){
        HotelDetailsByID hotelDetailsByIDS = new HotelDetailsByID();
        hotelDetailsByIDS = hotelDetailsByIDService.getHotelDetailsById(hotelId);
        return ResponseEntity.ok(hotelDetailsByIDS);
    }
    @PostMapping("/hotel-booking/saveNewBooking")
    public BookingDetails saveNewBooking( @RequestBody BookingDetails bookingDetails){
        return bookingDetailsService.saveNewBooking(bookingDetails);
    }
}
