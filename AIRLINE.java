import java.util.*;

class Flight {
    int flightNo;
    String source, destination, date;
    int seats;
    double price;

    Flight(int flightNo, String source, String destination, String date, int seats, double price) {
        this.flightNo = flightNo;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.seats = seats;
        this.price = price;
    }

    void displayFlight() {
        System.out.println("Flight No: " + flightNo + " | " + source + " -> " + destination + 
                           " | Date: " + date + " | Seats: " + seats + " | Price: " + price);
    }
}

class Passenger {
    String name;
    int age;
    String gender;

    Passenger(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
}

class Booking {
    Flight flight;
    Passenger passenger;
    int bookingId;
    static int counter = 1000;

    Booking(Flight flight, Passenger passenger) {
        this.flight = flight;
        this.passenger = passenger;
        this.bookingId = counter++;
    }

    void displayBooking() {
        System.out.println("Booking ID: " + bookingId + " | Passenger: " + passenger.name +
                " | Flight No: " + flight.flightNo + " | " + flight.source + " -> " + flight.destination +
                " | Date: " + flight.date + " | Price: " + flight.price);
    }
}

public class AIRLINE {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Flight> flights = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        addSampleFlights();
        int choice;
        do {
            System.out.println("\n===== Airline Reservation System =====");
            System.out.println("1. View Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> viewFlights();
                case 2 -> bookTicket();
                case 3 -> viewBookings();
                case 4 -> cancelBooking();
                case 5 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addSampleFlights() {
        flights.add(new Flight(101, "Delhi", "Mumbai", "12-09-2025", 50, 4500));
        flights.add(new Flight(102, "Delhi", "Bangalore", "13-09-2025", 40, 6000));
        flights.add(new Flight(103, "Mumbai", "Chennai", "14-09-2025", 30, 5500));
    }

    static void viewFlights() {
        System.out.println("\n--- Available Flights ---");
        for (Flight f : flights) {
            f.displayFlight();
        }
    }

    static void bookTicket() {
        viewFlights();
        System.out.print("Enter Flight No to book: ");
        int fno = sc.nextInt();
        Flight selectedFlight = null;

        for (Flight f : flights) {
            if (f.flightNo == fno && f.seats > 0) {
                selectedFlight = f;
                break;
            }
        }

        if (selectedFlight == null) {
            System.out.println("Invalid Flight No or No seats available!");
            return;
        }

        sc.nextLine(); // consume newline
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        Passenger p = new Passenger(name, age, gender);
        Booking b = new Booking(selectedFlight, p);
        bookings.add(b);
        selectedFlight.seats--;

        System.out.println("✅ Ticket Booked Successfully!");
        b.displayBooking();
    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No Bookings Found!");
            return;
        }
        System.out.println("\n--- Your Bookings ---");
        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    static void cancelBooking() {
        System.out.print("Enter Booking ID to cancel: ");
        int id = sc.nextInt();
        Booking toRemove = null;

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                toRemove = b;
                b.flight.seats++;
                break;
            }
        }

        if (toRemove != null) {
            bookings.remove(toRemove);
            System.out.println("❌ Booking Cancelled Successfully!");
        } else {
            System.out.println("Booking ID not found!");
        }
    }
}
