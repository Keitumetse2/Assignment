
import com.mycompany.airportflight_management.AirportSystem;
import com.mycompany.airportflight_management.Flight;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * 
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

//(A.I was used to come up with a solution for the unit test and come up with the conclusion for the test)
public class AirportSystemFullTest {
     private AirportSystem system;

    @BeforeEach
    public void setup() {
        system = new AirportSystem();
    }

    @Test
    public void testCalculatePrice() {
        assertEquals(1500, system.calculatePrice("Economy"));
        assertEquals(4500, system.calculatePrice("Business"));
        assertEquals(8000, system.calculatePrice("First"));
        assertEquals(0, system.calculatePrice("InvalidClass"));
    }

    @Test
    public void testGenerateFlightNumber() {
        String code = "SA";
        String flightNumber = system.generateFlightNumber(code);
        assertTrue(flightNumber.startsWith(code));
        assertEquals(5, flightNumber.length());
    }

    @Test
    public void testGenerateGate() {
        String gate = system.generateGate();
        assertTrue(gate.matches("[A-E][1-9]"));
    }

    @Test
    public void testGenerateSeat() {
        String seat = system.generateSeat();
        assertTrue(seat.matches("([1-9]|[1-2][0-9]|30)[A-F]"));
    }

    @Test
    public void testAddFlight() {
        system.addFlight("John Smith", "South African Airways", "SA", "Cape Town", "Business");
        Flight[] flights = system.getFlights();
        Flight f = flights[0];

        assertEquals("John Smith", f.getPassengerName());
        assertEquals("South African Airways", f.getAirline());
        assertEquals("Cape Town", f.getDestination());
        assertEquals("Business", f.getTravelClass());
        assertTrue(f.getFlightNumber().startsWith("SA"));
        assertTrue(f.getGate().matches("[A-E][1-9]"));
        assertTrue(f.getSeat().matches("([1-9]|[1-2][0-9]|30)[A-F]"));
        assertEquals(4500, f.getPrice());
    }
}
