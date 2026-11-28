/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task06;

/**
 *
 * @author dell
 */
import java.util.BitSet;
import java.util.List;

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
}
