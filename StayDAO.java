package com.hotel.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.hotel.bean.Stay;
import com.hotel.util.DBUtil;

public class StayDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    public int generateStayID() {

        int stayID = 60001;

        try {

            con = DBUtil.getDBConnection();

            String sql = "SELECT NVL(MAX(STAY_ID),60000)+1 FROM STAY_TBL";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            if (rs.next()) {
                stayID = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return stayID;
    }

    public boolean recordCheckIn(Stay stay) {

        try {

            con = DBUtil.getDBConnection();

            String sql = "INSERT INTO STAY_TBL VALUES(?,?,?,?,?,?,?,?)";

            ps = con.prepareStatement(sql);

            ps.setInt(1, stay.getStayID());
            ps.setString(2, stay.getGuestID());
            ps.setString(3, stay.getRoomNumber());
            ps.setDate(4, stay.getCheckInDate());
            ps.setDate(5, stay.getCheckOutDate());
            ps.setDouble(6, stay.getRoomRate());
            ps.setDouble(7, stay.getExtras());
            ps.setString(8, stay.getStatus());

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

    public boolean closeStay(int stayID, double extras, Date checkOutDate) {

        try {

            con = DBUtil.getDBConnection();

            String sql = "UPDATE STAY_TBL SET CHECK_OUT_DATE=?,EXTRAS=?,STATUS='CLOSED' WHERE STAY_ID=?";

            ps = con.prepareStatement(sql);

            ps.setDate(1, checkOutDate);
            ps.setDouble(2, extras);
            ps.setInt(3, stayID);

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

    public Stay getStay(int stayID) {

        Stay stay = null;

        try {

            con = DBUtil.getDBConnection();

            String sql = "SELECT * FROM STAY_TBL WHERE STAY_ID=?";

            ps = con.prepareStatement(sql);

            ps.setInt(1, stayID);

            rs = ps.executeQuery();

            if (rs.next()) {

                stay = new Stay();

                stay.setStayID(rs.getInt(1));
                stay.setGuestID(rs.getString(2));
                stay.setRoomNumber(rs.getString(3));
                stay.setCheckInDate(rs.getDate(4));
                stay.setCheckOutDate(rs.getDate(5));
                stay.setRoomRate(rs.getDouble(6));
                stay.setExtras(rs.getDouble(7));
                stay.setStatus(rs.getString(8));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return stay;
    }

    public boolean isRoomAvailable(String roomNumber) {

        try {

            con = DBUtil.getDBConnection();

            String sql = "SELECT * FROM STAY_TBL WHERE ROOM_NUMBER=? AND STATUS='ACTIVE'";

            ps = con.prepareStatement(sql);

            ps.setString(1, roomNumber);

            rs = ps.executeQuery();

            if (rs.next()) {
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return true;
    }

    public boolean hasActiveStay(String guestID) {

        try {

            con = DBUtil.getDBConnection();

            String sql = "SELECT * FROM STAY_TBL WHERE GUEST_ID=? AND STATUS='ACTIVE'";

            ps = con.prepareStatement(sql);

            ps.setString(1, guestID);

            rs = ps.executeQuery();

            if (rs.next()) {
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}