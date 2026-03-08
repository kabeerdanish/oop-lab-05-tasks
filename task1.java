package lab05;
import java.util.Scanner;
public class task1 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double[] marks = new double[12];
            double sum = 0;

            System.out.println("Enter marks of 12 students:");
            for (int i = 0; i < 12; i++) {
                System.out.print("Student " + (i + 1) + ": ");
                marks[i] = input.nextInt();
                if (marks[i] < 40) {
                    marks[i] = 40;
                }
                sum += marks[i];
            }

            double average = sum / 12;
            System.out.println("\nClass Average: " + average);

            int full = 0;
            int half = 0;
            int none = 0;
            int belowAverage = 0;
            for (int i=0;i<12;i++) {
                if (marks[i] > 85) {
                    full++;
                }
                else if (marks[i] >= 70 && marks[i] <= 85) {
                    half++;
                }
                else {
                    none++;
                }
                if (marks[i] < average) {
                    belowAverage++;
                }
            }

            System.out.println("\nScholarship Summary:");
            System.out.println("Full Scholarship: " + full);
            System.out.println("Half Scholarship: " + half);
            System.out.println("No Scholarship: " + none);
            System.out.println("\nStudents below class average: " + belowAverage);
            input.close();
    }
}
