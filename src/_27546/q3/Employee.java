package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class Employee extends Employer {
    private String employeeName;
    private double salary;
    private String employeeTIN;

    public Employee(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address,
                    String employerName, String employerTIN, String contact,
                    String employeeName, double salary, String employeeTIN) throws TaxDataException {
        super(id, c, u, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact);
        setEmployeeName(employeeName);
        setSalary(salary);
        setEmployeeTIN(employeeTIN);
    }

    public void setEmployeeName(String employeeName) throws TaxDataException {
        if (employeeName == null || employeeName.isBlank())
            throw new TaxDataException("employeeName required");
        this.employeeName = employeeName;
    }

    public void setSalary(double salary) throws TaxDataException {
        if (salary <= 0) throw new TaxDataException("salary must be > 0");
        this.salary = salary;
    }

    public void setEmployeeTIN(String employeeTIN) throws TaxDataException {
        if (employeeTIN == null || !employeeTIN.matches("\\d{9}"))
            throw new TaxDataException("employeeTIN must be 9 digits");
        this.employeeTIN = employeeTIN;
    }

    public String getEmployeeName() { return employeeName; }
    public double getSalary() { return salary; }
    public String getEmployeeTIN() { return employeeTIN; }
}
