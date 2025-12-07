package com.tcs.service;

import com.tcs.dao.FlightDAO;
import com.tcs.model.Flight;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FlightServiceImpl implements FlightService {
   private FlightDAO flightDAO;
   public FlightServiceImpl(FlightDAO flightDAO) {
        this.flightDAO = flightDAO;
   }
    @Override
    public List<Flight> searchFlights(String src, String dest, LocalDate travel_date){
        return flightDAO.searchFlights(src,dest,travel_date);
    }
    public Flight getFlightDetails(String flight_id){
        return flightDAO.getFlightById(flight_id);
    }
}
