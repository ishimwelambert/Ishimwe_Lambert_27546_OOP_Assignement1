package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Passenger extends CabinCrew {
    private String passengerName;
    private int age;
    private String gender;
    private String contactPhone; // 10 digits

    public Passenger(int id, LocalDate c, LocalDate u,
                     String airportCode, String airportName, String airportLocation,
                     String airlineCode, String airlineName, String airlineEmail,
                     String flightNumber, String departureCode, String arrivalCode, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role,
                     String passengerName, int age, String gender, String contactPhone) {
        super(id, c, u, airportCode, airportName, airportLocation, airlineCode, airlineName, airlineEmail,
                flightNumber, departureCode, arrivalCode, baseFare, pilotName, licenseNumber, experienceYears, crewName, role);
        setPassengerName(passengerName);
        setAge(age);
        setGender(gender);
        setContactPhone(contactPhone);
    }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) {
        if (passengerName == null || passengerName.trim().isEmpty()) throw new IllegalArgumentException("passengerName required");
        this.passengerName = passengerName.trim();
    }

    public int getAge() { return age; }
    public void setAge(int age) { if (age <= 0) throw new IllegalArgumentException("age must be > 0"); this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) {
        if (gender == null || (!gender.equalsIgnoreCase("M") && !gender.equalsIgnoreCase("F")))
            throw new IllegalArgumentException("gender must be 'M' or 'F'");
        this.gender = gender.toUpperCase();
    }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) {
        if (contactPhone == null || !contactPhone.matches("\\d{10}")) throw new IllegalArgumentException("contactPhone must be 10 digits");
        this.contactPhone = contactPhone;
    }
}