package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class Institution extends Entity {
    private String institutionName, code, address;

    public Institution(int id, LocalDate c, LocalDate u, String name, String code, String address) {
        super(id, c, u);
        setInstitutionName(name);
        setCode(code);
        setAddress(address);
    }

    public void setInstitutionName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("institutionName required"); this.institutionName = n.trim(); }
    public void setCode(String c) { if (c == null || c.trim().length() < 3) throw new IllegalArgumentException("code must be ≥ 3 chars"); this.code = c.trim(); }
    public void setAddress(String a) { if (a == null || a.trim().isEmpty()) throw new IllegalArgumentException("address required"); this.address = a.trim(); }

    public String getInstitutionName() { return institutionName; }
    public String getCode() { return code; }
    public String getAddress() { return address; }
}
