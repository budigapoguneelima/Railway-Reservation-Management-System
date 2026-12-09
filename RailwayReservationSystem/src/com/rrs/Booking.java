package com.rrs;

public class Booking {
	private int pnr;
	private Passenger passenger;
	private Coach coach;
	private int trainNo;
	private String trainName;
	private int seatsBooked;
	private double totalFare;
	private int seatNumber;
	public Booking(int pnr, Passenger passenger, Coach coach, int trainNo, String trainName, int seatsBooked,
			double totalFare, int seatNumber) {
		super();
		this.pnr = pnr;
		this.passenger = passenger;
		this.coach = coach;
		this.trainNo = trainNo;
		this.trainName = trainName;
		this.seatsBooked = seatsBooked;
		this.totalFare = totalFare;
		this.seatNumber = seatNumber;
	}
	
	public int getPnr() {
		return pnr;
	}

	public void setPnr(int pnr) {
		this.pnr = pnr;
	}

	public Passenger getPassenger() {
		return passenger;
	}

	public void setPassenger(Passenger passenger) {
		this.passenger = passenger;
	}

	public Coach getCoach() {
		return coach;
	}

	public void setCoach(Coach coach) {
		this.coach = coach;
	}

	public int getTrainNo() {
		return trainNo;
	}

	public void setTrainNo(int trainNo) {
		this.trainNo = trainNo;
	}

	public String getTrainName() {
		return trainName;
	}

	public void setTrainName(String trainName) {
		this.trainName = trainName;
	}

	public int getSeatsBooked() {
		return seatsBooked;
	}

	public void setSeatsBooked(int seatsBooked) {
		this.seatsBooked = seatsBooked;
	}

	public double getTotalFare() {
		return totalFare;
	}

	public void setTotalFare(double totalFare) {
		this.totalFare = totalFare;
	}

	public int getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(int seatNumber) {
		this.seatNumber = seatNumber;
	}
    
	@Override
	public String toString() {
		return "Booking [pnr=" + pnr + ", passenger=" + passenger + ", coach=" + coach + ", trainNo=" + trainNo
				+ ", trainName=" + trainName + ", seatsBooked=" + seatsBooked + ", totalFare=" + totalFare
				+ ", seatNumber=" + seatNumber + "]";
	}

	public Train getTrain() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getSeatNo() {
		// TODO Auto-generated method stub
		return null;
	}	

}
