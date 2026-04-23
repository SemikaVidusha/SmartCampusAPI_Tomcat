package com.semika.smartcampusapi.services;

import com.semika.smartcampusapi.exceptions.LinkedResourceNotFoundException;
import com.semika.smartcampusapi.models.Room;
import com.semika.smartcampusapi.models.Sensor;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SensorService {

    private static Map<String, Sensor> sensors = new ConcurrentHashMap<>();
    private RoomService roomService = new RoomService();

    public Sensor addSensor(Sensor sensor) {
        Room room = roomService.getRoom(sensor.getRoomId());

        if (room == null) {
            throw new LinkedResourceNotFoundException(
                "Room with id '" + sensor.getRoomId() + "' does not exist."
            );
        }

        sensors.put(sensor.getId(), sensor);
        room.getSensorIds().add(sensor.getId());

        return sensor;
    }

    public List<Sensor> getAllSensors() {
        return new ArrayList<>(sensors.values());
    }

    public List<Sensor> getSensorsByType(String type) {
        List<Sensor> filtered = new ArrayList<>();
        for (Sensor s : sensors.values()) {
            if (s.getType() != null && s.getType().equalsIgnoreCase(type)) {
                filtered.add(s);
            }
        }
        return filtered;
    }

    public Sensor getSensorById(String id) {
        return sensors.get(id);
    }
}
