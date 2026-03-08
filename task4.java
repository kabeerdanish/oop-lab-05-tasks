package lab05;
import java.util.ArrayList;
import java.util.Scanner;

    class Student {
        String name;
        double gpa;

        Student(String name, double gpa) {
            this.name = name;
            this.gpa = gpa;
        }
    }

    public class task4 {
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);
            ArrayList<Student> students = new ArrayList<>();

            for (int i = 0; i < 5; i++) {
                System.out.print("Enter student name: ");
                String name = input.next();
                System.out.print("Enter GPA: ");
                double gpa = input.nextDouble();
                students.add(new Student(name, gpa));
            }
            for (int i = 0; i < students.size(); i++) {
                if (students.get(i).gpa < 2.0) {
                    students.remove(i);
                    i--;
                }
            }
            Student topper = students.get(0);
            for (Student s : students) {
                if (s.gpa > topper.gpa) {
                    topper = s;
                }
            }
            int deanList = 0;
            for (Student s : students) {
                if (s.gpa > 3.5) {
                    deanList++;
                }
            }
            System.out.println("\nTopper Student: " + topper.name + " (GPA: " + topper.gpa + ")");
            System.out.println("Students eligible for Dean’s List: " + deanList);
            input.close();
    }
}
