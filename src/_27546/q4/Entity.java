package _27546.q4;
import java.time.LocalDate;
import java.util.Scanner;
public class Entity {
    private final int id;
    private final LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDate d) { if (d == null) throw new IllegalArgumentException("updatedDate cannot be null"); this.updatedDate = d; }
}

