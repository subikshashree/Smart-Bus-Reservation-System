package com.company.busbooking;

import java.time.LocalDate;
import java.util.List;

public class Booking {

    private final String ticketId;
    private final Bus bus;
    private final LocalDate travelDate;
    private final List<Passenger> passengers;
    private final Payment payment;

    public Booking(String ticketId, Bus bus, LocalDate date,
                   List<Passenger> passengers, Payment payment) {
        this.ticketId = ticketId;
        this.bus = bus;
        this.travelDate = date;
        this.passengers = passengers;
        this.payment = payment;
    }

    public String getTicketId() { return ticketId; }
    public Bus getBus() { return bus; }
    public LocalDate getTravelDate() { return travelDate; }
    public List<Passenger> getPassengers() { return passengers; }
    public Payment getPayment() { return payment; }
}