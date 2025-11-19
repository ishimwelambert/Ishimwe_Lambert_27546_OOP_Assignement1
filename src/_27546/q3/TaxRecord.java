package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, LocalDate paymentDate, double paymentAmount,
                     String receiptNo) throws TaxDataException {
        super(id, c, u, authorityName, region, email, categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, paymentDate, paymentAmount);
        setReceiptNo(receiptNo);
        this.totalTax = getAssessedTax();
    }

    public void setReceiptNo(String receiptNo) throws TaxDataException {
        if (receiptNo == null || receiptNo.isBlank())
            throw new TaxDataException("receiptNo required");
        this.receiptNo = receiptNo;
    }

    public String getReceiptNo() { return receiptNo; }
    public double getTotalTax() { return totalTax; }
}

