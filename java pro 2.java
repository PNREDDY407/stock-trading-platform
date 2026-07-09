import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static String[] roomTypes = {"Standard", "Deluxe", "Suite"};
    static double[] roomPrices = {1500.0, 2500.0, 5000.0};
    static boolean[] roomAvailable = {true, true, true};
    static ArrayList<String> bookings = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("==============================");
        System.out.println("   Welcome to Hotel CodeAlpha  ");
        System.out.println("==============================");

        do {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View My Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom(sc);
                    break;
                case 3:
                    cancelBooking(sc);
                    break;
                case 4:
                    viewBookings();
                    break;
                case 5:
                    System.out.println("\nThank you for choosing Hotel CodeAlpha!");
                    System.out.println("Have a great stay. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 5);
    }

    static void viewRooms() {
        System.out.println("\n--- AVAILABLE ROOMS ---");
        System.out.printf("%-5s %-12s %-12s %-12s%n", "No.", "Room Type", "Price/Night", "Status");
        System.out.println("------------------------------------------");
        for (int i = 0; i < roomTypes.length; i++) {
            String status = roomAvailable[i] ? "Available" : "Booked";
            System.out.printf("%-5d %-12s Rs.%-9.0f %-12s%n",
                (i+1), roomTypes[i], roomPrices[i], status);
        }
    }

    static void bookRoom(Scanner sc) {
        viewRooms();
        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter room number to book (1-3): ");
        int room = sc.nextInt() - 1;
        sc.nextLine();

        if (room < 0 || room > 2) {
            System.out.println("Invalid room number!");
            return;
        }

        if (!roomAvailable[room]) {
            System.out.println("Sorry! " + roomTypes[room] + " room is already booked.");
            return;
        }

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();
        sc.nextLine();

        double total = roomPrices[room] * nights;
        roomAvailable[room] = false;

        String booking = name + " | " + roomTypes[room] + " | " + nights + " nights | Rs." + total;
        bookings.add(booking);

        System.out.println("\n--- BOOKING CONFIRMED ---");
        System.out.println("Guest Name : " + name);
        System.out.println("Room Type  : " + roomTypes[room]);
        System.out.println("Nights     : " + nights);
        System.out.println("Total Bill : Rs." + total);
        System.out.println("Payment    : Successful ✓");
        System.out.println("-------------------------");
    }

    static void cancelBooking(Scanner sc) {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found to cancel!");
            return;
        }

        viewBookings();
        System.out.print("Enter booking number to cancel: ");
        int num = sc.nextInt() - 1;
        sc.nextLine();

        if (num < 0 || num >= bookings.size()) {
            System.out.println("Invalid booking number!");
            return;
        }

        String cancelled = bookings.get(num);
        // Find which room type and mark available again
        for (int i = 0; i < roomTypes.length; i++) {
            if (cancelled.contains(roomTypes[i])) {
                roomAvailable[i] = true;
                break;
            }
        }

        bookings.remove(num);
        System.out.println("Booking cancelled successfully!");
        System.out.println("Refund will be processed in 3-5 business days.");
    }

    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }
        System.out.println("\n--- YOUR BOOKINGS ---");
        for (int i = 0; i < bookings.size(); i++) {
            System.out.println((i+1) + ". " + bookings.get(i));
        }
    }
}