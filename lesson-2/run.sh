#!/bin/bash

# Compile
javac -sourcepath src -d classes -classpath classes:lib/Driver.jar src/com/company/vehicles/Car.java

# Run
java -classpath classes:lib/Driver.jar -DpropKey=propValue com.company.vehicles.Car arg1 arg2 "arg 2"
