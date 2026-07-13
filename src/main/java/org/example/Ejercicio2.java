package org.example;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número del mes (1-12): ");
        int mes = sc.nextInt();

        if (mes >= 1 && mes <= 3) {
            System.out.println("Pertenece al Trimestre T1");
        } else if (mes >= 4 && mes <= 6) {
            System.out.println("Pertenece al Trimestre T2");
        } else if (mes >= 7 && mes <= 9) {
            System.out.println("Pertenece al Trimestre T3");
        } else if (mes >= 10 && mes <= 12) {
            System.out.println("Pertenece al Trimestre T4");
        } else {
            System.out.println("Mes inválido. Debe ingresar un número entre 1 y 12.");
        }
    }
}
