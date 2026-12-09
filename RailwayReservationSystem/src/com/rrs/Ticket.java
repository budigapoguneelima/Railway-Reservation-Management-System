package com.rrs;

public class Ticket {
    public void printTicket(Booking booking, Train train) {
        System.out.println("--------------------------------------------------");
        System.out.println("         WELCOME TO INDIAN RAILWAYS");
        System.out.println("--------------------------------------------------");
        System.out.println("PNR No           : " + booking.getPnr());
        System.out.println("Train No         : " + train.getTrainNo());
        System.out.println("Train Name       : " + train.getTrainName());
        System.out.println("From             : " + train.getSource());
        System.out.println("To               : " + train.getDestination());
        System.out.println("Date of Journey  : 10-Dec-2026");
        System.out.println("--------------------------------------------------");
        System.out.println("Passenger Name   : " + booking.getPassenger().getName());
        System.out.println("Age              : " + booking.getPassenger().getAge());
        System.out.println("Coach Type       : " + booking.getCoach().getCoachType());
        System.out.println("Seat No          : " + (train.getTotalSeats() - train.getAvailableSeats()));
        System.out.println("Seats Booked     : " + booking.getSeatsBooked());
        System.out.println("Total Seats      : " + train.getTotalSeats());
        System.out.println("Available Seats  : " + train.getAvailableSeats());
        System.out.println("Total Fare       : Rs. " + booking.getTotalFare());
        System.out.println("--------------------------------------------------");
        System.out.println("        *** HAPPY JOURNEY ***");
        System.out.println("  Thank You For Travelling With Us!");
        System.out.println("--------------------------------------------------");
    }
}