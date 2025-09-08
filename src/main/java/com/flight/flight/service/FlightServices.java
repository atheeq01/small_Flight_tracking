package com.flight.flight.service;


import com.flight.flight.model.Flight;

import java.util.List;


public interface FlightServices {
    List<Flight> getAllFlight();
    String createFlight(Flight flight);
    String updateFlightStatus(Flight flight ,Long id);
    String deleteFlight(Long id);

}
