/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airportflight_management;

/**
 *
 * 
 */
public class Flight {
private String passengerName;
    private String flightNumber;
    private String airline;
    private String destination;
    private String travelClass;
    private String seat;
    private String gate;
    private double price;

    public Flight(String passengerName, String flightNumber, String airline,
                  String destination, String travelClass, String seat,
                  String gate, double price) {

        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.destination = destination;
        this.travelClass = travelClass;
        this.seat = seat;
        this.gate = gate;
        this.price = price;
    }

    // Boarding pass
    public void printBoardingPass() {
        System.out.println("-------------------------------------------------");
        System.out.println("                 BOARDING PASS                  ");
        System.out.println("-------------------------------------------------");
        System.out.println("Passenger"+" "+ passengerName);
        System.out.println("Airline"+" "+ airline);
        System.out.println("Flight"+" "+ flightNumber);
        System.out.println("Destination"+" "+destination);
        System.out.println("Class"+" "+ travelClass);
        System.out.println("Seat"+" "+ seat);
        System.out.println("Gate"+" "+ gate);
        System.out.println("Price"+ " "+ price);
        System.out.println("-------------------------------------------------\n");
    }

    // Getters for Flight Board
    public String getPassengerName() { 
        return passengerName;
    }
    
    public String getFlightNumber() { 
        return flightNumber; 
    }
    
    public String getAirline() { 
        return airline;
    }
    
    public String getDestination() { 
        return destination;
    }
    
    public String getTravelClass() { 
        return travelClass; 
    }
    
    public String getSeat() {
        return seat; 
    }
    
    public String getGate() { 
        return gate; 
    }
    
    public double getPrice() {
        return price; 
    }
}
