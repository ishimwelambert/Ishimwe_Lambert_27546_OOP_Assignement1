package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class Payroll extends Allowance {
    protected double grossSalary, totalDeductions, netSalary;

    public Payroll(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);
    }

    public void calculatePayroll() {
        grossSalary = getBasicPay() + getTransportAllowance() + getHousingAllowance() + (overtimeHours * overtimeRate) + bonus;
        totalDeductions = getRssbContribution() + getPayeTax() + getLoanDeduction();
        netSalary = grossSalary - totalDeductions;
    }

    public double getGrossSalary() { return grossSalary; }
    public double getTotalDeductions() { return totalDeductions; }
    public double getNetSalary() { return netSalary; }
}
