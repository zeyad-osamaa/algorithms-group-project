/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task05;

/**
 *
 * @author DELL
 */
public class RoundTable {
    public static final int MAX_N = 24;
    public static int[] seatKnights(int n, boolean[][] friends) {
        validate(n, friends);
        int[] friendMask = new int[n];
        for (int v = 0; v < n; v++) {
            for (int u = 0; u < n; u++) {
                if (u != v && friends[v][u]) {
                    friendMask[v] |= 1 << u;
                }
            }
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];

        dp[1] = 1;

        for (int S = 3; S <= full; S += 2) {   // += 2 keeps bit 0 set: every
                                               // useful state contains knight 0
            for (int v = 1; v < n; v++) {      // v = 0 can only end the base state
                if ((S & (1 << v)) == 0) {
                    continue;                  // v must be in S to end it
                }
                int prev = S ^ (1 << v);       // S \ {v}: the smaller subproblem
                if ((dp[prev] & friendMask[v]) != 0) {
                    dp[S] |= 1 << v;
                }
            }
        }

        int closingEnds = dp[full] & friendMask[0];
        if (closingEnds == 0) {
            throw new IllegalStateException(
                "No valid seating exists. The input probably breaks the "
                + "'friends with at least half' condition.");
        }
        int last = Integer.numberOfTrailingZeros(closingEnds);

        int[] seating = new int[n];
        int S = full;
        int v = last;
        for (int pos = n - 1; pos >= 1; pos--) {
            seating[pos] = v;
            int prev = S ^ (1 << v);
            int candidates = dp[prev] & friendMask[v];
            v = Integer.numberOfTrailingZeros(candidates);
            S = prev;
        }
        seating[0] = v;   // always knight 0, since the base state is ({0}, 0)

        return seating;
    }

    public static boolean isValidSeating(int n, boolean[][] friends, int[] seating) {
        if (seating == null || seating.length != n) {
            return false;
        }
        boolean[] seen = new boolean[n];
        for (int k : seating) {
            if (k < 0 || k >= n || seen[k]) {
                return false;
            }
            seen[k] = true;
        }
        for (int i = 0; i < n; i++) {
            int a = seating[i];
            int b = seating[(i + 1) % n];
            if (!friends[a][b]) {
                return false;
            }
        }
        return true;
    }

    // Returns true when every knight has at least n/2 friends. 
    public static boolean meetsDiracCondition(int n, boolean[][] friends) {
        for (int v = 0; v < n; v++) {
            int degree = 0;
            for (int u = 0; u < n; u++) {
                if (u != v && friends[v][u]) {
                    degree++;
                }
            }
            if (2 * degree < n) {   // degree >= n/2 without 
                return false;
            }
        }
        return true;
    }

    private static void validate(int n, boolean[][] friends) {
        if (n < 3) {
            throw new IllegalArgumentException("n must be greater than 2, got " + n);
        }
        if (n > MAX_N) {
            throw new IllegalArgumentException(
                "n = " + n + " exceeds MAX_N = " + MAX_N
                + " (the DP table needs 2^n entries)");
        }
        if (friends == null || friends.length != n) {
            throw new IllegalArgumentException("friends must be an n x n matrix");
        }
        for (int i = 0; i < n; i++) {
            if (friends[i] == null || friends[i].length != n) {
                throw new IllegalArgumentException("friends row " + i + " must have length " + n);
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (friends[i][j] != friends[j][i]) {
                    throw new IllegalArgumentException(
                        "Friendship must be mutual, but friends[" + i + "][" + j
                        + "] != friends[" + j + "][" + i + "]");
                }
            }
        }
    }
}
