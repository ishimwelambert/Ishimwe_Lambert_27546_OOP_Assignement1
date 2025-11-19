package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class LeaveRequest extends AttendanceRecord {
    private LocalDate requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, int studentID, int age,
                        LocalDate sessionDate, String topic, String status,
                        LocalDate requestDate, String reason, boolean approved) {
        super(id, c, u, name, code, address, deptName, deptHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age, sessionDate, topic, status);
        setRequestDate(requestDate);
        setReason(reason);
        this.approved = approved;
    }

    public void setRequestDate(LocalDate d) { if (d == null) throw new IllegalArgumentException("requestDate required"); this.requestDate = d; }
    public void setReason(String r) { if (r == null || r.trim().isEmpty()) throw new IllegalArgumentException("reason required"); this.reason = r.trim(); }
    public void setApproved(boolean a) { this.approved = a; }

    public LocalDate getRequestDate() { return requestDate; }
    public String getReason() { return reason; }
    public boolean isApproved() { return approved; }
}