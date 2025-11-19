package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Delivery extends PurchaseOrder {
    private LocalDate deliveryDate;
    private String deliveredBy;

    public Delivery(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                    String deptName, String deptCode, String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity, String poNumber, LocalDate orderDate,
                    LocalDate deliveryDate, String deliveredBy) {
        super(id, c, u, orgName, addr, email, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, orderDate);
        setDeliveryDate(deliveryDate);
        setDeliveredBy(deliveredBy);
    }

    public void setDeliveryDate(LocalDate d) { if (d == null) throw new IllegalArgumentException("deliveryDate required"); this.deliveryDate = d; }
    public void setDeliveredBy(String by) { if (by == null || by.trim().isEmpty()) throw new IllegalArgumentException("deliveredBy required"); this.deliveredBy = by.trim(); }

    public LocalDate getDeliveryDate() { return deliveryDate; }
    public String getDeliveredBy() { return deliveredBy; }
}
