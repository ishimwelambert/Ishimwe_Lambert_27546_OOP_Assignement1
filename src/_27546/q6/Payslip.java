package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                   String deptName, String deptCode, String managerName,
                   int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   String payslipNumber) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus);
        this.payslipNumber = payslipNumber;
        this.issueDate = LocalDate.now();
        calculatePayroll();
    }

    public void generatePayslip() {
        System.out.printf(SID + ": Payslip #%s for %s%n", payslipNumber, getFullName());
        System.out.printf("Gross Salary: %.2f%n", getGrossSalary());
        System.out.printf("Total Deductions: %.2f%n", getTotalDeductions());
        System.out.printf("Net Salary: %.2f%n", getNetSalary());
        System.out.printf("Issued on: %s%n", issueDate);
    }
}
