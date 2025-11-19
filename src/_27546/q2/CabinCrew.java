package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class CabinCrew extends Pilot {
    private String crewName;
    private String role; // e.g., Purser, Flight Attendant

    public CabinCrew(int id, LocalDate c, LocalDate u,
                     String airportCode, String airportName, String airportLocation,
                     String airlineCode, String airlineName, String airlineEmail,
                     String flightNumber, String departureCode, String arrivalCode, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role) {
        super(id, c, u, airportCode, airportName, airportLocation, airlineCode, airlineName, airlineEmail,
                flightNumber, departureCode, arrivalCode, baseFare, pilotName, licenseNumber, experienceYears);
        setCrewName(crewName);
        setRole(role);
    }

    public String getCrewName() { return crewName; }
    public void setCrewName(String crewName) {
        if (crewName == null || crewName.trim().isEmpty()) throw new IllegalArgumentException("crewName required");
        this.crewName = crewName.trim();
    }

    public String getRole() { return role; }
    public void setRole(String role) {
        if (role == null || role.trim().isEmpty()) throw new IllegalArgumentException("role required");
        this.role = role.trim();
    }
}

