/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airportflight_management;

/**
 *
 * 
 */
import java.util.Random;

public class AirportSystem {
    private Flight[] flights = new Flight[100];
    private int count = 0;
    Random rand = new Random();

    // Ticket prices
    public static final double ECONOMY_PRICE = 1500;
    public static final double BUSINESS_PRICE = 4500;
    public static final double FIRST_PRICE = 8000;

    // Random flight number
    public String generateFlightNumber(String code) {
        int number = rand.nextInt(900) + 100;
        return code + number;
    }

    // Random gate (A-E) + number
    public String generateGate() {
        char letter = (char) ('A' + rand.nextInt(5));
        int number = rand.nextInt(9) + 1;
        return "" + letter + number;
    }

    // Random seat (1-30 + A-F)
    public String generateSeat() {
        int row = rand.nextInt(30) + 1;
        char letter = (char) ('A' + rand.nextInt(6));
        return row + "" + letter;
    }

    // Price calculation
    public double calculatePrice(String travelClass) {
        switch (travelClass.toLowerCase()) {
            case "economy": return ECONOMY_PRICE;
            case "business": return BUSINESS_PRICE;
            case "first": return FIRST_PRICE;
            default: return 0;
        }
    }

    // Add flight and print boarding pass
    public void addFlight(String passenger, String airline, String code,
                          String destination, String travelClass) {

        String flightNumber = generateFlightNumber(code);
        String gate = generateGate();
        String seat = generateSeat();
        double price = calculatePrice(travelClass);

        Flight flight = new Flight(passenger, flightNumber, airline,
                destination, travelClass, seat, gate, price);

        flights[count++] = flight;

        flight.printBoardingPass();
    }

    // Display all flights as a Flight Board  (A.I was used for displaying the flight board).
    public void displayFlightBoard() {

        if (count == 0) {
            System.out.println("No flights booked.");
            return;
        }

        System.out.println("\n------------------------------------- FLIGHT BOARD ------------------------------------");
        System.out.printf("%-10s %-20s %-12s %-10s %-15s %-6s %-6s %-8s\n",
                "Flight", "Airline", "Destination", "Class", "Passenger", "Seat", "Gate", "Price");
        System.out.println("------------------------------------------------------------------------------------------------");

        for (int i = 0; i < count; i++) {
            Flight f = flights[i];
            System.out.printf("%-10s %-20s %-12s %-10s %-15s %-6s %-6s R%.0f\n",
                    f.getFlightNumber(),
                    f.getAirline(),
                    f.getDestination(),
                    f.getTravelClass(),
                    f.getPassengerName(),
                    f.getSeat(),
                    f.getGate(),
                    f.getPrice());
        }
        System.out.println("-------------------------------------------\n");
    }
    public Flight[] getFlights() {
        return flights;
    }
  
  } 

