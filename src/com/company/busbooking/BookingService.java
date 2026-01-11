package com.company.busbooking;

import java.time.LocalDate;
import java.util.*;

public class BookingService {

    private final BusRepository busRepo;

    public BookingService(BusRepository busRepo) {
        this.busRepo = busRepo;
    }

    public Booking createBooking(Bus bus, LocalDate date,
                                 List<Passenger> passengers, Payment payment) {

        for (Passenger p : passengers) {
            bus.bookSeatForDate(p.getSeatId(), date);
        }

        String ticketId = "TKT-" + UUID.randomUUID().toString().substring(0,8);
        return new Booking(ticketId, bus, date, passengers, payment);
    }
}