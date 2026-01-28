package com.Hotel_booking_backend.Hotel_booking_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class BookingDetails {
    @Id
    private int id;
    @Column(name = "user_id")
    private int userId;
    @Column(name = "room_id")
    private int roomId;
    @Column(name = "check_in_date")
    private String checkInDate;
    @Column(name = "check_out_date")
    private String checkOutDate;
    @Column(name = "total_guests")
    private int totalGuest;
    @Column(name = "rooms_booked")
    private int roomsBooked;
    @Column(name = "total_price")
    private float totalPrice;
    private String status;
    @Column(name = "created_at")
    private String createAt= String.valueOf(LocalDateTime.now());

    public BookingDetails() {
    }

    public BookingDetails(int id, int userId, int roomId, String checkInDate, String checkOutDate, int totalGuest, int roomsBooked, float totalPrice, String status, String createAt) {
        this.id = id;
        this.userId = userId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalGuest = totalGuest;
        this.roomsBooked = roomsBooked;
        this.totalPrice = totalPrice;
        this.status = status;
        this.createAt = createAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getRoomId() {
        return roomId;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public int getTotalGuest() {
        return totalGuest;
    }

    public void setTotalGuest(int totalGuest) {
        this.totalGuest = totalGuest;
    }

    public int getRoomsBooked() {
        return roomsBooked;
    }

    public void setRoomsBooked(int roomsBooked) {
        this.roomsBooked = roomsBooked;
    }

    public float getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(float totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

    @Override
    public String toString() {
        return "BookingDetails{" +
                "id=" + id +
                ", userId=" + userId +
                ", roomId=" + roomId +
                ", checkInDate='" + checkInDate + '\'' +
                ", checkOutDate='" + checkOutDate + '\'' +
                ", totalGuest=" + totalGuest +
                ", roomsBooked=" + roomsBooked +
                ", totalPrice=" + totalPrice +
                ", status='" + status + '\'' +
                ", createAt='" + createAt + '\'' +
                '}';
    }
}
