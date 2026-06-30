package com.hotel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.hotel.bean.Guest;
import com.hotel.util.DBUtil;

public class GuestDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    public boolean insertGuest(Guest guest) {

        try {

            con = DBUtil.getDBConnection();

            String sql = "INSERT INTO GUEST_TBL VALUES(?,?,?,?,?)";

            ps = con.prepareStatement(sql);

            ps.setString(1, guest.getGuestID());
            ps.setString(2, guest.getFullName());
            ps.setString(3, guest.getPhone());
            ps.setString(4, guest.getEmail());
            ps.setString(5, guest.getPaymentPreference());

            int row = ps.executeUpdate();

            if (row > 0) {
                con.commit();
                return true;
            }

        } catch (Exception e) {

            try {
                con.rollback();
            } catch (Exception ex) {
            }

            e.printStackTrace();
        }

        return false;
    }

    public Guest findGuest(String guestID) {

        Guest guest = null;

        try {

            con = DBUtil.getDBConnection();

            String sql = "SELECT * FROM GUEST_TBL WHERE GUEST_ID=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, guestID);

            rs = ps.executeQuery();

            if (rs.next()) {

                guest = new Guest();

                guest.setGuestID(rs.getString(1));
                guest.setFullName(rs.getString(2));
                guest.setPhone(rs.getString(3));
                guest.setEmail(rs.getString(4));
                guest.setPaymentPreference(rs.getString(5));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return guest;
    }

    public List<Guest> viewAllGuests() {

        List<Guest> list = new ArrayList<>();

        try {

            con = DBUtil.getDBConnection();

            String sql = "SELECT * FROM GUEST_TBL";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                Guest guest = new Guest();

                guest.setGuestID(rs.getString(1));
                guest.setFullName(rs.getString(2));
                guest.setPhone(rs.getString(3));
                guest.setEmail(rs.getString(4));
                guest.setPaymentPreference(rs.getString(5));

                list.add(guest);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean deleteGuest(String guestID) {

        try {

            con = DBUtil.getDBConnection();

            String sql = "DELETE FROM GUEST_TBL WHERE GUEST_ID=?";

            ps = con.prepareStatement(sql);

            ps.setString(1, guestID);

            int row = ps.executeUpdate();

            if (row > 0) {
                con.commit();
                return true;
            }

        } catch (Exception e) {

            try {
                con.rollback();
            } catch (Exception ex) {
            }

            e.printStackTrace();
        }

        return false;
    }

}