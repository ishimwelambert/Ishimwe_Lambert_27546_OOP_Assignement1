package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class PayrollPeriod extends Employee {
    private int month, year;
    private LocalDate startDate, endDate;

    public PayrollPeriod(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                         String deptName, String deptCode, String managerName,
                         int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                         int month, int year, LocalDate startDate, LocalDate endDate) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered);
        setMonth(month);
        setYear(year);
        setStartDate(startDate);
        setEndDate(endDate);
    }

    public void setMonth(int m) { if (m < 1 || m > 12) throw new IllegalArgumentException("month must be 1–12"); this.month = m; }
    public void setYear(int y) { if (y < 2000) throw new IllegalArgumentException("year ≥ 2000"); this.year = y; }
    public void setStartDate(LocalDate d) { if (d == null) throw new IllegalArgumentException("startDate required"); this.startDate = d; }
    public void setEndDate(LocalDate d) { if (d == null) throw new IllegalArgumentException("endDate required"); this.endDate = d; }

    public int getMonth() { return month; }
    public int getYear() { return year; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
}

