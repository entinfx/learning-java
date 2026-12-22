package com.company.vehicles;

import com.company.parts.*;
import com.company.occupations.*;

public class Racecar extends Car {
    protected int topSpeed;

    public Racecar(String make, String type, double weight, Engine engine, Driver driver, int topSpeed) {
        super(make, type, weight, engine, driver);

        this.topSpeed = topSpeed;
    }
}
