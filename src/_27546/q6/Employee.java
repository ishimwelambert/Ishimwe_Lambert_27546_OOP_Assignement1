package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class Employee extends Department {
    private int employeeID;
    private String fullName, position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                    String deptName, String deptCode, String managerName,
                    int employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered) {
        super(id, c, u, orgName, orgCode, rssbNumber, email, deptName, deptCode, managerName);
        setEmployeeID(employeeID);
        setFullName(fullName);
        setPosition(position);
        setBaseSalary(baseSalary);
        setRssbRegistered(rssbRegistered);
    }

    public void setEmployeeID(int id) { if (id < 1000) throw new IllegalArgumentException("employeeID ≥ 1000"); this.employeeID = id; }
    public void setFullName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("fullName required"); this.fullName = n.trim(); }
    public void setPosition(String p) { if (p == null || p.trim().isEmpty()) throw new IllegalArgumentException("position required"); this.position = p.trim(); }
    public void setBaseSalary(double s) { if (s <= 0) throw new IllegalArgumentException("baseSalary > 0"); this.baseSalary = s; }
    public void setRssbRegistered(boolean r) { this.rssbRegistered = r; }

    public int getEmployeeID() { return employeeID; }
    public String getFullName() { return fullName; }
    public String getPosition() { return position; }
    public double getBaseSalary() { return baseSalary; }
    public boolean isRssbRegistered() { return rssbRegistered; }
}
