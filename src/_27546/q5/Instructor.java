package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class Instructor extends Course {
    private String instructorName, email, phone;

    public Instructor(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, c, u, name, code, address, deptName, deptHead, courseName, courseCode, credits);
        setInstructorName(instructorName);
        setEmail(email);
        setPhone(phone);
    }

    public void setInstructorName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("instructorName required"); this.instructorName = n.trim(); }
    public void setEmail(String e) { if (e == null || !e.matches("^.+@.+\\..+$")) throw new IllegalArgumentException("invalid email"); this.email = e; }
    public void setPhone(String p) { if (p == null || !p.matches("\\d{10}")) throw new IllegalArgumentException("phone must be 10 digits"); this.phone = p; }

    public String getInstructorName() { return instructorName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}

