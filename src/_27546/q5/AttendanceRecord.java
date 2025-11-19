package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class AttendanceRecord extends ClassSession {
    private String status; // Present/Absent

    public AttendanceRecord(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, int studentID, int age,
                            LocalDate sessionDate, String topic, String status) {
        super(id, c, u, name, code, address, deptName, deptHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age, sessionDate, topic);
        setStatus(status);
    }

    public void setStatus(String s) { if (!s.equalsIgnoreCase("Present") && !s.equalsIgnoreCase("Absent")) throw new IllegalArgumentException("status must be Present/Absent"); this.status = s; }
    public String getStatus() { return status; }
}
