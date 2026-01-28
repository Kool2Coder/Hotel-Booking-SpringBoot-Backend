package com.Hotel_booking_backend.Hotel_booking_backend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "hotel_images")
public class HotelImages {
    @Id
    private int id;
    @Column(name = "image_url")
    private String hotelImagesUrl;
    @Column(name = "hotel_id")
    private int hotelId;

    public HotelImages(int id, String hotelImagesUrl, int hotelId) {
        this.id = id;
        this.hotelImagesUrl = hotelImagesUrl;
        this.hotelId = hotelId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHotelImagesUrl() {
        return hotelImagesUrl;
    }

    public void setHotelImagesUrl(String hotelImagesUrl) {
        this.hotelImagesUrl = hotelImagesUrl;
    }

    public int getHotelId() {
        return hotelId;
    }

    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }

    @Override
    public String toString() {
        return "HotelImages{" +
                "id=" + id +
                ", hotelImagesUrl='" + hotelImagesUrl + '\'' +
                ", hotelId=" + hotelId +
                '}';
    }

    public HotelImages() {
    }
}
