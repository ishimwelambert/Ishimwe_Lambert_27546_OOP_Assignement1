package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Payment extends Booking {
    private LocalDate paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(int id, LocalDate c, LocalDate u,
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
                crewName, role, passengerName, age, gender, contactPhone, bookingDate, seatNumber, travelClass);
        setPaymentDate(paymentDate);
        setPaymentMethod(paymentMethod);
        setAmountPaid(amountPaid);
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) {
        if (paymentDate == null) throw new IllegalArgumentException("paymentDate required");
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) throw new IllegalArgumentException("paymentMethod required");
        this.paymentMethod = paymentMethod.trim();
    }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) {
        if (amountPaid <= 0) throw new IllegalArgumentException("amountPaid must be > 0");
        this.amountPaid = amountPaid;
    }
}
