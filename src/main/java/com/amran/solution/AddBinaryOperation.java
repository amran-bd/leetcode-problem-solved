/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.amran.solution;


/**
 *
 * @author Amran Hossain
 */
public class AddBinaryOperation {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(getSum(1001, 0110));
    }

    public static int getSum(int a, int b) {
        while (b != 0) {
            int temp = (a & b) << 1;
            a = a ^ b;
            b = temp;
        }
        return a;
    }

}
