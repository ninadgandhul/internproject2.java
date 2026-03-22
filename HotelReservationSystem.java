import java.util.*;
import java.io.*;

// Room Class
class Room {
    int roomNumber;
    String type;
    double price;
    boolean isBooked;

    Room(int roomNumber, String type, double price) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isBooked = false;
    }

    void display() {
        System.out.println("Room No: " + roomNumber + 
                           " | Type: " + type + 
                           " | Price: ₹" + price + 
                           " | Status: " + (isBooked ? "Booked" : "Available"));
    }
}

// Booking Class
class Booking {
    String customerName;
    int roomNumber;

    Booking(String customerName, int roomNumber) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
    }

    void display() {
        System.out.println("Customer: " + customerName + 
                           " | Room No: " + roomNumber);
    }
}

// Main Class
public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    // Save bookings to file
    static void saveData() {
        try {
            FileWriter fw = new FileWriter("bookings.txt");
            for (Booking b : bookings) {
                fw.write(b.customerName + "," + b.roomNumber + "\n");
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    // Load bookings from file
    static void loadData() {
        try {
            File file = new File("bookings.txt");
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                bookings.add(new Booking(parts[0], Integer.parseInt(parts[1])));

                // Mark room as booked
                for (Room r : rooms) {
                    if (r.roomNumber == Integer.parseInt(parts[1])) {
                        r.isBooked = true;
                    }
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize Rooms
        rooms.add(new Room(101, "Standard", 1000));
        rooms.add(new Room(102, "Deluxe", 2000));
        rooms.add(new Room(103, "Suite", 3000));
        rooms.add(new Room(104, "Standard", 1000));
        rooms.add(new Room(105, "Deluxe", 2000));

        loadData();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Available Rooms ---");
                    for (Room r : rooms) {
                        if (!r.isBooked) {
                            r.display();
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    String name = sc.next();

                    System.out.print("Enter room number: ");
                    int roomNo = sc.nextInt();

                    boolean found = false;

                    for (Room r : rooms) {
                        if (r.roomNumber == roomNo && !r.isBooked) {

                            System.out.println("Room Price: ₹" + r.price);
                            System.out.print("Proceed to payment? (yes/no): ");
                            String pay = sc.next();

                            if (pay.equalsIgnoreCase("yes")) {
                                r.isBooked = true;
                                bookings.add(new Booking(name, roomNo));
                                System.out.println("Booking Successful!");
                            } else {
                                System.out.println("Payment Cancelled!");
                            }
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Room not available!");
                    }
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int cancelRoom = sc.nextInt();

                    Iterator<Booking> it = bookings.iterator();
                    boolean cancelled = false;

                    while (it.hasNext()) {
                        Booking b = it.next();
                        if (b.roomNumber == cancelRoom) {
                            it.remove();

                            for (Room r : rooms) {
                                if (r.roomNumber == cancelRoom) {
                                    r.isBooked = false;
                                }
                            }

                            System.out.println("Booking Cancelled!");
                            cancelled = true;
                        }
                    }

                    if (!cancelled) {
                        System.out.println("Booking not found!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Booking Details ---");
                    for (Booking b : bookings) {
                        b.display();
                    }
                    break;

                case 5:
                    saveData();
                    System.out.println("Data saved. Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
