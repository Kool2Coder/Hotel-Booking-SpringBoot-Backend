package com.Hotel_booking_backend.Hotel_booking_backend.service;

import com.Hotel_booking_backend.Hotel_booking_backend.dto.HotelListAndImageDTO;
import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelImages;
import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelList;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.HotelImageRespository;
import com.Hotel_booking_backend.Hotel_booking_backend.repository.HotelListRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class HotelListAndImageService {
    HotelImageRespository hotelImageRespository;
    HotelListRepository hotelListRepository;

    public HotelListAndImageService(HotelImageRespository hotelImageRespository, HotelListRepository hotelListRepository) {
        this.hotelImageRespository = hotelImageRespository;
        this.hotelListRepository = hotelListRepository;
    }
    public List<HotelListAndImageDTO> getAllHotelsWithImages() {
        List<HotelList> hotels = hotelListRepository.findAll();
        List<HotelListAndImageDTO> hotelDTOList = new ArrayList<>();

        for (HotelList hotel : hotels) {
            List<HotelImages> images = hotelImageRespository.findByHotelId(hotel.getHotelId());
            List<String> imageUrls = images.stream()
                    .map(HotelImages::getHotelImagesUrl)
                    .collect(Collectors.toList());

            HotelListAndImageDTO dto = new HotelListAndImageDTO();
            dto.setHotelId(hotel.getHotelId());
            dto.setHotelName(hotel.getHotelName());
            dto.setCity(hotel.getCity());
            dto.setAddress(hotel.getAddress());
            dto.setOwnerId(hotel.getOwnerId());
            dto.setCreatedAt(hotel.getCreatedAt());
            dto.setPrice(hotel.getPrice());
            dto.setDesc(hotel.getDesc());
            dto.setOverview(hotel.getOverview());
            dto.setRating(hotel.getRating());
            dto.setHotelImagesUrl(imageUrls);

            hotelDTOList.add(dto);
        }

        return hotelDTOList;
    }
}
