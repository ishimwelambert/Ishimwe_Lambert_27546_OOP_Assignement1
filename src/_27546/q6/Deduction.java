package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class Deduction extends SalaryStructure {
    private double rssbContribution, payeTax, loanDeduction;

    public Deduction(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, LocalDate startDate, LocalDate endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance);
        setRssbContribution(rssbContribution);
        setPayeTax(payeTax);
        setLoanDeduction(loanDeduction);
    }

    public void setRssbContribution(double r) { if (r < 0) throw new IllegalArgumentException("rssbContribution ≥ 0"); this.rssbContribution = r; }
    public void setPayeTax(double p) { if (p < 0) throw new IllegalArgumentException("payeTax ≥ 0"); this.payeTax = p; }
    public void setLoanDeduction(double l) { if (l < 0) throw new IllegalArgumentException("loanDeduction ≥ 0"); this.loanDeduction = l; }

    public double getRssbContribution() { return rssbContribution; }
    public double getPayeTax() { return payeTax; }
    public double getLoanDeduction() { return loanDeduction; }
}
