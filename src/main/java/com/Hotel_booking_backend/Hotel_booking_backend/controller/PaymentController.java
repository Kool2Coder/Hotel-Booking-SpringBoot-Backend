package com.Hotel_booking_backend.Hotel_booking_backend.controller;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
//@CrossOrigin(origins = "*") // Allow requests from React frontend
public class PaymentController {

    private final RazorpayClient razorpay;

    public PaymentController() throws RazorpayException {
        // Replace with your Razorpay test keys
        this.razorpay = new RazorpayClient("rzp_test_1KHQElxwQasiDL", "dGNKiQGjBxX9ZErPVHaET0o9");
    }

    @PostMapping("/create-order")
    public String createOrder(@RequestBody Map<String, Object> data) throws RazorpayException {
        int amount = (int) data.get("amount"); // amount in paise (e.g. ₹500 = 50000)

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount);
        orderRequest.put("currency", "INR");
        orderRequest.put("payment_capture", 1); // Auto capture
        Order order = razorpay.orders.create(orderRequest);
       // Order order = razorpay.Orders.create(orderRequest);
        return order.toString(); // Send this to frontend
    }
}
