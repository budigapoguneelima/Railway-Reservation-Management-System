package com.rrs;

public class ACCoach extends Coach {
    public ACCoach() { 
    	super("AC"); 
    }
    public double getFare(double baseFare) { 
    	return baseFare * 2; 
    }
}