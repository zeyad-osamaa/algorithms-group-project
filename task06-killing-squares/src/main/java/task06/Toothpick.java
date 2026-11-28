/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task06;

/**
 *
 * @author dell
 */
public record Toothpick(char orientation, int row, int col) {

    public Toothpick {
        if (orientation != 'H' && orientation != 'V') {
            throw new IllegalArgumentException("orientation must be 'H' or 'V', got: " + orientation);
        }
        if (row < 0 || col < 0) {
            throw new IllegalArgumentException("row and col must be non-negative");
        }
    }

    @Override
    public String toString() {
        return orientation + "(" + row + "," + col + ")";
    }
}
