package com.semika.smartcampusapi.exceptions;

public class RoomNotEmptyException extends RuntimeException {
    public RoomNotEmptyException(String roomId) {
        super("Room " + roomId + " still has active sensors and cannot be deleted.");
    }
}
