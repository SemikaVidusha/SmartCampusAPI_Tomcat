package com.semika.smartcampusapi.services;

import com.semika.smartcampusapi.exceptions.SensorUnavailableException;
import com.semika.smartcampusapi.models.Sensor;
import com.semika.smartcampusapi.models.SensorReading;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SensorReadingService {

    private static Map<String, List<SensorReading>> readings = new ConcurrentHashMap<>();
    private SensorService sensorService = new SensorService();

    public List<SensorReading> getReadings(String sensorId) {
        return readings.getOrDefault(sensorId, new ArrayList<>());
    }

    public SensorReading addReading(String sensorId, SensorReading reading) {

        Sensor sensor = sensorService.getSensorById(sensorId);

        if (sensor == null) {
            throw new RuntimeException("Sensor not found: " + sensorId);
        }

        if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
            throw new SensorUnavailableException(sensorId);
        }

        if (reading.getId() == null || reading.getId().isEmpty()) {
            reading.setId(UUID.randomUUID().toString());
        }

        if (reading.getTimestamp() == 0) {
            reading.setTimestamp(System.currentTimeMillis());
        }

        readings.putIfAbsent(sensorId, new ArrayList<>());
        readings.get(sensorId).add(reading);

        sensor.setCurrentValue(reading.getValue());

        return reading;
    }
}
