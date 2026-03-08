package lab05;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class task3 {
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);
            ArrayList<Double> orders = new ArrayList<>();

            System.out.print("Enter number of orders: ");
            int n = input.nextInt();
            for (int i = 0; i < n; i++) {
                System.out.print("Enter order amount " + (i + 1) + ": ");
                orders.add(input.nextDouble());
            }
            for (int i = 0; i < orders.size(); i++) {
                if (orders.get(i) < 500) {
                    orders.remove(i);
                    i--;
                }
            }
            for (int i = 0; i < orders.size(); i++) {
                if (orders.get(i) > 5000) {
                    double discounted = orders.get(i) * 0.9;
                    orders.set(i, discounted);
                }
            }
            double total = 0;
            for (double order : orders) {
                total += order;
            }
            Collections.sort(orders);
            System.out.println("\nSorted Orders: " + orders);
            System.out.println("Total Revenue after modifications: " + total);
            input.close();
        }
    }

