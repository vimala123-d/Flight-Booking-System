package com.tcs.controller;

import com.tcs.configuration.AppConfiguration;
import com.tcs.model.Booking;
import com.tcs.model.Flight;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


import com.tcs.model.Passenger;
import com.tcs.service.BookingService;
import com.tcs.service.FlightService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Controller;

public class FlightBookingController
{
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);
        FlightService flightService = context.getBean(FlightService.class);
        BookingService bookingService = context.getBean(BookingService.class);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== ABC Travels ===");
            System.out.println("1: Search Flights\n2: Book Flight\n3: View Booking\n4: Cancel Booking\n5: Exit");
            System.out.print("Choose: ");
            int ch=sc.nextInt();
            sc.nextLine();
            switch (ch) {
                    case 1:
                        System.out.print("Source: ");
                        String src = sc.nextLine();
                        System.out.print("Destination: ");
                        String dest = sc.nextLine();
                        System.out.print("Travel Date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.next());
                        List<Flight> results = flightService.searchFlights(src, dest, date);
                        if (results==null) {
                            System.out.println("No flights found.");
                        }
                        else {
                            System.out.println(results);
                        }
                        break;
                    case 2:
                        System.out.print("Flight ID: "); String fid = sc.nextLine().trim();
                        System.out.print("Number of passengers: "); int n = Integer.parseInt(sc.nextLine().trim());
                        List<Passenger> pList = new ArrayList<>();
                        for (int i=0;i<n;i++){
                            System.out.println("Passenger " + (i+1));
                            System.out.print("Name: ");
                            String name = sc.next();
                            sc.nextLine();
                            System.out.print("Age: ");
                            int age = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Gender: ");
                            String gender = sc.next();
                            sc.nextLine();
                            System.out.print("Contact: ");
                            long contact = sc.nextLong();
                            sc.nextLine();
                            System.out.print("Email: ");
                            String email = sc.next();
                            sc.nextLine();
                            pList.add(new Passenger(name, age, gender, contact, email));
                        }
                        Booking b = bookingService.createBooking(fid, pList);
                        System.out.println("Booking successful. PNR: " + b.getBookingId() + " Amount: " + b.getTotalAmount());
                        break;
                    case 3:
                        System.out.print("Booking ID: ");
                        String bid = sc.next();
                        sc.nextLine();
                        Booking found = bookingService.getBooking(bid);
                        if (found == null)
                            System.out.println("Booking not found");
                        break;
                    case 4:
                        System.out.print("Booking ID: ");
                        String cancelId = sc.next();
                        Booking cancelled = bookingService.cancelBooking(cancelId);
                       if(cancelled==null) {
                           System.out.println("Booking Id not found");

                       }
                        break;
                    case 5:
                        System.out.println("Thank you for choosing ABC Travels.");
                        System.exit(0);
                    default:
                        System.out.println("Invalid option");
                }

            }
        }
 }




