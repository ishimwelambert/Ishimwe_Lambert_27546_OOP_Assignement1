package _27546.q1;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
import java.util.Scanner;
public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone; // 10 digits

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^.+@.+\\..+$");

    public Supplier(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode);
        setSupplierName(supplierName);
        setSupplierEmail(supplierEmail);
        setSupplierPhone(supplierPhone);
    }

    public String getSupplierName() { return supplierName; }
    public void setSupplierName(String supplierName) {
        if (supplierName == null || supplierName.trim().isEmpty()) throw new IllegalArgumentException("supplierName required");
        this.supplierName = supplierName.trim();
    }

    public String getSupplierEmail() { return supplierEmail; }
    public void setSupplierEmail(String supplierEmail) {
        if (supplierEmail == null || !EMAIL_PATTERN.matcher(supplierEmail).matches())
            throw new IllegalArgumentException("invalid email");
        this.supplierEmail = supplierEmail;
    }

    public String getSupplierPhone() { return supplierPhone; }
    public void setSupplierPhone(String supplierPhone) {
        if (supplierPhone == null || !supplierPhone.matches("\\d{10}"))
            throw new IllegalArgumentException("supplier phone must be 10 digits");
        this.supplierPhone = supplierPhone;
    }
}