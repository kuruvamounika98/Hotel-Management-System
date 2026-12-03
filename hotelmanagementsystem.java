
import java.util.Scanner;

class Hotel {

    String customerName;
    int roomNumber;
    int days;
    double price = 1000;
    boolean isBooked = false;

    void bookRoom(Scanner sc) {

        if (isBooked) {
            System.out.println("Room Already Booked!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();

        System.out.print("Enter Room Number: ");
        roomNumber = sc.nextInt();

        System.out.print("Enter Number of Days: ");
        days = sc.nextInt();

        if (roomNumber <= 0 || days <= 0) {
            System.out.println("Invalid Details!");
            sc.nextLine();
            return;
        }

        sc.nextLine();
        isBooked = true;

        System.out.println("Room Booked Successfully!");
    }

    void viewDetails() {

        if (!isBooked) {
            System.out.println("No Booking Found!");
            return;
        }

        System.out.println("\n--- Customer Details ---");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Days: " + days);
        System.out.println("Total Bill: Rs." + (days * price));
    }

    void checkAvailability() {

        if (isBooked) {
            System.out.println("Room Not Available!");
        } else {
            System.out.println("Room Available!");
        }
    }

    void checkout() {

        if (!isBooked) {
            System.out.println("No Booking Found!");
            return;
        }

        System.out.println("Checkout Successful!");
        System.out.println("Total Bill: Rs." + (days * price));

        customerName = "";
        roomNumber = 0;
        days = 0;
        isBooked = false;
    }
}

public class HotelManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        int choice;

        while (true) {

            System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
            System.out.println("1. Book Room");
            System.out.println("2. View Customer Details");
            System.out.println("3. Check Room Availability");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please Enter a Valid Number!");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    hotel.bookRoom(sc);
                    break;

                case 2:
                    hotel.viewDetails();
                    break;

                case 3:
                    hotel.checkAvailability();
                    break;

                case 4:
                    hotel.checkout();
                    break;

                case 5:
                    System.out.println("Thank You! Visit Again.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
