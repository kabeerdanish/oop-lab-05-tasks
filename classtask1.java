package lab05;
import java.util.HashSet;

public class classtask1 {
        public static void main(String[] args) {

            int[] arr1 = {1, 2, 3, 4, 5};
            int[] arr2 = {3, 4, 5, 6, 7};

            HashSet<Integer> union = new HashSet<>();
            HashSet<Integer> intersection = new HashSet<>();

            for (int i = 0; i < arr1.length; i++) {
                union.add(arr1[i]);
            }

            for (int i = 0; i < arr2.length; i++) {
                for (int j = 0; j < arr1.length; j++) {
                    if (arr2[i] == arr1[j]) {
                        intersection.add(arr2[i]);
                    }
                }
                union.add(arr2[i]);
            }
            System.out.println("Union of arrays: " + union);
            System.out.println("Intersection of arrays: " + intersection);
        }
    }

