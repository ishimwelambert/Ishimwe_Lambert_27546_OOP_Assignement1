package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Product extends Supplier {
    private String productName;
    private double unitPrice;
    private int quantity;

    public Product(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                   String deptName, String deptCode, String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, c, u, orgName, addr, email, deptName, deptCode, supplierName, supplierTIN, contact);
        setProductName(productName);
        setUnitPrice(unitPrice);
        setQuantity(quantity);
    }

    public void setProductName(String name) { if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("productName required"); this.productName = name.trim(); }
    public void setUnitPrice(double price) { if (price <= 0) throw new IllegalArgumentException("unitPrice > 0"); this.unitPrice = price; }
    public void setQuantity(int qty) { if (qty < 0) throw new IllegalArgumentException("quantity >= 0"); this.quantity = qty; }

    public String getProductName() { return productName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
}
