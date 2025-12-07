package com.tcs.service;

import com.tcs.model.Booking;
import com.tcs.model.Passenger;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface BookingService {
    Booking getBooking(String bookingId);
    Booking cancelBooking(String bookingId);
    Booking createBooking(String flightId, List<Passenger> passengers);


}
