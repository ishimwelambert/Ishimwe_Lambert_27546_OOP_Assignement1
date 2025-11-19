package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class Allowance extends Deduction {
    private double overtimeHours, overtimeRate, bonus;

    public Allowance(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                     String deptName, String deptCode, String managerName,
                     int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                     int month, int year, LocalDate startDate, LocalDate endDate,
                     double basicPay, double transportAllowance, double housingAllowance,
                     double rssbContribution, double payeTax, double loanDeduction,
                     double overtimeHours, double overtimeRate, double bonus) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName,
                employeeID, fullName, position, baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction);
        setOvertimeHours(overtimeHours);
        setOvertimeRate(overtimeRate);
        setBonus(bonus);
    }

    public void setOvertimeHours(double h) { if (h < 0) throw new IllegalArgumentException("overtimeHours ≥ 0"); this.overtimeHours = h; }
    public void setOvertimeRate(double r) { if (r < 0) throw new IllegalArgumentException("overtimeRate ≥ 0"); this.overtimeRate = r; }
    public void setBonus(double b) { if (b < 0) throw new IllegalArgumentException("bonus ≥ 0"); this.bonus = b; }

    public double getOvertimeHours() { return overtimeHours; }
    public double getOvertimeRate() { return overtimeRate; }
    public double getBonus() { return bonus; }
}
