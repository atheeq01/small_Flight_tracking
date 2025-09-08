package com.flight.flight.contoller;


import com.flight.flight.model.Flight;
import com.flight.flight.service.FlightServicesImple;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping
public class Controller {

    private FlightServicesImple flightServicesImple;

    public Controller(FlightServicesImple flightServicesImple) {
        this.flightServicesImple = flightServicesImple;
    }

    @GetMapping("/api/public")
    public ResponseEntity<List<Flight>> getAllFlight(){
        List<Flight> flights =  flightServicesImple.getAllFlight();
        return new ResponseEntity<>(flights, HttpStatus.CREATED);
    }

    @PostMapping("/api/admin")
    public ResponseEntity<String> createFlight(@RequestBody Flight flight){
        String message = flightServicesImple.createFlight(flight);
        return new ResponseEntity<>(message,HttpStatus.CREATED);
    }

    @PutMapping("/api/admin/{FlightID}")
    public ResponseEntity<String> updateFlight(@RequestBody Flight flight,
                                               @PathVariable Long FlightID){
        try {
            String message =flightServicesImple.updateFlightStatus(flight,FlightID);
            return new ResponseEntity<>(message,HttpStatus.OK);
        }catch(ResponseStatusException e){
            return new ResponseEntity<>(e.getMessage(),e.getStatusCode());
        }
    }

    @DeleteMapping("/api/admin/{FLightID}")
    public ResponseEntity<String> deleteFlight(@PathVariable Long FLightID){
        try {
            String message = flightServicesImple.deleteFlight(FLightID);
            return new ResponseEntity<>(message,HttpStatus.OK);
        }catch (ResponseStatusException e){
            return new ResponseEntity<>(e.getMessage(),e.getStatusCode());
        }
    }



}
