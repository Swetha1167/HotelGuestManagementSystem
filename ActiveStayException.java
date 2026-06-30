package com.hotel.util;

public class ActiveStayException extends Exception {

    public ActiveStayException() {
        super();
    }

    public ActiveStayException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "Active Stay Exception : " + getMessage();
    }
}