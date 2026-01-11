package com.company.busbooking;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class Bus {

    private final int busId;
    private final String source;
    private final String destination;
    private final int totalSeats;
    private final LocalTime departureTime;
    private final LocalTime arrivalTime;
    private final double farePerSeat;

    private final Map<LocalDate, Set<String>> bookedSeats = new HashMap<>();

    public Bus(int busId, String source, String destination, int totalSeats,
               LocalTime dep, LocalTime arr, double fare) {
        this.busId = busId;
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.departureTime = dep;
        this.arrivalTime = arr;
        this.farePerSeat = fare;
    }

    public boolean isSeatAvailableForDate(String seat, LocalDate date) {
        return !bookedSeats.getOrDefault(date, new HashSet<>()).contains(seat);
    }

    public void bookSeatForDate(String seat, LocalDate date) {
        bookedSeats.putIfAbsent(date, new HashSet<>());
        bookedSeats.get(date).add(seat);
    }

    public int getAvailableSeats(LocalDate date) {
        return totalSeats - bookedSeats.getOrDefault(date, new HashSet<>()).size();
    }

    public List<String> getAvailableSeatList(LocalDate date) {
        List<String> seats = new ArrayList<>();
        for (int i = 1; i <= totalSeats; i++) {
            String s = "S" + i;
            if (isSeatAvailableForDate(s, date)) seats.add(s);
        }
        return seats;
    }

    public int getBusId() { return busId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public double getFarePerSeat() { return farePerSeat; }
}