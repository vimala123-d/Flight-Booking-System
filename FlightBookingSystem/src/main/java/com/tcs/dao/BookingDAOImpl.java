package com.tcs.dao;

import com.tcs.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class BookingDAOImpl implements BookingDAO {
    private ArrayList<Booking> bookings=new ArrayList<>();
    @Override
    public Booking getBookingById(String booking_id) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(booking_id)) {
                return booking;
            }
        }
        return null;
    }
    @Override
    public Booking saveBooking(Booking booking){
        bookings.add(booking);
        return booking;

    }
    @Override
   public void updateBooking(Booking booking){
        for(int i=0;i<bookings.size();i++){
            if(bookings.get(i).getBookingId().equals(booking.getBookingId())){
                bookings.set(i,booking);
            }
        }

    }



}
