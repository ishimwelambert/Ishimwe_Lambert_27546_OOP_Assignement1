package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Flight extends Airline {
    private String flightNumber;  // e.g., AB123
    private String departureCode; // IATA
    private String arrivalCode;   // IATA
    private double baseFare;      // >0

    public Flight(int id, LocalDate c, LocalDate u,
                  String airportCode, String airportName, String airportLocation,
                  String airlineCode, String airlineName, String airlineEmail,
                  String flightNumber, String departureCode, String arrivalCode, double baseFare) {
        super(id, c, u, airportCode, airportName, airportLocation, airlineCode, airlineName, airlineEmail);
        setFlightNumber(flightNumber);
        setDepartureCode(departureCode);
        setArrivalCode(arrivalCode);
        setBaseFare(baseFare);
    }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) throw new IllegalArgumentException("flightNumber required");
        this.flightNumber = flightNumber.trim();
    }

    public String getDepartureCode() { return departureCode; }
    public void setDepartureCode(String departureCode) {
        if (departureCode == null || !departureCode.matches("[A-Z]{3}")) throw new IllegalArgumentException("departure code must be IATA 3 letters");
        this.departureCode = departureCode;
    }

    public String getArrivalCode() { return arrivalCode; }
    public void setArrivalCode(String arrivalCode) {
        if (arrivalCode == null || !arrivalCode.matches("[A-Z]{3}")) throw new IllegalArgumentException("arrival code must be IATA 3 letters");
        this.arrivalCode = arrivalCode;
    }

    public double getBaseFare() { return baseFare; }
    public void setBaseFare(double baseFare) {
        if (baseFare <= 0) throw new IllegalArgumentException("baseFare must be > 0");
        this.baseFare = baseFare;
    }
}
