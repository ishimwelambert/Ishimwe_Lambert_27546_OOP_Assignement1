package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class Student extends Instructor {
    private String studentName;
    private int studentID, age;

    public Student(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, int studentID, int age) {
        super(id, c, u, name, code, address, deptName, deptHead, courseName, courseCode, credits, instructorName, email, phone);
        setStudentName(studentName);
        setStudentID(studentID);
        setAge(age);
    }

    public void setStudentName(String n) { if (n == null || n.trim().isEmpty()) throw new IllegalArgumentException("studentName required"); this.studentName = n.trim(); }
    public void setStudentID(int id) { if (id < 1000) throw new IllegalArgumentException("studentID ≥ 1000"); this.studentID = id; }
    public void setAge(int age) { if (age <= 0) throw new IllegalArgumentException("age > 0"); this.age = age; }

    public String getStudentName() { return studentName; }
    public int getStudentID() { return studentID; }
    public int getAge() { return age; }
}
