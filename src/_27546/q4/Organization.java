package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Organization extends Entity {
    private String orgName, address, contactEmail;

    public Organization(int id, LocalDate c, LocalDate u, String orgName, String address, String contactEmail) {
        super(id, c, u);
        setOrgName(orgName);
        setAddress(address);
        setContactEmail(contactEmail);
    }

    public void setOrgName(String orgName) {
        if (orgName == null || orgName.trim().isEmpty()) throw new IllegalArgumentException("orgName required");
        this.orgName = orgName.trim();
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) throw new IllegalArgumentException("address required");
        this.address = address.trim();
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^.+@.+\\..+$")) throw new IllegalArgumentException("invalid email");
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }
}
