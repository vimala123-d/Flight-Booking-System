package com.tcs.utilityservices;

import com.tcs.model.Booking;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class NotificationService {
    public void sendBookingConfirmation(Booking booking) {
        System.out.println("==============Booking Confirmation================");
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Booking Date: " + booking.getBookingDate());
        System.out.println("Flight: " + booking.getFlight());
        System.out.println("Passenger: " + booking.getPassenger());
        System.out.println("Total Amount: " + booking.getTotalAmount());
        System.out.println("Status: " + booking.getStatus());

    }
    public void sendBookingCancel(Booking booking,double refund) {
        System.out.println("=============Booking Cancelled=============");
        System.out.println("Booking ID: " + booking.getBookingId());
        //System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Booking Date: " + booking.getBookingDate());
        System.out.println("Flight: " + booking.getFlight());
        System.out.println("Passenger: " + booking.getPassenger());
        System.out.println("Total Amount: " + booking.getTotalAmount());
        System.out.println("Status: " + booking.getStatus());
        System.out.println("Refund: " + refund);
    }
}
