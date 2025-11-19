package _27546.q3;
import java.time.LocalDate;
import java.util.Scanner;
 class TaxDataException extends Exception {
    public TaxDataException(String message) {
        super(message);
    }
}
public class Entity {
    private final int id;
    private final LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) throws TaxDataException {
        if (id <= 0) throw new TaxDataException("ID must be > 0");
        this.id = id;
        this.createdDate = createdDate != null ? createdDate : LocalDate.now();
        this.updatedDate = updatedDate != null ? updatedDate : LocalDate.now();
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDate d) throws TaxDataException {
        if (d == null) throw new TaxDataException("updatedDate cannot be null");
        this.updatedDate = d;
    }
}
