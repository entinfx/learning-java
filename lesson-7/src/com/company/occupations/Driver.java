package com.company.occupations;

import com.company.Person;

public class Driver extends Person {
    private int experienceYears;

    public Driver(String fullName, int age, int experienceYears) {
        super(fullName, age);

        this.experienceYears = experienceYears;
    }

    public String toString() {
        return this.fullName + " " + this.experienceYears;
    }
}
