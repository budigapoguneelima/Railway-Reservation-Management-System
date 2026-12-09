package com.rrs;

public class GeneralCoach extends Coach {
    public GeneralCoach() { 
    	super("General"); 
    }
    public double getFare(double baseFare) { 
    	return baseFare;  	
    }
}