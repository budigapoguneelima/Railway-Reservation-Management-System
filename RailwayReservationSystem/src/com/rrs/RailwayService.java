package com.rrs;

import java.util.LinkedHashMap;
public class RailwayService {
    LinkedHashMap<Integer, Train> trains;
    LinkedHashMap<Integer, Booking> bookings;
    int pnrCounter;

    public RailwayService() {
        trains = new LinkedHashMap<>();
        bookings = new LinkedHashMap<>();
        pnrCounter = 1001;

        trains.put(12723, new Train(12723, "AP Express", "SuperFast", "Vijayawada", "Hyderabad", 100, 500, pnrCounter));
        trains.put(17210, new Train(17210, "Seshadri Express", "Express", "Vijayawada", "Bangalore", 120, 400, pnrCounter));
        trains.put(12728, new Train(12728, "Godavari Express", "SuperFast", "Vijayawada", "Vizag", 80, 300, pnrCounter));
    }

    public void searchTrain(int trainNo) {
        if (trains.containsKey(trainNo)) {
            System.out.println(trains.get(trainNo));
        } else {
            System.out.println("Train not found....");
        }
    }
    public void viewAllTrains() {
        if (trains.isEmpty()) {
            System.out.println("No trains available....");
        } else {
            for (Train t : trains.values()) {
                System.out.println(t);
            }
        }
    }
    void bookTicket(int trainNo, Passenger passenger, String coachType, String paymentMethod) {
        if (trains.containsKey(trainNo)) {
            Train train = trains.get(trainNo);
            if (train.getAvailableSeats() <= 0) {
                System.out.println("No seats available....");
            } else {
                Coach coach;
                if (coachType.equalsIgnoreCase("AC")) {
                    coach = new ACCoach();
                } else if (coachType.equalsIgnoreCase("Sleeper")) {
                    coach = new SleeperCoach();
                } else {
                    coach = new GeneralCoach();
                }

                double totalFare = coach.getFare(train.getFare());
                int pnr = pnrCounter++;
                int seatNumber = train.getTotalSeats() - train.getAvailableSeats() + 1;
				Booking booking = new Booking(pnr, passenger, coach, train.getTrainNo(), train.getTrainName(), 1, totalFare, seatNumber);
                bookings.put(pnr, booking);
                train.setAvailableSeats(train.getAvailableSeats() - 1);

                Payment payment = new Payment(pnr, totalFare, paymentMethod, "SUCCESS");
                System.out.println(payment);
                System.out.println("Available Seats Now : " + train.getAvailableSeats());
                Ticket ticket = new Ticket();
                ticket.printTicket(booking, train);
                System.out.println("Payment Successful.... Amount: " + totalFare);
                System.out.println("Booking successful....");
            }
        } else {
            System.out.println("Train not found....");
        }
    }

    public void viewBooking(int pnr) {
        try {
            if (!bookings.containsKey(pnr)) {
                throw new InvalidPNRException();
            } else {
                System.out.println(bookings.get(pnr));
            }
        } catch (InvalidPNRException e) {
            System.out.println(e.getMessage());
        }
    }

    public void cancelBooking(int pnr) {
        try {
            if (!bookings.containsKey(pnr)) {
                throw new InvalidPNRException();
            } else {
                Booking b = bookings.remove(pnr);
                Train t = b.getTrain();
                if( t == null) {
                	t = trains.get(b.getTrainNo());
                }
                if( t != null) {
                	t.setAvailableSeats(t.getAvailableSeats() + b.getSeatsBooked());
                }
                
                System.out.println("Booking cancelled successfully.....");
            }
        } catch (InvalidPNRException e) {
        	System.out.println(e.getMessage());
        }        
     }
 }