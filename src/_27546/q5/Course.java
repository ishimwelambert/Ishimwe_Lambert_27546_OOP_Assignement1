package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class Course extends Department {
    private String courseName, courseCode;
    private int credits;

    public Course(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead,
                  String courseName, String courseCode, int credits) {
        super(id, c, u, name, code, address, deptName, deptHead);
        setCourseName(courseName);
        setCourseCode(courseCode);
        setCredits(credits);
    }

    public void setCourseName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("courseName required"); this.courseName = n.trim(); }
    public void setCourseCode(String c) { if (c == null || c.trim().length() < 3) throw new IllegalArgumentException("courseCode must be ≥ 3 chars"); this.courseCode = c.trim(); }
    public void setCredits(int c) { if (c <= 0) throw new IllegalArgumentException("credits > 0"); this.credits = c; }

    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }
}