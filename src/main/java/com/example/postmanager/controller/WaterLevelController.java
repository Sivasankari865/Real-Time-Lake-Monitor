// This is the "brain" of your backend. It handles web requests.
package com.example.postmanager.controller;

import com.example.postmanager.model.WaterLevelReading;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/water-levels")
@CrossOrigin(origins = "*")
public class WaterLevelController {

    private final Map<Integer, WaterLevelReading> readings = new ConcurrentHashMap<>();
    private final AtomicInteger idCounter = new AtomicInteger();

    // Constructor with new sample data for the lake
    public WaterLevelController() {
        int id1 = idCounter.incrementAndGet();
        WaterLevelReading reading1 = new WaterLevelReading();
        reading1.setId(id1);
        reading1.setReadingTimestamp(LocalDateTime.now().minusHours(2));
        reading1.setWaterLevelInFeet(21.5);
        reading1.setInflowCusecs(450);
        reading1.setOutflowCusecs(100);
        readings.put(id1, reading1);

        int id2 = idCounter.incrementAndGet();
        WaterLevelReading reading2 = new WaterLevelReading();
        reading2.setId(id2);
        reading2.setReadingTimestamp(LocalDateTime.now().minusHours(1));
        reading2.setWaterLevelInFeet(21.7);
        reading2.setInflowCusecs(500);
        reading2.setOutflowCusecs(100);
        readings.put(id2, reading2);
    }

    @GetMapping
    public Collection<WaterLevelReading> getAllReadings() {
        return readings.values();
    }

    @PostMapping
    public ResponseEntity<WaterLevelReading> createReading(@RequestBody WaterLevelReading reading) {
        int newId = idCounter.incrementAndGet();
        reading.setId(newId);
        reading.setReadingTimestamp(LocalDateTime.now());
        readings.put(newId, reading);
        return new ResponseEntity<>(reading, HttpStatus.CREATED);
    }
}
