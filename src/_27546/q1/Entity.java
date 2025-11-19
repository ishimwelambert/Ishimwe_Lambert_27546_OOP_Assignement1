package _27546.q1;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;
import java.util.Scanner;
public class Entity {

    private final int id;
    private final LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        if (id <= 0)
            throw new IllegalArgumentException("id must be > 0");

        if (createdDate == null)
            throw new IllegalArgumentException("createdDate cannot be null");

        if (updatedDate == null)
            throw new IllegalArgumentException("updatedDate cannot be null");

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }

    public int getId() {
        return id;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        if (updatedDate == null)
            throw new IllegalArgumentException("updatedDate cannot be null");

        this.updatedDate = updatedDate;
    }
}

