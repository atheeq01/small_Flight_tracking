package com.flight.flight.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String airline;
    private String flightNumber;
    private String departure;
    private String destination;
    private String status;


    public Flight(){}

    public Flight(Long id, String airline, String flightNumber, String departure, String destination, String status) {
        this.id = id;
        this.airline = airline;
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "\nFlight{" +
                "\nid=" + id +
                ", \nairline='" + airline + '\'' +
                ", \nflightNumber='" + flightNumber + '\'' +
                ", \ndeparture='" + departure + '\'' +
                ", \ndestination='" + destination + '\'' +
                ", \nstatus='" + status + '\'' +
                "\n}";
    }
}
