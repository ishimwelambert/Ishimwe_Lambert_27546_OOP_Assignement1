package _27546.q3;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final String SID = "27546";
    private static final Scanner SC = new Scanner(System.in);

    private static String readLineTrim(String prompt) {
        System.out.print(SID + ": " + prompt);
        String s = SC.nextLine();
        return s == null ? "" : s.trim();
    }

    public static void main(String[] args) {
        System.out.println(SID + ": Tax Administration System");

        try {
            // Employee details
            System.out.println(SID + ": Enter employee details");
            String empName = readLineTrim("Employee Name: ");
            double salary = Double.parseDouble(readLineTrim("Salary (>0): "));
            String empTIN = readLineTrim("Employee TIN (9 digits): ");

            // Tax authority
            System.out.println(SID + ": Enter tax authority details");
            String authName = readLineTrim("Authority Name: ");
            String region = readLineTrim("Region: ");
            String email = readLineTrim("Email: ");

            // Tax category
            System.out.println(SID + ": Enter tax category details");
            String catName = readLineTrim("Category Name: ");
            double rate = Double.parseDouble(readLineTrim("Tax Rate (e.g., 0.15): "));
            String code = readLineTrim("Category Code (>=3 chars): ");

            // Declaration month
            String month = readLineTrim("Declaration Month: ");

            // Build TaxRecord object
            TaxRecord record = new TaxRecord(
                    1, LocalDate.now(), LocalDate.now(),
                    authName, region, email,
                    catName, rate, code,
                    empTIN, empName, "Unknown Address",
                    "Unknown Employer", "123456789", "0123456789",
                    empName, salary, empTIN,
                    month, salary,
                    LocalDate.now(), LocalDate.now(), 0.0,
                    "RCPT" + (System.currentTimeMillis() % 100000)
            );

            // Compute tax
            double taxDue = record.getTotalTax();
            System.out.printf(SID + ": Computed tax for %s: %.2f%n", empName, taxDue);

            // Read payment
            double paid;
            while (true) {
                paid = Double.parseDouble(readLineTrim("Enter payment amount (>= tax): "));
                if (paid < taxDue) {
                    System.out.println(SID + ": Amount is less than tax. Please enter sufficient amount.");
                } else break;
            }

            // Update payment
            record.setPaymentAmount(paid);

            System.out.printf(SID + ": Payment recorded: %.2f, Change: %.2f%n",
                    paid, (paid - taxDue));

        } catch (TaxDataException tde) {
            System.out.println(SID + ": Validation error - " + tde.getMessage());
        } catch (Exception ex) {
            System.out.println(SID + ": Error - " + ex.getMessage());
        } finally {
            SC.close();
        }
    }
}

