package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Main {
    private static final String SID = "27546";
    private static final Scanner SC = new Scanner(System.in);
    private static String readLineTrim(String prompt) {
        System.out.print(SID + ": " + prompt);
        return SC.nextLine().trim();
    }
    public static void main(String[] args) {
        System.out.println(SID + ": Procurement Management System");
        try {

            String orgName = readLineTrim("Organization name: ");
            String email = readLineTrim("Contact email: ");
            String deptName = readLineTrim("Department name: ");
            String supplierName = readLineTrim("Supplier name: ");
            String productName = readLineTrim("Product name: ");
            double price = Double.parseDouble(readLineTrim("Unit price: "));
            int qty = Integer.parseInt(readLineTrim("Quantity: "));
            String poNo = readLineTrim("PO Number: ");
            double invoiceAmount = Double.parseDouble(readLineTrim("Invoice amount: "));

            ProcurementReport report = new ProcurementReport(
                    1, LocalDate.now(), LocalDate.now(),
                    orgName, "Address", email,
                    deptName, "D01", supplierName, "123456789", "0781234567",
                    productName, price, qty, poNo, LocalDate.now(),
                    LocalDate.now(), "DeliveryBy", "Inspector", "Passed", "Remarks",
                    "INV001", invoiceAmount, LocalDate.now()
            );

            report.generateReport();

        } catch (Exception e) {
            System.out.println(SID + ": Error - " + e.getMessage());
        } finally {
            SC.close();
        }
    }
}
