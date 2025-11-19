package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Department extends Organization {
    private String deptName, deptCode;

    public Department(int id, LocalDate c, LocalDate u, String orgName, String address, String email, String deptName, String deptCode) {
        super(id, c, u, orgName, address, email);
        setDeptName(deptName);
        setDeptCode(deptCode);
    }

    public void setDeptName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) throw new IllegalArgumentException("deptName required");
        this.deptName = deptName.trim();
    }

    public void setDeptCode(String deptCode) {
        if (deptCode == null || deptCode.length() < 3) throw new IllegalArgumentException("deptCode must be ≥ 3 chars");
        this.deptCode = deptCode.trim();
    }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
}
