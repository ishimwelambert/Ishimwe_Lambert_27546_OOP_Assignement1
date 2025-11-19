package _27546.q6;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final String SID = "27546";
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println(SID + ": Payroll Management System (RSSB)");

        try {
            System.out.print("Employee full name: ");
            String fullName = SC.nextLine();
            System.out.print("Base salary: ");
            double baseSalary = Double.parseDouble(SC.nextLine());
            System.out.print("Transport allowance: ");
            double transport = Double.parseDouble(SC.nextLine());
            System.out.print("Housing allowance: ");
            double housing = Double.parseDouble(SC.nextLine());
            System.out.print("RSSB contribution: ");
            double rssb = Double.parseDouble(SC.nextLine());
            System.out.print("PAYE tax: ");
            double paye = Double.parseDouble(SC.nextLine());
            System.out.print("Loan deduction: ");
            double loan = Double.parseDouble(SC.nextLine());
            System.out.print("Overtime hours: ");
            double otHours = Double.parseDouble(SC.nextLine());
            System.out.print("Overtime rate: ");
            double otRate = Double.parseDouble(SC.nextLine());
            System.out.print("Bonus: ");
            double bonus = Double.parseDouble(SC.nextLine());

            Payslip payslip = new Payslip(
                    1, LocalDate.now(), LocalDate.now(),
                    "MyOrg", "ORG001", "12345678", "contact@myorg.com",
                    "Finance", "FIN001", "Manager",
                    1001, fullName, "Accountant", baseSalary, true,
                    11, 2025, LocalDate.of(2025, 11, 1), LocalDate.of(2025, 11, 30),
                    baseSalary, transport, housing, rssb, paye, loan,
                    otHours, otRate, bonus,
                    "PS-202511-1001"
            );

            payslip.generatePayslip();

        } catch (Exception e) {
            System.out.println(SID + ": Error - " + e.getMessage());
        } finally {
            SC.close();
        }
    }
}
