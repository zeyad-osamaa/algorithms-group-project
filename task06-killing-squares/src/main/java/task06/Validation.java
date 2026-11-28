/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task06;

/**
 *
 * @author dell
 */
public class Validation {
     public static final int MIN_N = 1;

    private Validation() {
    }
    
    public static boolean isValidN(int n) {
        return n >= MIN_N;
    }
}
