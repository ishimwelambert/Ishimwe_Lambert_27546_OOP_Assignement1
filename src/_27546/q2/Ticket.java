package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;
    private double fareCalculated;

    public Ticket(int id, LocalDate c, LocalDate u,
                  String airportCode, String airportName, String airportLocation,
                  String airlineCode, String airlineName, String airlineEmail,
                  String flightNumber, String departureCode, String arrivalCode, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role,
                  String passengerName, int age, String gender, String contactPhone,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid) {
        super(id, c, u, airportCode, airportName, airportLocation, airlineCode, airlineName, airlineEmail,
                flightNumber, departureCode, arrivalCode, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, passengerName, age, gender, contactPhone, bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
    }

    // calculate fare based on base fare and travel class, taxes and possible discounts
    public double calculateFare(double baseFare, String travelClass) {
        double taxes = baseFare * 0.15; // 15% taxes
        double discount = 0.0;

        if ("Business".equalsIgnoreCase(travelClass)) {
            discount = baseFare * 0.05; // 5% discount for business
        } else if ("First".equalsIgnoreCase(travelClass)) {
            discount = baseFare * 0.10; // 10% discount for first class
        }
        fareCalculated = baseFare + taxes - discount;
        return fareCalculated;
    }

    public void issueTicket(String ticketNumber) {
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) throw new IllegalArgumentException("ticketNumber required");
        this.ticketNumber = ticketNumber.trim();
        this.issueDate = LocalDate.now();
        System.out.println(SID + ": Ticket issued #" + this.ticketNumber + " on " + this.issueDate);
    }

    public double getFareCalculated() { return fareCalculated; }
}