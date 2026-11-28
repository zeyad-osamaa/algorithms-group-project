/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task06;

/**
 *
 * @author dell
 */
import java.util.ArrayList;
import java.util.List;

public class Board {
    
     private Board() {
    }

    public static List<Square> allSquares(int n) {
        if (n < Validation.MIN_N) {
            throw new IllegalArgumentException("n must be at least " + Validation.MIN_N + ", got " + n);
        }
        List<Square> squares = new ArrayList<>();
        for (int size = 1; size <= n; size++) {
            for (int row = 0; row + size <= n; row++) {
                for (int col = 0; col + size <= n; col++) {
                    squares.add(new Square(row, col, size));
                }
            }
        }
        return squares;
    }

    public static List<boolean[]> allPatterns(int length) {
        List<boolean[]> patterns = new ArrayList<>();
        patterns.add(new boolean[length]);
        for (int i = 0; i < length; i++) {
            int currentSize = patterns.size();
            for (int j = 0; j < currentSize; j++) {
                boolean[] copy = patterns.get(j).clone();
                copy[i] = true;
                patterns.add(copy);
            }
        }
        return patterns;
    }

    public static boolean anyRemoved(boolean[] removed, int col, int size) {
        for (int c = col; c < col + size; c++) {
            if (removed[c]) {
                return true;
            }
        }
        return false;
    }
    
    public static int countRemoved(boolean[] removed) {
        int count = 0;
        for (boolean r : removed) {
            if (r) {
                count++;
            }
        }
        return count;
    }
}
