package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;
public class ClassSession extends Student {
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, LocalDate c, LocalDate u, String name, String code, String address, String deptName, String deptHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, int studentID, int age,
                        LocalDate sessionDate, String topic) {
        super(id, c, u, name, code, address, deptName, deptHead, courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age);
        setSessionDate(sessionDate);
        setTopic(topic);
    }

    public void setSessionDate(LocalDate d) { if (d == null) throw new IllegalArgumentException("sessionDate required"); this.sessionDate = d; }
    public void setTopic(String t) { if (t == null || t.trim().isEmpty()) throw new IllegalArgumentException("topic required"); this.topic = t.trim(); }

    public LocalDate getSessionDate() { return sessionDate; }
    public String getTopic() { return topic; }
}

