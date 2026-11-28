/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package task06;

/**
 *
 * @author dell
 */
import java.util.List;

public class Task06KillingSquares {

    public static void main(String[] args) {
        System.out.println("Task 6: Killing Squares (Dynamic Programming)");
        System.out.println();

        long start1 = System.nanoTime();
        List<Toothpick> r1 = KillingSquaresSolver.breakAllSquares(2);
        long ms1 = (System.nanoTime() - start1) / 1_000_000;
        System.out.println("Test 1: n = 2");
        System.out.println("Removed: " + r1.size() + " toothpicks");
        System.out.println("Toothpicks: " + r1);
        System.out.println("Time: " + ms1 + " ms");
        System.out.println();

        long start2 = System.nanoTime();
        List<Toothpick> r2 = KillingSquaresSolver.breakAllSquares(3);
        long ms2 = (System.nanoTime() - start2) / 1_000_000;
        System.out.println("Test 2: n = 3");
        System.out.println("Removed: " + r2.size() + " toothpicks");
        System.out.println("Toothpicks: " + r2);
        System.out.println("Time: " + ms2 + " ms");
        System.out.println();

        long start3 = System.nanoTime();
        List<Toothpick> r3 = KillingSquaresSolver.breakAllSquares(4);
        long ms3 = (System.nanoTime() - start3) / 1_000_000;
        System.out.println("Test 3: n = 4");
        System.out.println("Removed: " + r3.size() + " toothpicks");
        System.out.println("Toothpicks: " + r3);
        System.out.println("Time: " + ms3 + " ms");
        System.out.println();

        long start4 = System.nanoTime();
        List<Toothpick> r4 = KillingSquaresSolver.breakAllSquares(5);
        long ms4 = (System.nanoTime() - start4) / 1_000_000;
        System.out.println("Test 4: n = 5 (largest test, takes a while)");
        System.out.println("Removed: " + r4.size() + " toothpicks");
        System.out.println("Toothpicks: " + r4);
        System.out.println("Time: " + ms4 + " ms");
        System.out.println();

        long start5 = System.nanoTime();
        List<Toothpick> r5 = KillingSquaresSolver.breakAllSquares(0);
        long ms5 = (System.nanoTime() - start5) / 1_000_000;
        System.out.println("Test 5: n = 0 (invalid input)");
        System.out.println("Removed: " + r5.size() + " toothpicks");
        System.out.println("Toothpicks: " + r5);
        System.out.println("Time: " + ms5 + " ms");
    }
}