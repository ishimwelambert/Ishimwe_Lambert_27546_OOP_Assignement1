package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, LocalDate c, LocalDate u, String authorityName, String region, String email,
                    String categoryName, double rate, String code,
                    String tin, String taxpayerName, String address) throws TaxDataException {
        super(id, c, u, authorityName, region, email, categoryName, rate, code);
        setTin(tin);
        setTaxpayerName(taxpayerName);
        setAddress(address);
    }

    public void setTin(String tin) throws TaxDataException {
        if (tin == null || !tin.matches("\\d{9}")) throw new TaxDataException("TIN must be 9 digits");
        this.tin = tin;
    }

    public void setTaxpayerName(String taxpayerName) throws TaxDataException {
        if (taxpayerName == null || taxpayerName.isBlank()) throw new TaxDataException("taxpayerName required");
        this.taxpayerName = taxpayerName;
    }

    public void setAddress(String address) throws TaxDataException {
        if (address == null || address.isBlank()) throw new TaxDataException("address required");
        this.address = address;
    }

    public String getTin() { return tin; }
    public String getTaxpayerName() { return taxpayerName; }
    public String getAddress() { return address; }
}
