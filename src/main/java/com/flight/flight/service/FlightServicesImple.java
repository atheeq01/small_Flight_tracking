package com.flight.flight.service;

import com.flight.flight.model.Flight;
import com.flight.flight.repository.FlightRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class FlightServicesImple implements FlightServices{


    @Autowired
    public FlightRepository flightRepository;

    @Override
    public List<Flight> getAllFlight() {
        return flightRepository.findAll();
    }

    @Override
    public String createFlight(Flight flight) {
        flightRepository.save(flight);
        return "Save Successfully..";
    }

    @Override
    public String updateFlightStatus(Flight flight, Long flightId) {
        Flight savedflight = flightRepository.findById(flightId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found..."));
        flight.setId(flightId);
        savedflight=flightRepository.save(flight);
        return "updated successfully"+ savedflight.toString();
    }

    @Override
    public String deleteFlight(Long id) {
        Flight savedflight = flightRepository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Resource not found..."));
        flightRepository.delete(savedflight);
        return "successfully deleted"+savedflight.toString();
    }


}
