package com.afs.parkinglot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingLotTest {

    //Case 1 - Given a parking lot, and a car, When park the car, Then return a parking ticket.
    @Test
    void should_return_ticket_when_park_given_parking_lot_and_car() {
        Car car = new Car("parking number 1");
        ParkingLot parkingLot = new ParkingLot();
        Ticket ticket = parkingLot.park(car);
        Ticket ticketResult = new Ticket(car, 1, parkingLot);
        assertEquals(ticketResult, ticket);
    }


}
