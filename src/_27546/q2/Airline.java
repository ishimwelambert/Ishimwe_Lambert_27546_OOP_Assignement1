package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Airline extends Airport {
    private String airlineCode; // 2-4 letters
    private String airlineName;
    private String contactEmail;

    public Airline(int id, LocalDate c, LocalDate u, String code, String airportName, String location,
                   String airlineCode, String airlineName, String contactEmail) {
        super(id, c, u, code, airportName, location);
        setAirlineCode(airlineCode);
        setAirlineName(airlineName);
        setContactEmail(contactEmail);
    }

    public String getAirlineCode() { return airlineCode; }
    public void setAirlineCode(String airlineCode) {
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}"))
            throw new IllegalArgumentException("airline code must be 2-4 letters");
        this.airlineCode = airlineCode.toUpperCase();
    }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) {
        if (airlineName == null || airlineName.trim().isEmpty()) throw new IllegalArgumentException("airline name required");
        this.airlineName = airlineName.trim();
    }

    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^.+@.+\\..+$")) throw new IllegalArgumentException("invalid email");
        this.contactEmail = contactEmail;
    }
}
