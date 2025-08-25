import java.util.ArrayList;    // For storing student names and grades
import java.util.Scanner;      // For user input
import java.util.Collections;  // For min/max calculations
import java.io.FileWriter;     // For file export
import java.io.IOException;    // To handle file errors

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentGrades = new ArrayList<>();

        System.out.println("===== STUDENT GRADE TRACKER =====");

        // --- Input Section ---
        while (true) {
            System.out.print("Enter student name (or type 'done' to finish): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            // Validate grade input
            int grade;
            while (true) {
                System.out.print("Enter grade for " + name + " (0-100): ");
                if (sc.hasNextInt()) {
                    grade = sc.nextInt();
                    if (grade >= 0 && grade <= 100) {
                        break;
                    } else {
                        System.out.println("Grade must be between 0 and 100. Try again.");
                    }
                } else {
                    System.out.println("Invalid input. Enter a whole number.");
                    sc.next(); // discard invalid input
                }
                sc.nextLine(); // consume newline
            }
            sc.nextLine(); // consume leftover newline

            studentNames.add(name);
            studentGrades.add(grade);
        }

        // --- No Data Case ---
        if (studentGrades.isEmpty()) {
            System.out.println("No student data was entered. Exiting report generation.");
            sc.close();
            return;
        }

        // --- Calculations ---
        int total = 0;
        for (int grade : studentGrades) {
            total += grade;
        }
        double average = (double) total / studentGrades.size();
        int highest = Collections.max(studentGrades);
        int lowest = Collections.min(studentGrades);

        // --- Summary Report ---
        StringBuilder report = new StringBuilder();
        report.append("\n===== SUMMARY REPORT =====\n");
        for (int i = 0; i < studentNames.size(); i++) {
            report.append(studentNames.get(i)).append(" - ").append(studentGrades.get(i)).append("\n");
        }
        report.append("---------------------------\n");
        report.append("Average Score: ").append(String.format("%.2f", average)).append("\n");
        report.append("Highest Score: ").append(highest).append("\n");
        report.append("Lowest Score : ").append(lowest).append("\n");

        // --- Grade Distribution ---
        int aCount=0, bCount=0, cCount=0, dCount=0, fCount=0;
        for (int grade : studentGrades) {
            if (grade >= 90) aCount++;
            else if (grade >= 80) bCount++;
            else if (grade >= 70) cCount++;
            else if (grade >= 60) dCount++;
            else fCount++;
        }
        report.append("\nGrade Distribution:\n");
        report.append("A (90–100): ").append(aCount).append("\n");
        report.append("B (80–89) : ").append(bCount).append("\n");
        report.append("C (70–79) : ").append(cCount).append("\n");
        report.append("D (60–69) : ").append(dCount).append("\n");
        report.append("F (<60)   : ").append(fCount).append("\n");

        // --- Top Performer(s) ---
        report.append("\nTop Performer(s): ");
        for (int i = 0; i < studentGrades.size(); i++) {
            if (studentGrades.get(i) == highest) {
                report.append(studentNames.get(i)).append(" ");
            }
        }
        report.append("\n");

        // --- Display Report ---
        System.out.println(report);

        // --- Export Report to File ---
        try (FileWriter writer = new FileWriter("report.txt")) {
            writer.write(report.toString());
            System.out.println("Report exported to report.txt ✅");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        sc.close();
        System.out.println("Thank you for using the Student Grade Tracker!");
    }
}
