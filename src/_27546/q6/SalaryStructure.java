package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class SalaryStructure extends PayrollPeriod {
    private double basicPay, transportAllowance, housingAllowance;

    public SalaryStructure(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                           String deptName, String deptCode, String managerName,
                           int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                           int month, int year, LocalDate startDate, LocalDate endDate,
                           double basicPay, double transportAllowance, double housingAllowance) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
                month, year, startDate, endDate);
        setBasicPay(basicPay);
        setTransportAllowance(transportAllowance);
        setHousingAllowance(housingAllowance);
    }

    public void setBasicPay(double b) { if (b < 0) throw new IllegalArgumentException("basicPay ≥ 0"); this.basicPay = b; }
    public void setTransportAllowance(double t) { if (t < 0) throw new IllegalArgumentException("transportAllowance ≥ 0"); this.transportAllowance = t; }
    public void setHousingAllowance(double h) { if (h < 0) throw new IllegalArgumentException("housingAllowance ≥ 0"); this.housingAllowance = h; }

    public double getBasicPay() { return basicPay; }
    public double getTransportAllowance() { return transportAllowance; }
    public double getHousingAllowance() { return housingAllowance; }
}
