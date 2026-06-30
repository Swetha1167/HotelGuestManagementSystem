package com.hotel.bean;

import java.sql.Date;

public class Stay {

    private int stayID;
    private String guestID;
    private String roomNumber;
    private Date checkInDate;
    private Date checkOutDate;
    private double roomRate;
    private double extras;
    private String status;

    public Stay() {
    }

    public Stay(int stayID, String guestID, String roomNumber,
                Date checkInDate, Date checkOutDate,
                double roomRate, double extras, String status) {

        this.stayID = stayID;
        this.guestID = guestID;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.roomRate = roomRate;
        this.extras = extras;
        this.status = status;
    }


    public int getStayID() {
        return stayID;
    }

    public void setStayID(int stayID) {
        this.stayID = stayID;
    }

    public String getGuestID() {
        return guestID;
    }

    public void setGuestID(String guestID) {
        this.guestID = guestID;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public double getRoomRate() {
        return roomRate;
    }

    public void setRoomRate(double roomRate) {
        this.roomRate = roomRate;
    }

    public double getExtras() {
        return extras;
    }

    public void setExtras(double extras) {
        this.extras = extras;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Stay ID        : " + stayID +
               "\nGuest ID       : " + guestID +
               "\nRoom Number    : " + roomNumber +
               "\nCheck-In Date  : " + checkInDate +
               "\nCheck-Out Date : " + checkOutDate +
               "\nRoom Rate      : " + roomRate +
               "\nExtras         : " + extras +
               "\nStatus         : " + status;
    }
}