

import java.util.Scanner;

public class TrainTicket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Name:");
        String name = sc.next();

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        System.out.println("Enter Distance:");
        int distance = sc.nextInt();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance);

        char choice;

        do {
            System.out.println("\n<-------- TRAIN TICKET -------->");
            System.out.println("1. AC");
            System.out.println("2. Sleeper");
            System.out.println("3. General");
            System.out.println("Enter option:");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("AC Ticket Selected");
                    break;

                case 2:
                    System.out.println("Sleeper Ticket Selected");
                    break;

                case 3:
                    System.out.println("General Ticket Selected");
                    break;

                default:
                    System.out.println("Invalid Option");
            }

            System.out.println("Do you want to continue? (Y/N)");
            choice = sc.next().charAt(0);

        } while (choice == 'Y' || choice == 'y');

        System.out.println("Thank You for Booking!");
        sc.close();
    }
}


