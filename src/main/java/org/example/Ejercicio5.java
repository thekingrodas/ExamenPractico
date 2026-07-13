package org.example;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        int num1, num2, num3, num4, num5, num6, num7, num8, num9, num10;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa el primer numero: ");
        num1 = sc.nextInt();
        System.out.print("Ingresa el segundo numero: ");
        num2 = sc.nextInt();
        System.out.print("Ingresa el tercer numero: ");
        num3 = sc.nextInt();

        System.out.print("Ingresa el cuarto numero: ");
        num4 = sc.nextInt();

        System.out.print("Ingresa el quinto numero: ");
        num5 = sc.nextInt();

        System.out.print("Ingresa el sexto numero: ");
        num6 = sc.nextInt();

        System.out.print("Ingresa el septimo numero: ");
        num7 = sc.nextInt();

        System.out.print("Ingresa el octavo numero: ");
        num8 = sc.nextInt();

        System.out.print("Ingresa el noveno numero: ");
        num9 = sc.nextInt();

        System.out.print("Ingresa el decimo numero: ");
        num10 = sc.nextInt();

        int max = num1;

        if (num2 > max) max = num2;
        if (num3 > max) max = num3;
        if (num4 > max) max = num4;
        if (num5 > max) max = num5;
        if (num6 > max) max = num6;
        if (num7 > max) max = num7;
        if (num8 > max) max = num8;
        if (num9 > max) max = num9;
        if (num10 > max) max = num10;

        System.out.println("El valor máximo es: " + max);
    }
}
