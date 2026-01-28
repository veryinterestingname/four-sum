import java.util.*;

public class FourSum {

    static class Pair {
        int i, j;
        Pair(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    public static boolean fourSum(int[] a, int target) {
        int n = a.length;
        Map<Integer, Pair> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int sum = a[i] + a[j];

                if (map.containsKey(target - sum)) {
                    Pair p = map.get(target - sum);

                    if (p.i != i && p.i != j && p.j != i && p.j != j) {
                        System.out.println("Indices: "
                                + p.i + ", " + p.j + ", " + i + ", " + j);
                        System.out.println("Values: "
                                + a[p.i] + ", " + a[p.j] + ", " + a[i] + ", " + a[j]);
                        return true;
                    }
                }

                map.putIfAbsent(sum, new Pair(i, j));
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input array
        System.out.println("Enter the elements (seperated by spaces, no commas):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        boolean found = fourSum(arr, target);

        if (!found) {
            System.out.println("No quadruplet found.");
        }

        sc.close();
    }
}
