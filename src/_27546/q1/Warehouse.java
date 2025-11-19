package _27546.q1;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber; // 10 digits

    public Warehouse(int id, LocalDate createdDate, LocalDate updatedDate,
                     String warehouseName, String location, String contactNumber) {
        super(id, createdDate, updatedDate);
        setWarehouseName(warehouseName);
        setLocation(location);
        setContactNumber(contactNumber);
    }

    public String getWarehouseName() { return warehouseName; }
    public void setWarehouseName(String warehouseName) {
        if (warehouseName == null || warehouseName.trim().length() < 1)
            throw new IllegalArgumentException("warehouseName required");
        this.warehouseName = warehouseName.trim();
    }

    public String getLocation() { return location; }
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty())
            throw new IllegalArgumentException("location required");
        this.location = location.trim();
    }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !contactNumber.matches("\\d{10}"))
            throw new IllegalArgumentException("phone must be exactly 10 digits");
        this.contactNumber = contactNumber;
    }
}