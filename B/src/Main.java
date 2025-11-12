/**
 * @author Abishan Parameswaran
 * @created 11/11/2025
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of test cases: ");
        int t = sc.nextInt();

        long[] nValues = new long[t];
        long[] minCrafts = new long[t];
        long[] maxCrafts = new long[t];

        for (int i = 0; i < t; i++) {
            System.out.println("Test case " + (i + 1) + ":");
            System.out.print("  Enter total propulsion units (n): ");
            nValues[i] = sc.nextLong();

            long n = nValues[i];

            if (n % 2 != 0) {
                minCrafts[i] = -1;
                maxCrafts[i] = -1;
                continue;
            }

            long min = Long.MAX_VALUE;
            long max = Long.MIN_VALUE;
            boolean possible = false;

            for (long b = 0; b <= n / 6; b++) {
                long remaining = n - 6 * b;
                if (remaining % 4 == 0) {
                    long a = remaining / 4;
                    long total = a + b;
                    min = Math.min(min, total);
                    max = Math.max(max, total);
                    possible = true;
                }
            }

            if (possible) {
                minCrafts[i] = min;
                System.out.print("Min Crafts:" + min + "\n");
                maxCrafts[i] = max;
                System.out.print("Max Crafts:" + max + "\n");
            } else {
                minCrafts[i] = -1;
                maxCrafts[i] = -1;
            }
        }

        sc.close();

        System.out.println("\nResults:");
        System.out.printf("%-10s %-22s %-15s %-15s%n", "Test Case", "Total Propulsion Units", "Min Crafts", "Max Crafts");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < t; i++) {
            if (minCrafts[i] == -1) {
                System.out.printf("%-10d %-22d %-15s %-15s%n", (i + 1), nValues[i], "-1", "-1");
            } else {
                System.out.printf("%-10d %-22d %-15d %-15d%n", (i + 1), nValues[i], minCrafts[i], maxCrafts[i]);
            }
        }
    }
}

