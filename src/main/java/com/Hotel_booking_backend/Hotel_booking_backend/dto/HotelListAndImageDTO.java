package com.Hotel_booking_backend.Hotel_booking_backend.dto;

import com.Hotel_booking_backend.Hotel_booking_backend.model.HotelImages;

import java.util.List;

public class HotelListAndImageDTO {
    private int hotelId;
    private String hotelName;
    private String desc;
    private String city;
    private String address;
    private int ownerId;
    private String createdAt;
    private int price;
    private int id;
    private List<String> hotelImagesUrl;
    private String overview;
    private int rating;

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public HotelListAndImageDTO(int hotelId, String hotelName, String desc, String city, String address, int ownerId, String createdAt, int price, int id, List<String> hotelImagesUrl, String overview, int rating) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.desc = desc;
        this.city = city;
        this.address = address;
        this.ownerId = ownerId;
        this.createdAt = createdAt;
        this.price = price;
        this.id = id;
        this.hotelImagesUrl = hotelImagesUrl;
        this.overview = overview;
        this.rating = rating;
    }

    public HotelListAndImageDTO() {
    }

    public int getHotelId() {
        return hotelId;
    }

    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<String> getHotelImagesUrl() {
        return hotelImagesUrl;
    }

    public void setHotelImagesUrl(List<String> hotelImagesUrl) {
        this.hotelImagesUrl = hotelImagesUrl;
    }

    @Override
    public String toString() {
        return "HotelListAndImageDTO{" +
                "hotelId=" + hotelId +
                ", hotelName='" + hotelName + '\'' +
                ", desc='" + desc + '\'' +
                ", city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", ownerId=" + ownerId +
                ", createdAt='" + createdAt + '\'' +
                ", price=" + price +
                ", id=" + id +
                ", hotelImagesUrl=" + hotelImagesUrl +
                ", overview='" + overview + '\'' +
                ", rating=" + rating +
                '}';
    }
}
