package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class PurchaseOrder extends Product {
    private String poNumber;
    private LocalDate orderDate;
    private double totalAmount;

    public PurchaseOrder(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                         String deptName, String deptCode, String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity, String poNumber, LocalDate orderDate) {
        super(id, c, u, orgName, addr, email, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity);
        setPoNumber(poNumber);
        setOrderDate(orderDate);
        this.totalAmount = unitPrice * quantity;
    }

    public void setPoNumber(String poNumber) {
        if (poNumber == null || poNumber.trim().length() < 3) throw new IllegalArgumentException("poNumber must be ≥ 3 chars");
        this.poNumber = poNumber.trim();
    }

    public void setOrderDate(LocalDate orderDate) { if (orderDate == null) throw new IllegalArgumentException("orderDate required"); this.orderDate = orderDate; }

    public String getPoNumber() { return poNumber; }
    public LocalDate getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }
}

