package com.tcs.utilityservices;

import com.tcs.model.Flight;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class FareCalculator {
    public double calculateFare(Flight flight,int seatCount) {
        return flight.getBaseFare()*seatCount;
    }
}
