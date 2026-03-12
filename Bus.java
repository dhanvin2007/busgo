
import java.util.*;

class Bus {
    int id;
    String name;
    String from;
    String to;
    int price;
    int seats;

    Bus(int id, String name, String from, String to, int price, int seats) {
        this.id = id;
        this.name = name;
        this.from = from;
        this.to = to;
        this.price = price;
        this.seats = seats;
    }
}

public class BusGoDSA {

    static LinkedList<Bus> buses = new LinkedList<>();        // CO2
    static HashMap<String, String> bookings = new HashMap<>(); // CO4
    static Scanner sc = new Scanner(System.in);

    // CO1: Searching buses
    static void searchBus(String from, String to) {
        System.out.println("\nAvailable Buses:");
        for (Bus b : buses) {
            if (b.from.equalsIgnoreCase(from) && b.to.equalsIgnoreCase(to)) {
                System.out.println(b.id + " | " + b.name + " | Price: ₹" + b.price);
            }
        }
    }

    // CO1: Sorting buses by price
    static void sortBuses() {
        buses.sort(Comparator.comparingInt(b -> b.price));
        System.out.println("\nBuses sorted by price.");
    }

    // CO3: Stack used for seat booking history
    static Stack<Integer> seatStack = new Stack<>();

    static void bookSeat(int busId, String passenger) {
        for (Bus b : buses) {
            if (b.id == busId && b.seats > 0) {
                b.seats--;
                seatStack.push(busId);

                String bookingId = "BG" + new Random().nextInt(9999);
                bookings.put(bookingId, passenger);

                System.out.println("Booking Successful!");
                System.out.println("Booking ID: " + bookingId);
                return;
            }
        }
        System.out.println("No seats available.");
    }

    // CO3: Queue for passenger waiting list
    static Queue<String> waitingList = new LinkedList<>();

    static void addToWaiting(String name) {
        waitingList.add(name);
        System.out.println(name + " added to waiting list.");
    }

    // CO5 & CO6: Main Application
    static void startSystem() {

        while (true) {

            System.out.println("\n==== BusGo Booking System ====");
            System.out.println("1. Search Bus");
            System.out.println("2. Sort Buses by Price");
            System.out.println("3. Book Seat");
            System.out.println("4. View Bookings");
            System.out.println("5. Waiting List");
            System.out.println("6. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("From City: ");
                    String from = sc.nextLine();

                    System.out.print("To City: ");
                    String to = sc.nextLine();

                    searchBus(from, to);
                    break;

                case 2:
                    sortBuses();
                    break;

                case 3:
                    System.out.print("Enter Bus ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Passenger Name: ");
                    String name = sc.nextLine();

                    bookSeat(id, name);
                    break;

                case 4:
                    System.out.println("\nBooking Records:");
                    for (String key : bookings.keySet()) {
                        System.out.println(key + " -> " + bookings.get(key));
                    }
                    break;

                case 5:
                    System.out.print("Enter name for waiting list: ");
                    String w = sc.nextLine();
                    addToWaiting(w);
                    break;

                case 6:
                    System.out.println("Thank you for using BusGo!");
                    return;
            }
        }
    }

    public static void main(String[] args) {

        // Sample bus data
        buses.add(new Bus(1, "Shivneri Express", "Mumbai", "Pune", 650, 40));
        buses.add(new Bus(2, "Deccan Queen", "Mumbai", "Pune", 450, 40));
        buses.add(new Bus(3, "Rajdhani Night", "Delhi", "Agra", 550, 40));
        buses.add(new Bus(4, "Silicon Express", "Bangalore", "Chennai", 1200, 40));

        startSystem();
    }
}
