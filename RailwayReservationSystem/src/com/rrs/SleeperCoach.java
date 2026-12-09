package com.rrs;

public class SleeperCoach extends Coach {
    public SleeperCoach() { 
    	super("Sleeper"); 
    }
    public double getFare(double baseFare) { 
    	return baseFare * 1.5; 	
    }
}