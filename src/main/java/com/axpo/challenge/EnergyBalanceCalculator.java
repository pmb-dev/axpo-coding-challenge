package com.axpo.challenge;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnergyBalanceCalculator {
    private List<EnergyReading> readings;
    private double targetBalance;

    public EnergyBalanceCalculator(List<EnergyReading> readings, double target){
        // Check if the readings list provided is not null
        if(readings == null) {
            throw new IllegalArgumentException("Readings list cannot be null");
        }
        this.readings = readings;
        this.targetBalance = target;
    }

    public double calculateTotal(){
        double total = 0;
        // Check if readings list is null or empty
        if(readings == null || readings.isEmpty()){
            return total;
        }
        for(EnergyReading reading:readings){
            // Check if the current reading is null, if not, add the MWh
            if(reading != null) {
                total += reading.getMWh();
            }
        }
        return total;
    }

    public boolean isBalanced(){
        double total = calculateTotal();
        // Calculate the 5%
        double margin = Math.abs(targetBalance * 0.05);
        // If the different equals the margin or is lower, returns true
        return Math.abs(total - targetBalance) <= margin;
    }

    public double getAverageProduction(){
        // Check if readings list is null or empty
        if(readings == null || readings.isEmpty()){
            throw new IllegalStateException("Cannot calculate average: readings list is empty");
        }
        double total = calculateTotal();
        return total / readings.size();
    }

    public List<EnergyReading> getReadingsAboveThreshold(double threshold) {
        // Check if readings list is null or empty
        if(readings == null || readings.isEmpty()){
            throw new IllegalStateException("Cannot get readings above threshold: readings list is empty");
        }
        // Check if threshold is negative
        if(threshold < 0){
            throw new IllegalArgumentException("Threshold cannot be negative");
        }
        return readings.stream()
                .filter(r -> r != null) // Filter null values
                .filter(r -> r.getMWh() > threshold)
                .collect(Collectors.toList());
    }
}
