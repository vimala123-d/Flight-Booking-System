package com.tcs.model;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
public class Booking {
    public enum Status { CONFIRMED, CANCELLED }
    public static String bookingId="Book";
    private Flight flight;
    private List<Passenger> passenger;
    private LocalDate bookingDate;
    private double totalAmount;
    private Status status;


    public Booking(){}
    public Booking(String bookingId,Flight flight, List<Passenger> passenger, LocalDate bookingDate, double totalAmount, Status status) {
        this.flight = flight;
        this.passenger = passenger;
        this.bookingDate = bookingDate;
        this.bookingId = bookingId;
        this.totalAmount = totalAmount;
        this.status = status;
    }
    public String getBookingId() {
        return bookingId;
    }
    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }
    public Flight getFlight() {
        return flight;
    }
    public void setFlight(Flight flight) {
        this.flight = flight;
    }
    public List<Passenger> getPassenger() {
        return passenger;
    }
    public void setPassenger(List<Passenger> passenger) {
        this.passenger = passenger;
    }
    public LocalDate getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(LocalDate bookingDate) {
        this.bookingDate = bookingDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "flight=" + flight +
                ", passenger=" + passenger +
                ", bookingDate=" + bookingDate +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                '}';
    }
}
