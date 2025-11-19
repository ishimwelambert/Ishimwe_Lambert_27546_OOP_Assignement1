package _27546.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final String SID = "27546";
    private static final Scanner SC = new Scanner(System.in);

    private static String readLineTrim(String prompt) {
        System.out.print(SID + ": " + prompt);
        String s = SC.nextLine();
        return s == null ? "" : s.trim();
    }

    public static void main(String[] args) {
        System.out.println(SID + ": Flight Booking System (Question 2)");
        try {

            // Read minimal flight + passenger info from user
            System.out.println(SID + ": Enter flight details");
            String flightNo = readLineTrim("Flight number (e.g., AB123): ");
            String depCode = readLineTrim("Departure IATA (3 uppercase letters): ").toUpperCase();
            String arrCode = readLineTrim("Arrival IATA (3 uppercase letters): ").toUpperCase();
            String airlineCode = readLineTrim("Airline code (2-4 letters): ").toUpperCase();
            String airlineName = readLineTrim("Airline name: ");
            double baseFare = Double.parseDouble(readLineTrim("Base fare (>0): "));

            System.out.println(SID + ": Enter passenger details");
            String pName = readLineTrim("Passenger full name: ");
            int pAge = Integer.parseInt(readLineTrim("Age: "));
            String pGender = readLineTrim("Gender (M/F): ").toUpperCase();
            String pPhone = readLineTrim("Contact phone (10 digits): ");
            String travelClass = readLineTrim("Travel class (Economy/Business/First): ");


            Ticket ticket = new Ticket(
                    1, LocalDate.now(), LocalDate.now(),
                    depCode, depCode + " Airport", "Unknown location",
                    airlineCode, airlineName,
                    "contact@" + airlineName.replaceAll("\\s+", "") + ".com",
                    flightNo, depCode, arrCode, baseFare,
                    "Captain John", "LIC123", 5,
                    "Crew A", "Purser",
                    pName, pAge, pGender, pPhone,
                    LocalDate.now(), "1A", travelClass,
                    LocalDate.now(), "Card", 0.0
            );

            double fare = ticket.calculateFare(baseFare, travelClass);
            System.out.printf(SID + ": Calculated fare for %s (class %s): %.2f%n",
                    pName, travelClass, fare);


            double paid;
            while (true) {
                paid = Double.parseDouble(readLineTrim("Enter amount to pay (>= fare): "));
                if (paid < fare) {
                    System.out.println(SID + ": Amount paid is less than fare.");
                } else break;
            }

            Ticket paidTicket = new Ticket(
                    1, LocalDate.now(), LocalDate.now(),
                    depCode, depCode + " Airport", "Unknown location",
                    airlineCode, airlineName,
                    "contact@" + airlineName.replaceAll("\\s+", "") + ".com",
                    flightNo, depCode, arrCode, baseFare,
                    "Captain John", "LIC123", 5,
                    "Crew A", "Purser",
                    pName, pAge, pGender, pPhone,
                    LocalDate.now(), "1A", travelClass,
                    LocalDate.now(), "Card", paid
            );

            paidTicket.issueTicket("TCK" + (System.currentTimeMillis() % 100000));

            System.out.printf(SID + ": Change: %.2f%n", (paid - fare));
            System.out.printf(SID + ": Fare recorded: %.2f%n",
                    paidTicket.getFareCalculated() == 0.0 ? fare : paidTicket.getFareCalculated()
            );

        } catch (IllegalArgumentException iae) {
            System.out.println(SID + ": Validation error - " + iae.getMessage());
        } catch (Exception ex) {
            System.out.println(SID + ": Error - " + ex.getMessage());
        } finally {
            SC.close();
        }
    }
}
