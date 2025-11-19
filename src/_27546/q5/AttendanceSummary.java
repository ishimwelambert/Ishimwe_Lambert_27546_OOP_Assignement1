package _27546.q5;

import java.time.LocalDate;

public final class AttendanceSummary extends LeaveRequest {

    private static final String SID = "27546";

    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(
            int id, LocalDate c, LocalDate u,
            String name, String code, String address,
            String deptName, String deptHead,
            String courseName, String courseCode, int credits,
            String instructorName, String email, String phone,
            String studentName, int studentID, int age,
            LocalDate sessionDate, String topic, String status,
            LocalDate requestDate, String reason, boolean approved,
            LocalDate reportDate, int totalPresent, int totalAbsent
    ) {
        super(id, c, u, name, code, address, deptName, deptHead,
                courseName, courseCode, credits,
                instructorName, email, phone,
                studentName, studentID, age,
                sessionDate, topic, status,
                requestDate, reason, approved);

        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public void generateSummary() {
        int totalSessions = totalPresent + totalAbsent;

        double percent = (totalSessions == 0)
                ? 0.0
                : (totalPresent * 100.0 / totalSessions);

        System.out.printf(
                SID + ": Attendance Summary for %s → Present=%d, Absent=%d, Attendance=%.2f%%%n",
                getStudentName(), totalPresent, totalAbsent, percent
        );
    }

    public LocalDate getReportDate() { return reportDate; }
    public int getTotalPresent() { return totalPresent; }
    public int getTotalAbsent() { return totalAbsent; }
}
