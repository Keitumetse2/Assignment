/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.airportflight_management;

/**
 *
 * 
 */
import java.util.Scanner;

public class AirportFlight_Management {

    public static void main(String[] args) {
  Scanner input = new Scanner(System.in);
        AirportSystem system = new AirportSystem();

        System.out.println("------------------------------------");
        System.out.println("       Welcome to Airport Booking   ");
        System.out.println("------------------------------------");
        System.out.println("Press 1 to Enter System");

        int enter = input.nextInt();
        input.nextLine();

        if (enter != 1) {
            System.out.println("System closed.");
            return;
        }

        System.out.print("\nHow many tickets would you like to buy: ");
        int tickets = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= tickets; i++) {

            System.out.println("\nPassenger " + i);

            System.out.print("Enter Passenger Name: ");
            String name = input.nextLine();

            // Travel class
            System.out.println("\nSelect Travel Class");
            System.out.println("1. Economy (R1500)");
            System.out.println("2. Business (R4500)");
            System.out.println("3. First (R8000)");

            int classChoice = input.nextInt();
            input.nextLine();
            String travelClass = "";
            switch (classChoice) {
                case 1: 
                    travelClass = "Economy"; 
                    break;
                case 2: 
                    travelClass = "Business";
                    break;
                case 3: 
                    travelClass = "First";
                break;
            }

            // Airline
            System.out.println("\nSelect Airline");
            System.out.println("1. South African Airways");
            System.out.println("2. Emirates");
            System.out.println("3. British Airways");
            System.out.println("4. Qatar Airways");
            System.out.println("5. Lufthansa");

            int airlineChoice = input.nextInt();
            input.nextLine();
            String airline = "";
            String code = "";
            switch (airlineChoice) {
                case 1: 
                    airline = "South African Airways";
                    code = "SA";
                    break;
                case 2:
                    airline = "Emirates"; 
                    code = "EK"; 
                    break;
                case 3: 
                    airline = "British Airways"; 
                    code = "BA";
                    break;
                case 4:
                    airline = "Qatar Airways";
                    code = "QR";
                    break;
                case 5: 
                    airline = "Lufthansa";
                    code = "LH";
                    break;
            }

            // Destination
            System.out.println("\nSelect Destination");
            System.out.println("1. Cape Town");
            System.out.println("2. Durban");
            System.out.println("3. Dubai");
            System.out.println("4. London");
            System.out.println("5. Doha");

            int destChoice = input.nextInt();
            input.nextLine();
            String destination = "";
            switch (destChoice) {
                case 1: 
                    destination = "Cape Town"; 
                    break;
                case 2: 
                    destination = "Durban"; 
                    break;
                case 3: 
                    destination = "Dubai";
                    break;
                case 4: 
                    destination = "London"; 
                    break;
                case 5: 
                    destination = "Doha";
                    break;
            }

            
            system.addFlight(name, airline, code, destination, travelClass);
        }

        System.out.println("\nAll boarding passes generated successfully.");
        system.displayFlightBoard();
    }
}
