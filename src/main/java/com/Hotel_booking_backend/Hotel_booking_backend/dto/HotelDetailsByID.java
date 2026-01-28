package com.Hotel_booking_backend.Hotel_booking_backend.dto;

import com.Hotel_booking_backend.Hotel_booking_backend.model.Reviews;
import com.Hotel_booking_backend.Hotel_booking_backend.model.RoomDetails;

import java.util.List;

public class HotelDetailsByID {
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
    private String overView;
    private List<RoomDetails> roomDetails;
    private List<Reviews> reviews;

    public HotelDetailsByID() {
    }

    public HotelDetailsByID(int hotelId, String hotelName, String desc, String city, String address, int ownerId, int price, String createdAt, int id, List<String> hotelImagesUrl, String overView, List<RoomDetails> roomDetails, List<Reviews> reviews) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.desc = desc;
        this.city = city;
        this.address = address;
        this.ownerId = ownerId;
        this.price = price;
        this.createdAt = createdAt;
        this.id = id;
        this.hotelImagesUrl = hotelImagesUrl;
        this.overView = overView;
        this.roomDetails = roomDetails;
        this.reviews = reviews;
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

    public String getOverView() {
        return overView;
    }

    public void setOverView(String overView) {
        this.overView = overView;
    }

    public List<RoomDetails> getRoomDetails() {
        return roomDetails;
    }

    public void setRoomDetails(List<RoomDetails> roomDetails) {
        this.roomDetails = roomDetails;
    }

    public List<Reviews> getReviews() {
        return reviews;
    }

    public void setReviews(List<Reviews> reviews) {
        this.reviews = reviews;
    }

    @Override
    public String toString() {
        return "HotelDetailsByID{" +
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
                ", overView='" + overView + '\'' +
                ", roomDetails=" + roomDetails +
                ", reviews=" + reviews +
                '}';
    }
}
