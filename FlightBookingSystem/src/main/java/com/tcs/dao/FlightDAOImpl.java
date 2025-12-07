package com.tcs.dao;

import com.tcs.model.Flight;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
@Repository
public class FlightDAOImpl implements FlightDAO {
    private List<Flight> flights=new ArrayList<>();
    @PostConstruct
    public void init(){

        Flight flight1=new Flight("F100", "AirABC", "HYD", "BLR",
                LocalDate.of(2025,1,10),
                LocalTime.of(10,0),
                LocalTime.of(13,0),
                2500.0, 100,100, Flight.Status.ACTIVE);
        Flight flight2=new Flight("F101", "AirABC", "HYD", "BLR",
                LocalDate.of(2025,1,10),
                LocalTime.of(11,0),
                LocalTime.of(14,0),
                2000.0, 100,100, Flight.Status.INACTIVE);
        flights.add(flight1);
        flights.add(flight2);
    }
    @Override
    public Flight getFlightById(String flight_id) {
        //ArrayList<Flight> flight=new  ArrayList<>();
        for(Flight flight1:flights){
            if(flight1.getFlightId().equalsIgnoreCase(flight_id)){
                return flight1;

            }
        }
        return null;
    }

    @Override
    public List<Flight> searchFlights(String src, String dest, LocalDate travel_date) {
       List<Flight> res = new ArrayList<>();
               for(Flight f:flights){
                   if(f.getSource().equalsIgnoreCase(src)&&f.getDestination().equalsIgnoreCase(dest)&&f.getDepartureDate().isEqual(travel_date)){
                       res.add(f);
                   }
               }
               if(res.isEmpty()){
                   return null;
               }
               return res;

    }

    @Override
    public void updateFlight(Flight flight) {

    }
}
