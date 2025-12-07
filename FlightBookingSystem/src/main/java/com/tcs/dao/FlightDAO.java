package com.tcs.dao;

import com.tcs.model.Flight;

import java.time.LocalDate;
import java.util.List;

public interface FlightDAO {
    public Flight getFlightById(String flight_id);
    public List<Flight> searchFlights(String src, String dest, LocalDate travel_date);
    public void updateFlight(Flight flight);

}
