package com.company.busbooking;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class BusRepository {

    private final List<Bus> buses = new ArrayList<>();

    public BusRepository() {
        buses.add(new Bus(101, "Chennai", "Bangalore", 40, LocalTime.of(8,30), LocalTime.of(13,15), 499));
        buses.add(new Bus(102, "Chennai", "Bangalore", 30, LocalTime.of(10,0), LocalTime.of(14,45), 549));
        buses.add(new Bus(103, "Coimbatore", "Madurai", 40, LocalTime.of(7,30), LocalTime.of(11,45), 349));
        buses.add(new Bus(104, "Madurai", "Trichy", 30, LocalTime.of(9,0), LocalTime.of(12,30), 299));
        buses.add(new Bus(105, "Chennai", "Hyderabad", 40, LocalTime.of(13,30), LocalTime.of(14,15), 299));
        buses.add(new Bus(106, "Bangalore", "Chennai", 30, LocalTime.of(12,0), LocalTime.of(16,45), 549));
        buses.add(new Bus(107, "Madurai", "Coimbatore", 40, LocalTime.of(6,30), LocalTime.of(10,45), 349));
        buses.add(new Bus(108, "Hyderabad", "Bangalore", 30, LocalTime.of(9,0), LocalTime.of(12,30), 399));
    }

    public List<Bus> findBuses(String source, String dest, LocalDate date) {
        List<Bus> result = new ArrayList<>();
        for (Bus b : buses) {
            if (b.getSource().equalsIgnoreCase(source) &&
                b.getDestination().equalsIgnoreCase(dest)) {
                result.add(b);
            }
        }
        return result;
    }
}