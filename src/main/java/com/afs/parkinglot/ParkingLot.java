package com.afs.parkinglot;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.IntStream;

public class ParkingLot {
    private int capacity = 10;
    private Map<Ticket, Car> parkedCars = new HashMap<>();

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public Ticket park(Car car) {
        return IntStream.rangeClosed(1, capacity).boxed()
                .filter(position -> parkedCars.values().stream().noneMatch(parkedCar -> parkedCar.equals(car)))
                .findFirst()
                .map(position -> {
                    Ticket ticket = new Ticket(car, position, this);
                    parkedCars.put(ticket, car);
                    capacity--;
                    return ticket;
                })
                .orElse(null);
    }

    public Car fetch(Ticket ticket) {
        Car car = null;
        if (parkedCars.containsKey(ticket)) {
            car = parkedCars.get(ticket);
            parkedCars.remove(ticket);
            capacity++;
        } else {
            System.out.println("Unrecognized parking ticket.");
        }
        return car;
    }

}
