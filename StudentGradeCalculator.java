import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;
        double percentage;
        char grade;

        System.out.println("===== Student Grade Calculator =====");

        // Input marks
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Please enter between 0 and 100.");
                i--;
                continue;
            }

            total += marks[i];
        }

        // Calculate percentage
        percentage = total / 5.0;

        // Calculate grade
        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else if (percentage >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }

        // Display Result
        System.out.println("\n===== Result =====");
        System.out.println("Total Marks : " + total + "/500");
        System.out.printf("Percentage  : %.2f%%\n", percentage);
        System.out.println("Grade       : " + grade);

        if (grade == 'F') {
            System.out.println("Result      : FAIL");
        } else {
            System.out.println("Result      : PASS");
        }

        sc.close();
    }
}