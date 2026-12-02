/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package task05;

/**
 *
 * @author DELL
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ProjectMain {
    public static void main(String[] args) {
        String[] files = args.length > 0 ? args : new String[] {
            "tests/test1.txt", "tests/test2.txt", "tests/test3.txt",
            "tests/test4.txt", "tests/test5.txt"
        };
        for (String file : files) {
            runTest(file);
        }
    }
    
    private static void runTest(String file) {
        System.out.println("=== " + file + " ===");
        try {
            boolean[][] friends = readMatrix(Path.of(file));
            int n = friends.length;
            System.out.println("n = " + n);
            System.out.println("Dirac condition (every knight has >= n/2 friends): "
                    + RoundTable.meetsDiracCondition(n, friends));

            long start = System.nanoTime();
            int[] seating = RoundTable.seatKnights(n, friends);
            long elapsedMs = (System.nanoTime() - start) / 1_000_000;

            System.out.println("Seating: " + Arrays.toString(seating));
            System.out.println("Valid:   " + RoundTable.isValidSeating(n, friends, seating));
            System.out.println("Time:    " + elapsedMs + " ms");
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println();
    }

    private static boolean[][] readMatrix(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path).stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
        if (lines.isEmpty()) {
            throw new IllegalArgumentException("Empty input file");
        }

        int n;
        try {
            n = Integer.parseInt(lines.get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("First line must be n, got: " + lines.get(0));
        }
        if (n < 1 || lines.size() - 1 < n) {
            throw new IllegalArgumentException("Expected " + n + " matrix rows after n");
        }

        boolean[][] friends = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            String[] parts = lines.get(i + 1).split("\\s+");
            if (parts.length != n) {
                throw new IllegalArgumentException(
                    "Row " + i + " has " + parts.length + " values, expected " + n);
            }
            for (int j = 0; j < n; j++) {
                switch (parts[j]) {
                    case "1" -> friends[i][j] = true;
                    case "0" -> friends[i][j] = false;
                    default -> throw new IllegalArgumentException(
                        "Row " + i + " has invalid value '" + parts[j] + "' (use 0 or 1)");
                }
            }
        }
        return friends;
    }
}
