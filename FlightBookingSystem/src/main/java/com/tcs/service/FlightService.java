package com.tcs.service;

import com.tcs.model.Flight;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

public interface FlightService {
    List<Flight> searchFlights(String src, String dest, LocalDate travel_date);
    Flight getFlightDetails(String flight_id);

}
