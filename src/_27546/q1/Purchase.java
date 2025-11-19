package _27546.q1;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
public class Purchase extends StockItem {
    private LocalDate purchaseDate;
    private int purchasedQuantity;
    private String purchasedFromSupplier;

    public Purchase(int id, LocalDate createdDate, LocalDate updatedDate,
                    String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    LocalDate purchaseDate, int purchasedQuantity, String purchasedFromSupplier) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone, productName, unitPrice, stockLimit, quantityAvailable, reorderLevel);
        setPurchaseDate(purchaseDate);
        setPurchasedQuantity(purchasedQuantity);
        setPurchasedFromSupplier(purchasedFromSupplier);
    }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) {
        if (purchaseDate == null) throw new IllegalArgumentException("purchaseDate required");
        this.purchaseDate = purchaseDate;
    }

    public int getPurchasedQuantity() { return purchasedQuantity; }
    public void setPurchasedQuantity(int purchasedQuantity) {
        if (purchasedQuantity <= 0) throw new IllegalArgumentException("purchasedQuantity must be >0");
        this.purchasedQuantity = purchasedQuantity;
    }

    public String getPurchasedFromSupplier() { return purchasedFromSupplier; }
    public void setPurchasedFromSupplier(String purchasedFromSupplier) {
        if (purchasedFromSupplier == null || purchasedFromSupplier.trim().isEmpty())
            throw new IllegalArgumentException("purchasedFromSupplier required");
        this.purchasedFromSupplier = purchasedFromSupplier.trim();
    }
}