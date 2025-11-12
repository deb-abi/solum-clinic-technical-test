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

        int[] xValues = new int[t];
        int[] nValues = new int[t];
        int[] totalEnergy = new int[t];

        for (int i = 0; i < t; i++) {
            System.out.println("Test case " + (i + 1) + ":");
            System.out.print("  Enter x (energy value): ");
            xValues[i] = sc.nextInt();
            System.out.print("  Enter n (number of waves): ");
            nValues[i] = sc.nextInt();

            totalEnergy[i] = (nValues[i] % 2 == 0) ? 0 : xValues[i];

            System.out.println("  Total energy after " + nValues[i] + " waves: " + totalEnergy[i] + "\n");

        }

        sc.close();

        System.out.println("\nResults:");
        System.out.printf("%-10s %-12s %-12s %-12s%n", "Test Case", "x (Energy)", "n (Waves)", "Total Energy");
        System.out.println("--------------------------------------------------------");

        for (int i = 0; i < t; i++) {
            System.out.printf("%-10d %-12d %-12d %-12d%n", (i + 1), xValues[i], nValues[i], totalEnergy[i]);
        }
    }
}

