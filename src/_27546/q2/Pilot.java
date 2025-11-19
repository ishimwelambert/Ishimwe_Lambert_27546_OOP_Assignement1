package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears; // >= 2

    public Pilot(int id, LocalDate c, LocalDate u,
                 String airportCode, String airportName, String airportLocation,
                 String airlineCode, String airlineName, String airlineEmail,
                 String flightNumber, String departureCode, String arrivalCode, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, c, u, airportCode, airportName, airportLocation, airlineCode, airlineName, airlineEmail,
                flightNumber, departureCode, arrivalCode, baseFare);
        setPilotName(pilotName);
        setLicenseNumber(licenseNumber);
        setExperienceYears(experienceYears);
    }

    public String getPilotName() { return pilotName; }
    public void setPilotName(String pilotName) {
        if (pilotName == null || pilotName.trim().isEmpty()) throw new IllegalArgumentException("pilotName required");
        this.pilotName = pilotName.trim();
    }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) throw new IllegalArgumentException("license required");
        this.licenseNumber = licenseNumber.trim();
    }

    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 2) throw new IllegalArgumentException("experienceYears must be >= 2");
        this.experienceYears = experienceYears;
    }
}

