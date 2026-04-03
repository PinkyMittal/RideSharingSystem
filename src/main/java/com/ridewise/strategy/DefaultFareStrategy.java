package com.ridewise.strategy;

public class DefaultFareStrategy implements FareStrategy {
    public double calculateFare(double distance) {
        return distance * 10;
    }
