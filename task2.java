package lab05;
import java.util.Scanner;

public class task2 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            double[][] temp = new double[5][7];
            double highestAvg = 0;
            int highestPatient = 0;
            int feverCount = 0;

            for (int i = 0; i < 5; i++) {
                System.out.println("Enter temperatures for Patient " + (i + 1));
                for (int j = 0; j < 7; j++) {
                    System.out.print("Day " + (j + 1) + ": ");
                    temp[i][j] = input.nextDouble();
                    if (temp[i][j] < 95) {
                        temp[i][j] = 95;
                    }
                    if (temp[i][j] > 100) {
                        feverCount++;
                    }
                }
            }

            System.out.println("\nAverage temperature of each patient:");

            for (int i = 0; i < 5; i++) {
                double sum = 0;
                for (int j = 0; j < 7; j++) {
                    sum += temp[i][j];
                }
                double avg = sum / 7;
                System.out.println("Patient " + (i + 1) + " Average: " + avg);
                if (avg > highestAvg) {
                    highestAvg = avg;
                    highestPatient = i + 1;
                }
            }

            System.out.println("\nPatient with highest weekly average: Patient " + highestPatient);
            System.out.println("Highest Average Temperature: " + highestAvg);
            System.out.println("Number of times temperature exceeded 100°F: " + feverCount);
            input.close();
    }
}
