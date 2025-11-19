package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;

    public Invoice(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                   String deptName, String deptCode, String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity, String poNumber, LocalDate orderDate,
                   LocalDate deliveryDate, String deliveredBy, String inspectorName, String status, String remarks,
                   String invoiceNo, double invoiceAmount) {
        super(id, c, u, orgName, addr, email, deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, deliveryDate, deliveredBy, inspectorName, status, remarks);
        setInvoiceNo(invoiceNo);
        setInvoiceAmount(invoiceAmount);
    }

    public void setInvoiceNo(String no) { if (no == null || no.trim().isEmpty()) throw new IllegalArgumentException("invoiceNo required"); this.invoiceNo = no.trim(); }
    public void setInvoiceAmount(double amt) { if (amt <= 0) throw new IllegalArgumentException("invoiceAmount > 0"); this.invoiceAmount = amt; }

    public String getInvoiceNo() { return invoiceNo; }
    public double getInvoiceAmount() { return invoiceAmount; }
}
