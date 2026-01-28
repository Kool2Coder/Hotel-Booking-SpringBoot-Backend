package com.Hotel_booking_backend.Hotel_booking_backend.service;

import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelList;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.HotelListRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class HotelListService {
    HotelListRepository hotelListRepository;

    public HotelListService(HotelListRepository hotelListRepository) {

        this.hotelListRepository = hotelListRepository;
    }
    public List<HotelList> getHotelList(){
        List<HotelList> hotelLists = hotelListRepository.findAll();
        return hotelLists;
    }
}
