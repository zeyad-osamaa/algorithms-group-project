/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task06;

/**
 *
 * @author dell
 */
public record Square(int row, int col, int size) {

    public Square {
        if (row < 0 || col < 0 || size < 1) {
            throw new IllegalArgumentException("invalid square: row=" + row + ", col=" + col + ", size=" + size);
        }
    }

    public int bottomLine() {
        return row + size;
    }
}
