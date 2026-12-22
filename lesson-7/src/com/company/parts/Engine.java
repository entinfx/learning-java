package com.company.parts;

public class Engine {
    private String manufacturer;
    private int horsepower;

    public Engine(String manufacturer, int horsepower) {
        this.manufacturer = manufacturer;
        this.horsepower = horsepower;
    }

    public String toString() {
        return this.manufacturer + " " + this.horsepower;
    }
}
