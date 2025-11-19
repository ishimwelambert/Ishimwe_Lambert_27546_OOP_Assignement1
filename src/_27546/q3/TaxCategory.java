package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                       String categoryName, double rate, String code) throws TaxDataException {
        super(id, c, u, authorityName, region, email);
        setCategoryName(categoryName);
        setRate(rate);
        setCode(code);
    }

    public void setCategoryName(String categoryName) throws TaxDataException {
        if (categoryName == null || categoryName.isBlank())
            throw new TaxDataException("categoryName required");
        this.categoryName = categoryName;
    }

    public void setRate(double rate) throws TaxDataException {
        if (rate <= 0) throw new TaxDataException("rate must be > 0");
        this.rate = rate;
    }

    public void setCode(String code) throws TaxDataException {
        if (code == null || code.length() < 3) throw new TaxDataException("code must be ≥ 3 chars");
        this.code = code;
    }

    public String getCategoryName() { return categoryName; }
    public double getRate() { return rate; }
    public String getCode() { return code; }
}

