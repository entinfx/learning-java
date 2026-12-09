package com.company.vehicles;

import com.company.details.Engine;
import com.company.professions.Driver;

public class Car {
    public static void main(String args[]) {
    	Engine engine = new Engine();
    	Driver driver = new Driver();

    	System.out.println("I'm driving!");

        // Arguments
        System.out.println("Arguments: ");

    	for (String arg : args) {
    	    System.out.println("Value: " + arg);
    	}

        // System properties
        System.out.println(System.getProperties());
    }
}
