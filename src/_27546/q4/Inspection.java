package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Inspection extends Delivery {
    private String inspectorName, status, remarks;

    public Inspection(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                      String deptName, String deptCode, String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity, String poNumber, LocalDate orderDate,
                      LocalDate deliveryDate, String deliveredBy, String inspectorName, String status, String remarks) {
        super(id, c, u, orgName, addr, email, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate, deliveryDate, deliveredBy);
        setInspectorName(inspectorName);
        setStatus(status);
        setRemarks(remarks);
    }

    public void setInspectorName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("inspectorName required"); this.inspectorName = n.trim(); }
    public void setStatus(String s) { if (!s.equalsIgnoreCase("Passed") && !s.equalsIgnoreCase("Failed")) throw new IllegalArgumentException("status must be Passed/Failed"); this.status = s; }
    public void setRemarks(String r) { this.remarks = r == null ? "" : r.trim(); }

    public String getInspectorName() { return inspectorName; }
    public String getStatus() { return status; }
    public String getRemarks() { return remarks; }
}