package com.company.busbooking;

import java.time.LocalDate;
import java.util.*;

public class ConsoleApp {

    private final Scanner scanner = new Scanner(System.in);
    private final BusRepository busRepo = new BusRepository();
    private final BookingService bookingService = new BookingService(busRepo);

    public void start() {
        System.out.println("=== Smart Bus Reservation System (Corporate) ===");

        while (true) {
            try {
                System.out.println("\n1. Search & Book Tickets");
                System.out.println("2. Exit");
                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> searchAndBookFlow();
                    case 2 -> {
                        System.out.println("Application closed.");
                        return;
                    }
                    default -> System.out.println("Invalid option. Try again.");
                }
            } catch (Exception ex) {
                System.out.println("Input error. Please try again.");
            }
        }
    }

    private void searchAndBookFlow() {

        System.out.print("Enter departure city: ");
        String source = scanner.nextLine().trim();

        System.out.print("Enter destination city: ");
        String destination = scanner.nextLine().trim();

        System.out.print("Enter travel date (yyyy-MM-dd): ");
        LocalDate travelDate;
        try {
            travelDate = LocalDate.parse(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid date format.");
            return;
        }

        List<Bus> available = busRepo.findBuses(source, destination, travelDate);

        if (available.isEmpty()) {
            System.out.println("No buses found.");
            return;
        }

        System.out.println("\nAvailable buses:");
        for (int i = 0; i < available.size(); i++) {
            Bus b = available.get(i);
            System.out.printf("%d) BusID:%d | %s->%s | Dep:%s | Arr:%s | Fare:₹%.2f | Seats:%d%n",
                    i + 1, b.getBusId(), b.getSource(), b.getDestination(),
                    b.getDepartureTime(), b.getArrivalTime(),
                    b.getFarePerSeat(), b.getAvailableSeats(travelDate));
        }

        System.out.print("Select bus: ");
        int busChoice = Integer.parseInt(scanner.nextLine().trim());
        Bus bus = available.get(busChoice - 1);

        System.out.println("Available seats: " + bus.getAvailableSeatList(travelDate));

        System.out.print("Enter number of passengers: ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        List<Passenger> passengers = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter seat for Passenger " + i + ": ");
            String seat = scanner.nextLine().trim().toUpperCase();

            if (!bus.isSeatAvailableForDate(seat, travelDate)) {
                System.out.println("Seat already booked.");
                i--;
                continue;
            }

            System.out.print("Enter Passenger Name: ");
            String name = scanner.nextLine().trim();
            passengers.add(new Passenger(name, seat));
        }

        System.out.println("\nSelect Payment Mode:");
        System.out.println("1. UPI");
        System.out.println("2. Credit Card");
        System.out.println("3. Debit Card");
        System.out.println("4. Net Banking");

        int pm = Integer.parseInt(scanner.nextLine().trim());
        PaymentMode mode = PaymentMode.values()[pm - 1];

        Payment payment = new Payment(mode, PaymentStatus.SUCCESS, "TXN-OK");

        Booking booking = bookingService.createBooking(bus, travelDate, passengers, payment);

        if (booking != null) {
            System.out.println("\n========== TICKET DETAILS ==========");
            System.out.println("Ticket ID: " + booking.getTicketId());
            for (Passenger p : booking.getPassengers()) {
                System.out.println(p.getName() + " | Seat: " + p.getSeatId());
            }
            System.out.println("Payment: " + booking.getPayment().getMode());
            System.out.println("Status: CONFIRMED");
            System.out.println("===================================");
        }
    }
}