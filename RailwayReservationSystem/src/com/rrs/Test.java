package com.rrs;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RailwayService service = new RailwayService();
        while (true) {
            System.out.println("========== RAILWAY RESERVATION SYSTEM ==========");
            System.out.println("1. Search Train");
            System.out.println("2. View All Trains");
            System.out.println("3. Book Ticket");
            System.out.println("4. View Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");
            System.out.println("=================================================");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("========== SEARCH TRAIN ==========");
                    System.out.print("Enter Train No : ");
                    service.searchTrain(sc.nextInt());
                    break;
                case 2:
                    System.out.println("========== VIEW ALL TRAINS ==========");
                    service.viewAllTrains();
                    break;
                case 3:
                    System.out.println("========== BOOK TICKET ==========");
                    System.out.print("Enter Train No : ");
                    int tNo = sc.nextInt();
                    System.out.print("Enter Passenger Id : ");
                    int pid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Passenger Name : ");
                    String pname = sc.nextLine();
                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Coach Type (AC / Sleeper / General) : ");
                    String coach = sc.nextLine();
                    System.out.print("Enter Payment Method (UPI / Card / Cash) : ");
                    String pay = sc.nextLine();
                    service.bookTicket(tNo, new Passenger(pid, pname, age), coach, pay);
                    break;
                case 4:
                    System.out.println("========== VIEW BOOKING ==========");
                    System.out.print("Enter PNR : ");
                    service.viewBooking(sc.nextInt());
                    break;
                case 5:
                    System.out.println("========== CANCEL BOOKING ==========");
                    System.out.print("Enter PNR : ");
                    service.cancelBooking(sc.nextInt());
                    break;
                case 6:
                    System.out.println("Thank You... Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Hello please enter valid choice....");
            }
        }
    }
}