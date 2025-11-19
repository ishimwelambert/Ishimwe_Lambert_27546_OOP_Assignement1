package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, LocalDate c, LocalDate u, String authorityName, String region, String email) throws TaxDataException {
        super(id, c, u);
        setAuthorityName(authorityName);
        setRegion(region);
        setEmail(email);
    }

    public void setAuthorityName(String authorityName) throws TaxDataException {
        if (authorityName == null || authorityName.isBlank())
            throw new TaxDataException("authorityName required");
        this.authorityName = authorityName;
    }

    public void setRegion(String region) throws TaxDataException {
        if (region == null || region.isBlank()) throw new TaxDataException("region required");
        this.region = region;
    }

    public void setEmail(String email) throws TaxDataException {
        if (email == null || !email.matches("^.+@.+\\..+$")) throw new TaxDataException("invalid email");
        this.email = email;
    }

    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }
}

