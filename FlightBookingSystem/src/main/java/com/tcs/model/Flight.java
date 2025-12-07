package com.tcs.model;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
@Component()
public class Flight {
    public enum Status{
        ACTIVE,
        INACTIVE
    }
    private String flightId;
    private String airLineName;
    private String source;
    private String destination;
    private LocalDate departureDate;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private double baseFare;
    private int totalSeats;
    private int availableSeats;
    private  Status status;


    public Flight(){}
    public Flight(String flightId, String airLineName, String source, String destination,LocalDate departureDate,LocalTime departureTime,LocalTime arrivalTime,
                  double baseFare, int totalSeats, int availableSeats, Status status) {
        this.flightId = flightId;
        this.airLineName = airLineName;
        this.source = source;
        this.destination = destination;
        this.departureDate=departureDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.baseFare = baseFare;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.status = status;
    }



    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

    public String getAirLineName() {
        return airLineName;
    }

    public void setAirLineName(String airLineName) {
        this.airLineName = airLineName;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
    public LocalTime getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }
    public LocalTime getArrivalTime() {
        return arrivalTime;
    }
    public void setArrivalTime(LocalTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public double getBaseFare() {
        return baseFare;
    }
    public void setBaseFare(double baseFare) {
        this.baseFare = baseFare;
    }
    public int getTotalSeats() {
        return totalSeats;
    }
    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDate departureDate) {
        this.departureDate = departureDate;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flightId='" + flightId + '\'' +
                ", airLineName='" + airLineName + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", departureDate=" + departureDate +
                ", departureTime=" + departureTime +
                ", arrivalTime=" + arrivalTime +
                ", baseFare=" + baseFare +
                ", totalSeats=" + totalSeats +
                ", availableSeats=" + availableSeats +
                ", Status='" + status + '\'' +
                '}';
    }
}
