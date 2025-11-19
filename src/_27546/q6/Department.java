package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class Department extends Organization {
    private String deptName, deptCode, managerName;

    public Department(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email,
                      String deptName, String deptCode, String managerName) {
        super(id, c, u, orgName, orgCode, rssbNumber, email);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManagerName(managerName);
    }

    public void setDeptName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("deptName required"); this.deptName = n.trim(); }
    public void setDeptCode(String c) { if (c == null || c.trim().length() < 3) throw new IllegalArgumentException("deptCode ≥ 3 chars"); this.deptCode = c.trim(); }
    public void setManagerName(String m) { if (m == null || m.trim().isEmpty()) throw new IllegalArgumentException("managerName required"); this.managerName = m.trim(); }

    public String getDeptName() { return deptName; }
    public String getDeptCode() { return deptCode; }
    public String getManagerName() { return managerName; }
}

