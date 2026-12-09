package com.rrs;

public class Payment {
	private int pnr;
	private double amount;
	private String paymentMethod;
	private String status;
	public Payment(int pnr, double amount, String paymentMethod, String status) {
		super();
		this.pnr = pnr;
		this.amount = amount;
		this.paymentMethod = paymentMethod;
		this.status = status;
	}
	public int getPnr() {
		return pnr;
	}
	public void setPnr(int pnr) {
		this.pnr = pnr;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Payment [pnr=" + pnr + ", amount=" + amount + ", paymentMethod=" + paymentMethod + ", status=" + status
				+ "]";
	}

}
