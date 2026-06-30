package com.hotel.bean;

public class Guest {

    private String guestID;
    private String fullName;
    private String phone;
    private String email;
    private String paymentPreference;

    public Guest() {
    }

    public Guest(String guestID, String fullName, String phone,
                 String email, String paymentPreference) {
        this.guestID = guestID;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.paymentPreference = paymentPreference;
    }


    public String getGuestID() {
        return guestID;
    }

    public void setGuestID(String guestID) {
        this.guestID = guestID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPaymentPreference() {
        return paymentPreference;
    }

    public void setPaymentPreference(String paymentPreference) {
        this.paymentPreference = paymentPreference;
    }

    @Override
    public String toString() {
        return "Guest ID            : " + guestID +
               "\nFull Name          : " + fullName +
               "\nPhone              : " + phone +
               "\nEmail              : " + email +
               "\nPayment Preference : " + paymentPreference;
    }
}