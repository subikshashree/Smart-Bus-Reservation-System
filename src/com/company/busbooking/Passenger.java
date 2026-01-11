package com.company.busbooking;

public class Passenger {

    private final String name;
    private final String seatId;

    public Passenger(String name, String seatId) {
        this.name = name;
        this.seatId = seatId;
    }

    public String getName() { return name; }
    public String getSeatId() { return seatId; }
}