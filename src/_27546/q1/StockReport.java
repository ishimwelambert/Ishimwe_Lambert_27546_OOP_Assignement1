package _27546.q1;
import java.util.Scanner;
import java.time.LocalDate;
import java.util.*;

public class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(LocalDate reportDate, String remarks) {
        super();
        setReportDate(reportDate);
        setRemarks(remarks);
    }

    public LocalDate getReportDate() { return reportDate; }
    public void setReportDate(LocalDate reportDate) {
        if (reportDate == null) throw new IllegalArgumentException("reportDate required");
        this.reportDate = reportDate;
    }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks == null ? "" : remarks; }

    /**
     * generateReport(): Summarizes total stock items, total stock value, and total sales value.
     */
    public void generateReport() {
        List<StockItem> items = getProducts();
        List<Sale> sales = getSales();

        int totalItems = items.stream().mapToInt(StockItem::getQuantityAvailable).sum();
        double stockValue = items.stream().mapToDouble(i -> i.getQuantityAvailable() * i.getUnitPrice()).sum();

        double totalSalesValue = sales.stream().mapToDouble(s -> s.getSoldQuantity() * s.getUnitPrice()).sum();
        int totalSalesQty = sales.stream().mapToInt(Sale::getSoldQuantity).sum();

        System.out.println("\n======= STOCK REPORT =======");
        System.out.println("Report date : " + getReportDate());
        System.out.println("Remarks     : " + getRemarks());
        System.out.println("---------------------------");
        System.out.println("Total distinct products in inventory: " + items.size());
        System.out.println("Total items available (sum qty): " + totalItems);
        System.out.printf("Total stock value: %.2f\n", stockValue);
        System.out.println("Total sales transactions: " + sales.size());
        System.out.println("Total sold quantity: " + totalSalesQty);
        System.out.printf("Total sales value: %.2f\n", totalSalesValue);
        System.out.println("============================\n");
    }
}
