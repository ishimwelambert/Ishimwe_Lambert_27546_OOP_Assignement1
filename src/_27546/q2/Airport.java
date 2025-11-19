package _27546.q2;
import java.time.LocalDate;
import java.util.Scanner;
public class Airport extends Entity {
    private String code;      // IATA code, 3 letters
    private String name;
    private String location;

    public Airport(int id, LocalDate c, LocalDate u, String code, String name, String location) {
        super(id, c, u);
        setCode(code);
        setName(name);
        setLocation(location);
    }

    public String getCode() { return code; }
    public void setCode(String code) {
        if (code == null || !code.matches("[A-Z]{3}"))
            throw new IllegalArgumentException("airport code must be 3 uppercase letters (IATA)");
        this.code = code;
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("airport name required");
        this.name = name.trim();
    }

    public String getLocation() { return location; }
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) throw new IllegalArgumentException("location required");
        this.location = location.trim();
    }
}


