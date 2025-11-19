package _27546.q4;

import java.time.LocalDate;
import java.util.Scanner;
public final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;

    public ProcurementReport(int id, LocalDate c, LocalDate u, String orgName, String addr, String email,
                             String deptName, String deptCode, String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity, String poNumber, LocalDate orderDate,
                             LocalDate deliveryDate, String deliveredBy, String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount, LocalDate reportDate) {
        super(id, c, u, orgName, addr, email, deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, deliveryDate, deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
    }

    public void generateReport() {
        summary = "Procurement Report: " + getInvoiceNo() + ", Amount: " + getInvoiceAmount();
        System.out.println(SID + ": " + summary);
    }

    public LocalDate getReportDate() { return reportDate; }
    public String getSummary() { return summary; }
}

