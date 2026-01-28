package com.Hotel_booking_backend.Hotel_booking_backend.service;

import com.Hotel_booking_backend.Hotel_booking_backend.dto.HotelDetailsByID;
import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelImages;
import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelList;
import com.Hotel_booking_backend.Hotel_booking_backend.model.Reviews;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.HotelImageRespository;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.HotelListRepository;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HotelDetailsByIDService {
    ReviewRepository reviewRepository;
    HotelListRepository hotelListRepository;
    HotelImageRespository hotelImageRespository;

    public HotelDetailsByIDService(ReviewRepository reviewRepository, HotelImageRespository hotelImageRespository, HotelListRepository hotelListRepository) {
        this.reviewRepository = reviewRepository;
        this.hotelImageRespository = hotelImageRespository;
        this.hotelListRepository = hotelListRepository;
    }

    public HotelDetailsByID getHotelDetailsById(int Id){
        HotelDetailsByID hotelDetailsByID = new HotelDetailsByID();
        List<Reviews> reviews = reviewRepository.findByHotelId(Id);
        HotelList hotelList = hotelListRepository.findByHotelId(Id);
        List<HotelImages> images = hotelImageRespository.findByHotelId(Id);
        List<String> imageUrls = images.stream()
                .map(HotelImages::getHotelImagesUrl)
                .collect(Collectors.toList());
        hotelDetailsByID.setHotelId(hotelList.getHotelId());
        hotelDetailsByID.setHotelName(hotelList.getHotelName());
        hotelDetailsByID.setDesc(hotelList.getDesc());
        hotelDetailsByID.setCity(hotelList.getCity());
        hotelDetailsByID.setAddress(hotelList.getAddress());
        hotelDetailsByID.setOwnerId(hotelList.getOwnerId());
        hotelDetailsByID.setCreatedAt(hotelList.getCreatedAt());
        hotelDetailsByID.setPrice(hotelList.getPrice());
        hotelDetailsByID.setHotelImagesUrl(imageUrls);
        hotelDetailsByID.setOverView(hotelList.getOverview());
        hotelDetailsByID.setReviews(reviews);
        return hotelDetailsByID;
    }
}
