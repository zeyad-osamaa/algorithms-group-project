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
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Comparator;

public class KillingSquaresSolver {
    
    record Parent(BitSet previous, boolean[] vRemoved, boolean[] hRemoved) {
    }

    private final int n;
    private final List<Square> squares;

    public KillingSquaresSolver(int n) {
        this.n = n;
        this.squares = Board.allSquares(n);
    }

    void addNewSquares(BitSet alive, int line, boolean[] hRemoved) {
        for (int i = 0; i < squares.size(); i++) {
            Square s = squares.get(i);
            if (s.row() == line && !Board.anyRemoved(hRemoved, s.col(), s.size())) {
                alive.set(i);
            }
        }
    }

    BitSet nextAlive(BitSet alive, int line, boolean[] vRemoved, boolean[] hRemoved) {
        BitSet next = new BitSet(squares.size());
        for (int i = 0; i < squares.size(); i++) {
            if (!alive.get(i)) {
                continue;
            }
            Square s = squares.get(i);
            if (vRemoved[s.col()] || vRemoved[s.col() + s.size()]) {
                continue;
            }
            if (s.bottomLine() == line) {
                if (!Board.anyRemoved(hRemoved, s.col(), s.size())) {
                    return null;
                }
            } else {
                next.set(i);
            }
        }
        addNewSquares(next, line, hRemoved);
        return next;
    }
    
    List<Map<BitSet, Parent>> fillTable() {
        List<boolean[]> hPatterns = Board.allPatterns(n);
        List<boolean[]> vPatterns = Board.allPatterns(n + 1);
        List<Map<BitSet, Parent>> parents = new ArrayList<>();

        Map<BitSet, Integer> cost = new HashMap<>();
        Map<BitSet, Parent> firstParents = new HashMap<>();
        for (boolean[] h : hPatterns) {
            BitSet alive = new BitSet(squares.size());
            addNewSquares(alive, 0, h);
            int c = Board.countRemoved(h);
            Integer best = cost.get(alive);
            if (best == null || c < best) {
                cost.put(alive, c);
                firstParents.put(alive, new Parent(null, null, h));
            }
        }
        parents.add(firstParents);

        for (int line = 1; line <= n; line++) {
            Map<BitSet, Integer> nextCost = new HashMap<>();
            Map<BitSet, Parent> lineParents = new HashMap<>();
            for (Map.Entry<BitSet, Integer> entry : cost.entrySet()) {
                for (boolean[] v : vPatterns) {
                    for (boolean[] h : hPatterns) {
                        BitSet next = nextAlive(entry.getKey(), line, v, h);
                        if (next == null) {
                            continue;
                        }
                        int c = entry.getValue() + Board.countRemoved(v) + Board.countRemoved(h);
                        Integer best = nextCost.get(next);
                        if (best == null || c < best) {
                            nextCost.put(next, c);
                            lineParents.put(next, new Parent(entry.getKey(), v, h));
                        }
                    }
                }
            }
            cost = nextCost;
            parents.add(lineParents);
        }
        return parents;
    }
    
    List<Toothpick> reconstruct(List<Map<BitSet, Parent>> parents) {
        List<Toothpick> removed = new ArrayList<>();
        BitSet state = new BitSet();
        for (int line = n; line >= 0; line--) {
            Parent p = parents.get(line).get(state);
            if (p == null) {
                throw new IllegalStateException("no stored path to line " + line);
            }
            for (int c = 0; c < n; c++) {
                if (p.hRemoved()[c]) {
                    removed.add(new Toothpick('H', line, c));
                }
            }
            if (p.vRemoved() != null) {
                for (int c = 0; c <= n; c++) {
                    if (p.vRemoved()[c]) {
                        removed.add(new Toothpick('V', line - 1, c));
                    }
                }
            }
            state = p.previous();
        }
        removed.sort(Comparator.comparingInt(Toothpick::row)
                .thenComparing(Toothpick::orientation)
                .thenComparingInt(Toothpick::col));
        return removed;
    }

    public static List<Toothpick> breakAllSquares(int n) {
        if (!Validation.isValidN(n)) {
            return new ArrayList<>();
        }
        KillingSquaresSolver solver = new KillingSquaresSolver(n);
        return solver.reconstruct(solver.fillTable());
    }
}
