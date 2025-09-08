package com.afs.parkinglot;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingLotTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStream));
    }

    //Story 1
    //Case 1 - Given a parking lot, and a car, When park the car, Then return a parking ticket.
    @Test
    void should_return_ticket_when_park_given_parking_lot_and_car() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        Ticket ticket = parkingLot.park(car);
        Ticket ticketResult = new Ticket(car, 1, parkingLot);
        assertEquals(ticketResult, ticket);
    }
    //Case 2 - Given a parking lot with a parked car, and a parking ticket, When fetch the car, Then return the parked car.
    @Test
    void should_return_parked_car_when_fetch_given_parking_lot_with_parked_car_and_ticket() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        Ticket ticket = parkingLot.park(car);
        Car fetchedCar = parkingLot.fetch(ticket);
        assertEquals(car, fetchedCar);
    }
    //Case 3 - Given a parking lot with two parked cars, and two parking tickets, When fetch the car twice, Then return the right car with each ticket
    @Test
    void should_return_right_car_when_fetch_twice_given_parking_lot_with_two_parked_cars_and_two_tickets() {
        Car car1 = new Car("parking number 1");
        Car car2 = new Car("parking number 2");
        ParkingLot parkingLot = new ParkingLot();
        Ticket ticket1 = parkingLot.park(car1);
        Ticket ticket2 = parkingLot.park(car2);
        Car fetchedCar1 = parkingLot.fetch(ticket1);
        Car fetchedCar2 = parkingLot.fetch(ticket2);
        assertEquals(car1, fetchedCar1);
        assertEquals(car2, fetchedCar2);
    }
    //Case 4 - Given a parking lot, and a wrong parking ticket, When fetch the car, Then return nothing.
    @Test
    void should_return_nothing_when_fetch_given_parking_lot_and_wrong_ticket() {
        ParkingLot parkingLot = new ParkingLot();
        Ticket wrongTicket = new Ticket(null, 1, parkingLot);
        Car fetchedCar = parkingLot.fetch(wrongTicket);
        assertNull(fetchedCar);
    }
    //Case 5 - Given a parking lot, and a used parking ticket, When fetch the car, Then return nothing.
    @Test
    void should_return_nothing_when_fetch_given_parking_lot_and_used_ticket() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        Ticket ticket = parkingLot.park(car);
        parkingLot.fetch(ticket);
        Car fetchedCar = parkingLot.fetch(ticket);
        assertNull(fetchedCar);
    }
    //Case 6 - Given a parking lot without any position, and a car, When park the car, Then return nothing
    @Test
    void should_return_nothing_when_park_given_parking_lot_without_position_and_car() {
        Car car = new Car("parking number 1");
        Car car2 = new Car("parking number 2");
        Car car3 = new Car("parking number 3");
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.setCapacity(2);
        Ticket ticket = parkingLot.park(car);
        Ticket ticket2 = parkingLot.park(car2);
        Ticket ticket3 = parkingLot.park(car3);
        assertNull(ticket3);
    }
    //Story 2
    @Test
    void should_return_error_message_when_fetch_given_used_ticket() {
        ParkingLot parkingLot = new ParkingLot();
        Car car = new Car("parking number 1");
        Ticket ticket = parkingLot.park(car);
        parkingLot.fetch(ticket);
        parkingLot.fetch(ticket);
        assertTrue(outputStream.toString().contains("Unrecognized parking ticket."));
    }
    @Test
    void should_return_error_message_when_fetch_given_wrong_ticket() {
        ParkingLot parkingLot = new ParkingLot();
        Car car = new Car("parking number 1");
        Ticket wrongTicket = new Ticket(null, 2, parkingLot);
        parkingLot.fetch(wrongTicket);
        assertTrue(outputStream.toString().contains("Unrecognized parking ticket."));
    }

    @Test
    void should_return_error_message_when_park_without_position() {
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.setCapacity(0);
        Car car = new Car("parking number 1");
        parkingLot.park(car);
        assertTrue(outputStream.toString().contains("No available position."));
    }

    //Story 3
    @Test
    void should_return_ticket_when_standard_parking_boy_parks_car() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        StandardParkingBoy parkingBoy = new StandardParkingBoy(Arrays.asList(parkingLot));
        Ticket ticket = parkingBoy.park(car);
        assertNotNull(ticket);
    }
    @Test
    void should_return_car_when_standard_parking_boy_fetches_with_valid_ticket() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        StandardParkingBoy parkingBoy = new StandardParkingBoy(Arrays.asList(parkingLot));
        Ticket ticket = parkingBoy.park(car);
        Car fetchedCar = parkingBoy.fetch(ticket);
        assertEquals(car, fetchedCar);
    }
    @Test
    void should_return_error_message_when_standard_parking_boy_fetches_with_used_ticket() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        StandardParkingBoy parkingBoy = new StandardParkingBoy(Arrays.asList(parkingLot));
        Ticket ticket = parkingBoy.park(car);
        parkingBoy.fetch(ticket);
        parkingBoy.fetch(ticket);
        assertTrue(outputStream.toString().contains("Unrecognized parking ticket."));
    }

    // Story 4
    @Test
    void should_park_to_second_parking_lot_when_first_is_full() {
        ParkingLot parkingLot1 = new ParkingLot();
        parkingLot1.setCapacity(1);
        ParkingLot parkingLot2 = new ParkingLot();
        parkingLot2.setCapacity(1);
        StandardParkingBoy parkingBoy = new StandardParkingBoy(Arrays.asList(parkingLot1, parkingLot2));
        Car car1 = new Car("parking number 1");
        Car car2 = new Car("parking number 2");
        Ticket ticket1 = parkingBoy.park(car1);
        Ticket ticket2 = parkingBoy.park(car2);
        assertNotNull(ticket1);
        assertNotNull(ticket2);
        assertEquals(car1, parkingBoy.fetch(ticket1));
        assertEquals(car2, parkingBoy.fetch(ticket2));
    }

}




