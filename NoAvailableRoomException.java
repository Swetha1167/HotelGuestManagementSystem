package com.hotel.util;

public class NoAvailableRoomException extends Exception {

    public NoAvailableRoomException() {
        super();
    }

    public NoAvailableRoomException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "No Available Room : " + getMessage();
    }
}