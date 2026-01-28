package com.Hotel_booking_backend.Hotel_booking_backend.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "hotels")
public class HotelList {
    @Id
    @Column(name = "id")
    private int hotelId;
    @Column(name = "name")
    private String hotelName;
    @Column(name = "description")
    private String desc;

    private String city;
    private String address;
    @Column(name = "owner_id")
    private int ownerId;
    @Column(name = "created_at")
    private String createdAt;
    private int price;
    private String overview;
    private int rating;

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public HotelList() {
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public int getHotelId() {
        return hotelId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public String getDesc() {
        return desc;
    }

    public String getCity() {
        return city;
    }

    public String getAddress() {
        return address;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public int getPrice() {
        return price;
    }

    public void setHotelId(int hotelId) {
        this.hotelId = hotelId;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public HotelList(int hotelId, String hotelName, String desc, String city, String address, int ownerId, String createdAt, int price, String overview, int rating) {
        this.hotelId = hotelId;
        this.hotelName = hotelName;
        this.desc = desc;
        this.city = city;
        this.address = address;
        this.ownerId = ownerId;
        this.createdAt = createdAt;
        this.price = price;
        this.overview = overview;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "HotelList{" +
                "hotelId=" + hotelId +
                ", hotelName='" + hotelName + '\'' +
                ", desc='" + desc + '\'' +
                ", city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", ownerId=" + ownerId +
                ", createdAt='" + createdAt + '\'' +
                ", price=" + price +
                ", overview='" + overview + '\'' +
                ", rating=" + rating +
                '}';
    }
}
