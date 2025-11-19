package _27546.q1;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
public class Main {

    private static final Scanner SC = new Scanner(System.in);
private static String readLineSafe() {
    String s = SC.nextLine();
    if (s == null) return "";
    return s.trim();
}
public static void main(String[] args) {
    System.out.println("=== Inventory / StockReport Demo ===");
    StockReport report = new StockReport(LocalDate.now(), "Monthly summary");

    try {

        System.out.println("\nEnter Warehouse details:");
        System.out.print("Warehouse id (>0): ");
        int whId = Integer.parseInt(readNonEmptyToken());
        System.out.print("Warehouse name: ");
        String whName = readLineSafe();
        System.out.print("Location: ");
        String whLocation = readLineSafe();
        System.out.print("Contact phone (10 digits): ");
        String whPhone = readLineSafe();


        System.out.println("\nEnter Category details:");
        System.out.print("Category name: ");
        String catName = readLineSafe();
        System.out.print("Category code (alphanumeric >=3): ");
        String catCode = readLineSafe();

        System.out.println("\nEnter Supplier details:");
        System.out.print("Supplier name: ");
        String supName = readLineSafe();
        System.out.print("Supplier email: ");
        String supEmail = readLineSafe();
        System.out.print("Supplier phone (10 digits): ");
        String supPhone = readLineSafe();

        System.out.println("\nEnter Product details:");
        System.out.print("Product id (>0): ");
        int prodId = Integer.parseInt(readNonEmptyToken());
        System.out.print("Product name: ");
        String prodName = readLineSafe();
        System.out.print("Unit price (>0): ");
        double unitPrice = Double.parseDouble(readNonEmptyToken());
        System.out.print("Stock limit (>=0): ");
        int stockLimit = Integer.parseInt(readNonEmptyToken());
        System.out.print("Initial quantity (>=0): ");
        int initQty = Integer.parseInt(readNonEmptyToken());
        System.out.print("Reorder level (>=0): ");
        int reorder = Integer.parseInt(readNonEmptyToken());

        StockItem item = new StockItem(prodId, LocalDate.now(), LocalDate.now(),
                whName, whLocation, whPhone,
                catName, catCode,
                supName, supEmail, supPhone,
                prodName, unitPrice, stockLimit,
                initQty, reorder);

        report.addProduct(item);
        System.out.println("Product added to inventory: " + prodName + " (qty=" + initQty + ")");


        System.out.println("\nRecord a purchase for product '" + prodName + "':");
        System.out.print("Purchase qty (>0): ");
        int purchasedQty = Integer.parseInt(readNonEmptyToken());
        System.out.print("Purchase supplier name: ");
        String purchasedFrom = readLineSafe();

        Purchase p = new Purchase(prodId + 1000, LocalDate.now(), LocalDate.now(),
                whName, whLocation, whPhone,
                catName, catCode,
                supName, supEmail, supPhone,
                prodName, unitPrice, stockLimit,
                initQty, reorder,
                LocalDate.now(), purchasedQty, purchasedFrom);

        report.recordPurchase(p);
        System.out.println("Purchase recorded. Inventory updated.");


        System.out.println("\nRecord a sale for product '" + prodName + "':");
        System.out.print("Sale qty (>0): ");
        int soldQty = Integer.parseInt(readNonEmptyToken());
        System.out.print("Customer name: ");
        String custName = readLineSafe();

        Sale s = new Sale(prodId + 2000, LocalDate.now(), LocalDate.now(),
                whName, whLocation, whPhone,
                catName, catCode,
                supName, supEmail, supPhone,
                prodName, unitPrice, stockLimit,
                initQty + purchasedQty, reorder,
                LocalDate.now(), purchasedQty, purchasedFrom,
                LocalDate.now(), soldQty, custName);

        String saleResult = report.recordSale(s);
        System.out.println(saleResult);


        report.generateReport();

    } catch (IllegalArgumentException iae) {
        System.out.println("Input validation error: " + iae.getMessage());
    } catch (Exception ex) {
        System.out.println("Unexpected error: " + ex.getMessage());
    } finally {
        SC.close();
    }
}


private static String readNonEmptyToken() {
    String token;
    do {
        token = SC.nextLine();
        if (token == null) token = "";
        token = token.trim();
    } while (token.isEmpty());
    return token;
}
}
