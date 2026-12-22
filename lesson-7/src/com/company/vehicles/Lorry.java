package com.company.vehicles;

import com.company.parts.*;
import com.company.occupations.*;

public class Lorry extends Car {
    protected int cargoCapacity;

    public Lorry(String make, String type, double weight, Engine engine, Driver driver, int cargoCapacity) {
        super(make, type, weight, engine, driver);

        this.cargoCapacity = cargoCapacity;
    }
}
