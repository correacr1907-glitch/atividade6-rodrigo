/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade6;

import java.util.Scanner;

/**
 *
 * @author Administrator
 */
public class Atividade6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] a = new int[6];
        int[] b = new int[6];

        for (int i = 0; i < a.length; i++) {
            System.out.print("Digite o elemento A[" + i + "]: ");
            a[i] = scanner.nextInt();
            b[i] = (a[i] % 2 == 0) ? 1 : 0;
        }

        System.out.println("Vetor A:");
        for (int i = 0; i < a.length; i++) {
            System.out.println("A[" + i + "] = " + a[i]);
        }

        System.out.println("Vetor B:");
        for (int i = 0; i < b.length; i++) {
            System.out.println("B[" + i + "] = " + b[i]);
        }

        scanner.close();
    }
}
