package com.company.vehicles;

import com.company.parts.*;
import com.company.occupations.*;

public class Car {
    protected String make;
    protected String type;
    protected double weight;

    protected Engine engine;
    protected Driver driver;

    public Car(String make, String type, double weight, Engine engine, Driver driver) {
        this.make = make;
        this.type = type;
        this.weight = weight;
        this.engine = engine;
        this.driver = driver;
    }

    public void start() {
        System.out.println("Car started.");
    }

    public void stop() {
        System.out.println("Car stopped.");
    }

    public void turnLeft() {
        System.out.println("Car turned left.");
    }

    public void turnRight() {
        System.out.println("Car turned right.");
    }

    public String toString() {
        return this.make + " " + this.type + " " + this.weight + " " + this.engine.toString() + " " + this.driver.toString();
    }

}
