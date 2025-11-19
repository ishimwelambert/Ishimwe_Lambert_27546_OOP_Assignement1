package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Supplier extends Department {
    private String supplierName, supplierTIN, contact;

    public Supplier(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                    String deptName, String deptCode, String supplierName, String supplierTIN, String contact) {
        super(id, c, u, orgName, addr, email, deptName, deptCode);
        setSupplierName(supplierName);
        setSupplierTIN(supplierTIN);
        setContact(contact);
    }

    public void setSupplierName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("supplierName required");
        this.supplierName = name.trim();
    }

    public void setSupplierTIN(String tin) {
        if (tin == null || !tin.matches("\\d{9}")) throw new IllegalArgumentException("TIN must be 9 digits");
        this.supplierTIN = tin;
    }

    public void setContact(String contact) {
        if (contact == null || !contact.matches("\\d{10}")) throw new IllegalArgumentException("contact must be 10 digits");
        this.contact = contact;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierTIN() { return supplierTIN; }
    public String getContact() { return contact; }
}
