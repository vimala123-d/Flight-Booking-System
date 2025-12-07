package com.tcs.dao;

import com.tcs.model.Booking;

public interface BookingDAO {
    Booking getBookingById(String booking_id);
    Booking saveBooking(Booking booking);
    void updateBooking(Booking booking);
}
