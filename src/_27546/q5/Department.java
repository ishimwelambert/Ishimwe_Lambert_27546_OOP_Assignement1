package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class Department extends Institution {
    private String departmentName, departmentHead;

    public Department(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead) {
        super(id, c, u, name, code, address);
        setDepartmentName(deptName);
        setDepartmentHead(deptHead);
    }

    public void setDepartmentName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("departmentName required"); this.departmentName = n.trim(); }
    public void setDepartmentHead(String h) { if (h == null || h.trim().isEmpty()) throw new IllegalArgumentException("departmentHead required"); this.departmentHead = h.trim(); }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentHead() { return departmentHead; }
}
