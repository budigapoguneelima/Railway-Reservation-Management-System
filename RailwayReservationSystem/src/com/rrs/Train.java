package com.rrs;

public class Train {
	private int trainNo;
	private String trainName;
	private String trainType;
	private String source;
	private String destination;
	private int totalSeats;
	private int availableSeats;
	private double fare;
	public Train(int trainNo, String trainName, String trainType, String source, String destination, int totalSeats,
			int availableSeats, double fare) {
		super();
		this.trainNo = trainNo;
		this.trainName = trainName;
		this.trainType = trainType;
		this.source = source;
		this.destination = destination;
		this.totalSeats = totalSeats;
		this.availableSeats = totalSeats;
		this.fare = fare;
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
	public String getTrainType() {
		return trainType;
	}
	public void setTrainType(String trainType) {
		this.trainType = trainType;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public double getFare() {
		return fare;
	}
	public void setFare(double fare) {
		this.fare = fare;
	}
	@Override
	public String toString() {
		return "Train [trainNo=" + trainNo + ", trainName=" + trainName + ", trainType=" + trainType + ", source="
				+ source + ", destination=" + destination + ", totalSeats=" + totalSeats + ", availableSeats="
				+ availableSeats + ", fare=" + fare + "]";
	}
	
}
