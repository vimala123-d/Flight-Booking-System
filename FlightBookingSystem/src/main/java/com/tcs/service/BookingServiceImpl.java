package com.tcs.service;

import com.tcs.dao.BookingDAO;
import com.tcs.dao.FlightDAO;
import com.tcs.model.Booking;
import com.tcs.model.Flight;
import com.tcs.model.Passenger;
import com.tcs.utilityservices.FareCalculator;
import com.tcs.utilityservices.NotificationService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {
    FlightDAO flightDAO;
    BookingDAO bookingDAO;
    FareCalculator fareCalculator;
    private NotificationService notificationService;

    public BookingServiceImpl(FlightDAO flightDAO, BookingDAO bookingDAO, FareCalculator fareCalculator, NotificationService notificationService) {
        this.flightDAO = flightDAO;
        this.bookingDAO = bookingDAO;
        this.fareCalculator = fareCalculator;
        this.notificationService = notificationService;
    }

    @Override
    public Booking getBooking(String bookingId) {
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null){
            System.out.println("Booking not found");
            return null;
        }
        if(notificationService!=null){
            notificationService.sendBookingConfirmation(booking);

        }
        return booking;


    }

    @Override
    public Booking createBooking(String flight_id, List<Passenger> passengers) {
        Flight flight = flightDAO.getFlightById(flight_id);
        if (flight == null || Flight.Status.INACTIVE.equals(flight.getStatus())) {
            System.out.println("inactive");
             return null;
        }
        if(!flight.getFlightId().equalsIgnoreCase(flight_id)){
            System.out.println("flight_id not match");
            return null;
        }
        int seatsBook = passengers.size();
        if (flight.getAvailableSeats() < seatsBook) {
            System.out.println("Not enough available seats");
            return null;
        }
        double totalFare = fareCalculator.calculateFare(flight, seatsBook);
        String bookingId = Booking.bookingId + flight_id;
        LocalDate bookingDate = LocalDate.now();
        Booking booking = new Booking(bookingId, flight, passengers, bookingDate,totalFare, Booking.Status.CONFIRMED);
        bookingDAO.saveBooking(booking);
        flight.setAvailableSeats(flight.getAvailableSeats() - seatsBook);
        flightDAO.updateFlight(flight);
//        if(notificationService!=null){
//            notificationService.sendBookingConfirmation(booking);
//        }
        return booking;

    }
    @Override
    public Booking cancelBooking(String bookingId){
        Booking booking = bookingDAO.getBookingById(bookingId);
        if(booking.getStatus().equals(Booking.Status.CANCELLED)){
            System.out.println("Booking Already cancelled");
            return booking;
        }
        if (booking == null){
            System.out.println("Booking not found");
            return null;
        }
        else{
            booking.setStatus(Booking.Status.CANCELLED);
            bookingDAO.updateBooking(booking);
            double refund=booking.getTotalAmount()*0.8;
            Flight flight = booking.getFlight();
            flight.setAvailableSeats(flight.getAvailableSeats()+booking.getPassenger().size());
            if(notificationService!=null){
                notificationService.sendBookingCancel(booking,refund);

            }
            return booking;
        }

    }


}
