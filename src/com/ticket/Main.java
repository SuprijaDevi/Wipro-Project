package com.ticket;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TicketDAO dao = new TicketDAO();

        while (true) {
            System.out.println("\n===== TICKET BOOKING SYSTEM =====");
            System.out.println("1. Book Ticket");
            System.out.println("2. View All Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Movie Name: ");
                    String movie = sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Seats: ");
                    int seats = sc.nextInt();

                    MovieTicket t = new MovieTicket(movie, name, seats, "Booked");
                    dao.bookTicket(t);
                    break;

                case 2:
                    ArrayList<MovieTicket> list = dao.getAllTickets();
                    System.out.println("\n--- All Tickets ---");
                    for (MovieTicket mt : list) {
                        System.out.println(mt.getId() + " | " + mt.getMovieName() + " | " + mt.getCustomerName() + " | " + mt.getSeats() + " | " + mt.getStatus());
                    }
                    break;

                case 3:
                    System.out.print("Enter Ticket ID to Cancel: ");
                    int id = sc.nextInt();
                    dao.cancelTicket(id);
                    break;

                case 4:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
