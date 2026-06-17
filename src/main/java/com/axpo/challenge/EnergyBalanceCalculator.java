package com.axpo.challenge;

import java.util.List;
import java.util.stream.Collectors;

public class EnergyBalanceCalculator {
    private List<EnergyReading> readings;
    private double targetBalance;

    public EnergyBalanceCalculator(List<EnergyReading> readings, double target){
        this.readings = readings;
        this.targetBalance = target;
    }

    // BUG 1 - Null values
    public double calculateTotal(){
        double total = 0;
        for(EnergyReading reading:readings){
            total += reading.getMWh();
        }
        return total;
    }

    // INCOMPLETE - Calculation logic missing
    public boolean isBalanced(){

        return false;
    }

    // BUG 2 - Division by zero possible
    public double getAverageProduction(){
        double total = calculateTotal();
        return total / readings.size();
    }

    // INCOMPLETE - Exception handling missing
    public List<EnergyReading> getReadingAboveThreshold(double threshold) {
        return readings.stream()
                .filter(r -> r.getMWh() > threshold)
                .collect(Collectors.toList());
    }
}
