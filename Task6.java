import java.util.Scanner;

class Movie {
    String movieName;
    double ticketPrice;
    int availableSeats;
    int bookedSeats;

    Movie(String movieName, double ticketPrice, int totalSeats) {
        this.movieName = movieName;
        this.ticketPrice = ticketPrice;
        this.availableSeats = totalSeats;
        this.bookedSeats = 0;
    }

    void bookTickets(int seats) {
        if (seats <= availableSeats) {
            bookedSeats += seats;
            availableSeats -= seats;
            System.out.println(seats + " ticket(s) booked successfully.");
            System.out.println("Total Amount = ₹" + (seats * ticketPrice));
        } else {
            System.out.println("Booking Failed! Only " + availableSeats + " seats available.");
        }
    }

    void cancelTickets(int seats) {
        if (seats <= bookedSeats) {
            bookedSeats -= seats;
            availableSeats += seats;
            System.out.println(seats + " ticket(s) cancelled successfully.");
        } else {
            System.out.println("Cancellation Failed! Only " + bookedSeats + " ticket(s) booked.");
        }
    }

    void displaySeats() {
        System.out.println("\nMovie Name : " + movieName);
        System.out.println("Available Seats : " + availableSeats);
        System.out.println("Booked Seats : " + bookedSeats);
    }
}

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Movie movie = new Movie("Pushpa 2", 200, 100);

        int choice;

        do {
            System.out.println("\n===== Movie Ticket Booking System =====");
            System.out.println("1. Book Tickets");
            System.out.println("2. Cancel Tickets");
            System.out.println("3. Display Available Seats");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number of tickets to book: ");
                    int bookSeats = sc.nextInt();
                    movie.bookTickets(bookSeats);
                    break;

                case 2:
                    System.out.print("Enter number of tickets to cancel: ");
                    int cancelSeats = sc.nextInt();
                    movie.cancelTickets(cancelSeats);
                    break;

                case 3:
                    movie.displaySeats();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        
    }
}
