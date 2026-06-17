package com.axpo.challenge;

import java.time.LocalDateTime;

public class EnergyReading {
    private LocalDateTime timestamp;
    private double MWh;
    private String source;

    public EnergyReading(LocalDateTime timestamp, double MWh, String source){
        this.timestamp = timestamp;
        this.MWh = MWh;
        this.source = source;
    }

    public double getMWh(){ return MWh; }
    public LocalDateTime getTimestamp(){ return timestamp; }
    public String getSource(){ return source; }
}
