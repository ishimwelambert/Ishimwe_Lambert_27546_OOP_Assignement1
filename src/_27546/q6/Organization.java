package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;
public class Organization extends Entity {
    private String orgName, orgCode, rssbNumber, contactEmail;

    public Organization(int id, LocalDate c, LocalDate u, String orgName, String orgCode, String rssbNumber, String email) {
        super(id, c, u);
        setOrgName(orgName);
        setOrgCode(orgCode);
        setRssbNumber(rssbNumber);
        setContactEmail(email);
    }

    public void setOrgName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("orgName required"); this.orgName = n.trim(); }
    public void setOrgCode(String c) { if (c == null || c.trim().length() < 3) throw new IllegalArgumentException("orgCode ≥ 3 chars"); this.orgCode = c.trim(); }
    public void setRssbNumber(String r) { if (r == null || !r.matches("\\d{8}")) throw new IllegalArgumentException("rssbNumber must be 8 digits"); this.rssbNumber = r; }
    public void setContactEmail(String e) { if (e == null || !e.matches("^.+@.+\\..+$")) throw new IllegalArgumentException("invalid email"); this.contactEmail = e; }

    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }
}
