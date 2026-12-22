package com.company;

public class Person {
    protected String fullName;
    protected int age;

    public Person() {
        this.fullName = "N/A";
        this.age = 0;
    }

    public Person(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public void move() {
        System.out.println(fullName + " is moving!");
    }

    public void talk() {
        System.out.println(fullName + " is talking!");
    }
}
