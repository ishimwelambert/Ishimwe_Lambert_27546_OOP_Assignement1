package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class Employer extends Taxpayer {
    private String employerName;
    private String employerTIN;
    private String contact;

    public Employer(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact) throws TaxDataException {
        super(id, c, u, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address);
        setEmployerName(employerName);
        setEmployerTIN(employerTIN);
        setContact(contact);
    }

    public void setEmployerName(String employerName) throws TaxDataException {
        if (employerName == null || employerName.isBlank())
            throw new TaxDataException("employerName required");
        this.employerName = employerName;
    }

    public void setEmployerTIN(String employerTIN) throws TaxDataException {
        if (employerTIN == null || !employerTIN.matches("\\d{9}"))
            throw new TaxDataException("employerTIN must be 9 digits");
        this.employerTIN = employerTIN;
    }

    public void setContact(String contact) throws TaxDataException {
        if (contact == null || !contact.matches("\\d{10}"))
            throw new TaxDataException("contact must be 10 digits");
        this.contact = contact;
    }

    public String getEmployerName() { return employerName; }
    public String getEmployerTIN() { return employerTIN; }
    public String getContact() { return contact; }
}