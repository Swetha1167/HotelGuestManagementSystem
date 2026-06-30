package com.hotel.service;

import java.sql.Date;
import java.util.List;

import com.hotel.bean.Guest;
import com.hotel.bean.Stay;
import com.hotel.dao.GuestDAO;
import com.hotel.dao.StayDAO;
import com.hotel.util.ActiveStayException;
import com.hotel.util.NoAvailableRoomException;
import com.hotel.util.ValidationException;

public class StayService {

    GuestDAO guestDAO = new GuestDAO();
    StayDAO stayDAO = new StayDAO();

    public boolean registerGuest(Guest guest) {

        try {

            if (guest.getGuestID().trim().isEmpty() ||
                guest.getFullName().trim().isEmpty() ||
                guest.getPhone().trim().isEmpty()) {

                throw new ValidationException("Guest details cannot be empty.");
            }

            if (guestDAO.findGuest(guest.getGuestID()) != null) {

                System.out.println("Guest ID already exists.");
                return false;
            }

            return guestDAO.insertGuest(guest);

        } catch (ValidationException e) {
            System.out.println(e);
        }

        return false;
    }

    public Guest viewGuestDetails(String guestID) {

        try {

            if (guestID == null || guestID.trim().isEmpty()) {
                throw new ValidationException("Guest ID cannot be empty.");
            }

            return guestDAO.findGuest(guestID);

        } catch (ValidationException e) {
            System.out.println(e);
        }

        return null;
    }

    public List<Guest> viewAllGuests() {

        return guestDAO.viewAllGuests();
    }

    public boolean removeGuest(String guestID) {

        try {

            if (guestID == null || guestID.trim().isEmpty()) {
                throw new ValidationException("Guest ID cannot be empty.");
            }

            if (stayDAO.hasActiveStay(guestID)) {
                throw new ActiveStayException("Guest has an ACTIVE stay.");
            }

            return guestDAO.deleteGuest(guestID);

        } catch (ValidationException | ActiveStayException e) {
            System.out.println(e);
        }

        return false;
    }

    public boolean checkInGuest(String guestID,
                                String roomNumber,
                                Date checkInDate,
                                double roomRate) {

        try {

            if (guestID.trim().isEmpty() ||
                roomNumber.trim().isEmpty() ||
                roomRate <= 0) {

                throw new ValidationException("Invalid Check-In Details.");
            }

            Guest guest = guestDAO.findGuest(guestID);

            if (guest == null) {

                System.out.println("Guest Not Registered.");
                return false;
            }

            if (!stayDAO.isRoomAvailable(roomNumber)) {
                throw new NoAvailableRoomException("Room Already Occupied.");
            }

            Stay stay = new Stay();

            stay.setStayID(stayDAO.generateStayID());
            stay.setGuestID(guestID);
            stay.setRoomNumber(roomNumber);
            stay.setCheckInDate(checkInDate);
            stay.setCheckOutDate(null);
            stay.setRoomRate(roomRate);
            stay.setExtras(0);
            stay.setStatus("ACTIVE");

            return stayDAO.recordCheckIn(stay);

        } catch (ValidationException | NoAvailableRoomException e) {

            System.out.println(e);
        }

        return false;
    }

    public boolean checkOutGuest(int stayID,
                                 Date checkOutDate,
                                 double extras) {

        try {

            if (stayID <= 0) {
                throw new ValidationException("Invalid Stay ID.");
            }

            Stay stay = stayDAO.getStay(stayID);

            if (stay == null) {

                System.out.println("Stay Not Found.");
                return false;
            }

            if ("CLOSED".equalsIgnoreCase(stay.getStatus())) {

                System.out.println("Stay Already Closed.");
                return false;
            }

            long diff = checkOutDate.getTime() - stay.getCheckInDate().getTime();

            long nights = diff / (1000 * 60 * 60 * 24);

            if (nights <= 0)
                nights = 1;

            double roomCharge = nights * stay.getRoomRate();

            double totalBill = roomCharge + extras;

            System.out.println("\n========== BILL ==========");
            System.out.println("Stay ID      : " + stayID);
            System.out.println("Guest ID     : " + stay.getGuestID());
            System.out.println("Room Charge  : " + roomCharge);
            System.out.println("Extras       : " + extras);
            System.out.println("---------------------------");
            System.out.println("Total Bill   : " + totalBill);
            System.out.println("===========================");

            return stayDAO.closeStay(stayID, extras, checkOutDate);

        } catch (ValidationException e) {

            System.out.println(e);
        }

        return false;
    }

}