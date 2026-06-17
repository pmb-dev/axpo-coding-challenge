package com.axpo.challenge;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EnergyBalanceCalculator {
    private List<EnergyReading> readings;
    private double targetBalance;

    public EnergyBalanceCalculator(List<EnergyReading> readings, double target){
        if(readings == null) {
            this.readings = new ArrayList<>();
        } else {
            this.readings = readings;
        }
        this.targetBalance = target;
    }

    public double calculateTotal(){
        double total = 0;
        if(readings == null || readings.isEmpty()){
            return total;
        }
        for(EnergyReading reading:readings){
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
        if(readings == null || readings.isEmpty()){
            return 0;
        }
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
