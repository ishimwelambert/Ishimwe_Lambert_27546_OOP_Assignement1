package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Booking extends Passenger {
    private LocalDate bookingDate;
    private String seatNumber;
    private String travelClass; // Economy, Business, First

    public Booking(int id, LocalDate c, LocalDate u,
                   String airportCode, String airportName, String airportLocation,
                   String airlineCode, String airlineName, String airlineEmail,
                   String flightNumber, String departureCode, String arrivalCode, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role,
                   String passengerName, int age, String gender, String contactPhone,
                   LocalDate bookingDate, String seatNumber, String travelClass) {
        super(id, c, u, airportCode, airportName, airportLocation, airlineCode, airlineName, airlineEmail,
                flightNumber, departureCode, arrivalCode, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, passengerName, age, gender, contactPhone);
        setBookingDate(bookingDate);
        setSeatNumber(seatNumber);
        setTravelClass(travelClass);
    }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) {
        if (bookingDate == null) throw new IllegalArgumentException("bookingDate required");
        this.bookingDate = bookingDate;
    }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) throw new IllegalArgumentException("seatNumber required");
        this.seatNumber = seatNumber.trim();
    }

    public String getTravelClass() { return travelClass; }
    public void setTravelClass(String travelClass) {
        if (travelClass == null || !(travelClass.equalsIgnoreCase("Economy") || travelClass.equalsIgnoreCase("Business") || travelClass.equalsIgnoreCase("First")))
            throw new IllegalArgumentException("travelClass must be Economy, Business, or First");
        this.travelClass = travelClass;
    }
}
