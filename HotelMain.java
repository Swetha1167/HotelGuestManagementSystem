package com.hotel.app;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.hotel.bean.Guest;
import com.hotel.service.StayService;

public class HotelMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StayService service = new StayService();

        int choice;

        do {

            System.out.println("\n===========================================");
            System.out.println(" HOTEL GUEST MANAGEMENT SYSTEM ");
            System.out.println("===========================================");
            System.out.println("1. Register Guest");
            System.out.println("2. View Guest Details");
            System.out.println("3. View All Guests");
            System.out.println("4. Check-In Guest");
            System.out.println("5. Check-Out Guest");
            System.out.println("6. Remove Guest");
            System.out.println("7. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

            case 1:

                Guest guest = new Guest();

                System.out.print("Enter Guest ID : ");
                guest.setGuestID(sc.nextLine());

                System.out.print("Enter Full Name : ");
                guest.setFullName(sc.nextLine());

                System.out.print("Enter Phone : ");
                guest.setPhone(sc.nextLine());

                System.out.print("Enter Email : ");
                guest.setEmail(sc.nextLine());

                System.out.print("Enter Payment Preference(Card/Cash) : ");
                guest.setPaymentPreference(sc.nextLine());

                if(service.registerGuest(guest))
                    System.out.println("Guest Registered Successfully.");
                else
                    System.out.println("Registration Failed.");

                break;

            case 2:

                System.out.print("Enter Guest ID : ");
                String guestId = sc.nextLine();

                Guest g = service.viewGuestDetails(guestId);

                if(g != null)
                    System.out.println(g);
                else
                    System.out.println("Guest Not Found.");

                break;

            case 3:

                List<Guest> list = service.viewAllGuests();

                if(list.isEmpty()) {
                    System.out.println("No Guest Records.");
                }
                else {
                    for(Guest obj : list)
                        System.out.println(obj);
                }

                break;

            case 4:

                System.out.print("Enter Guest ID : ");
                String gid = sc.nextLine();

                System.out.print("Enter Room Number : ");
                String room = sc.nextLine();

                System.out.print("Enter Check-In Date (yyyy-mm-dd) : ");
                Date checkIn = Date.valueOf(sc.nextLine());

                System.out.print("Enter Room Rate : ");
                double rate = sc.nextDouble();

                if(service.checkInGuest(gid, room, checkIn, rate))
                    System.out.println("Guest Checked-In Successfully.");
                else
                    System.out.println("Check-In Failed.");

                break;

            case 5:

                System.out.print("Enter Stay ID : ");
                int stayId = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Check-Out Date (yyyy-mm-dd) : ");
                Date checkOut = Date.valueOf(sc.nextLine());

                System.out.print("Enter Extras Charge : ");
                double extras = sc.nextDouble();

                if(service.checkOutGuest(stayId, checkOut, extras))
                    System.out.println("Guest Checked-Out Successfully.");
                else
                    System.out.println("Check-Out Failed.");

                break;

            case 6:

                System.out.print("Enter Guest ID : ");
                String deleteId = sc.nextLine();

                if(service.removeGuest(deleteId))
                    System.out.println("Guest Removed Successfully.");
                else
                    System.out.println("Unable to Remove Guest.");

                break;

            case 7:

                System.out.println("Thank You...");
                break;

            default:

                System.out.println("Invalid Choice.");

            }

        } while(choice != 7);

        sc.close();

    }

}