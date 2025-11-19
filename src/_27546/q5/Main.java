package _27546.q5;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String SID = "27546";
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println(SID + ": Attendance Management System");

        try {
            String studentName = readLineTrim("Student Name: ");
            int totalPresent = Integer.parseInt(readLineTrim("Total Present Days: "));
            int totalAbsent = Integer.parseInt(readLineTrim("Total Absent Days: "));

            AttendanceSummary summary = new AttendanceSummary(
                    1, LocalDate.now(), LocalDate.now(),
                    "Institution", "INST", "Address",
                    "Dept", "DeptHead", "Course", "CS101", 3,
                    "Instructor", "inst@school.com", "0781234567",
                    studentName, 1001, 20,
                    LocalDate.now(), "Topic", "Present",
                    LocalDate.now(), "None", true,
                    LocalDate.now(), totalPresent, totalAbsent
            );

            summary.generateSummary();
        } catch (Exception e) {
            System.out.println(SID + ": Error - " + e.getMessage());
        } finally {
            SC.close();
        }
    }

    private static String readLineTrim(String prompt) {
        System.out.print(SID + ": " + prompt);
        return SC.nextLine().trim();
    }
}