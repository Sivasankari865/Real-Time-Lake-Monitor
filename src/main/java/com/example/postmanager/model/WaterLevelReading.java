// This file defines the data structure for a single water level reading.
package com.example.postmanager.model;

import java.time.LocalDateTime;

public class WaterLevelReading {
    private int id;
    private LocalDateTime readingTimestamp;
    private double waterLevelInFeet;
    private int inflowCusecs;
    private int outflowCusecs;

    public WaterLevelReading() {
        this.readingTimestamp = LocalDateTime.now();
    }

    // Getters and Setters for all fields
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public LocalDateTime getReadingTimestamp() { return readingTimestamp; }
    public void setReadingTimestamp(LocalDateTime readingTimestamp) { this.readingTimestamp = readingTimestamp; }
    public double getWaterLevelInFeet() { return waterLevelInFeet; }
    public void setWaterLevelInFeet(double waterLevelInFeet) { this.waterLevelInFeet = waterLevelInFeet; }
    public int getInflowCusecs() { return inflowCusecs; }
    public void setInflowCusecs(int inflowCusecs) { this.inflowCusecs = inflowCusecs; }
    public int getOutflowCusecs() { return outflowCusecs; }
    public void setOutflowCusecs(int outflowCusecs) { this.outflowCusecs = outflowCusecs; }
}
