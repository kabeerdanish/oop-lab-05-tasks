package lab05;
import java.util.Arrays;

public class classtask2 {
        public static void main(String[] args) {

            String[] names = {"Kinza", "Fareeha", "Aqsa"};

            Arrays.sort(names);
            System.out.println("Sorted Names:");
            for (int i = 0; i < names.length; i++) {
                System.out.println(names[i]);
            }
        }
    }

