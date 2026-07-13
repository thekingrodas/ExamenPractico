package org.example;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int suma = 0;
        int contador = 0;

        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = sc.nextInt();
            if (numero != 0) {
                suma += numero;
                contador++;
            }
        } while (numero != 0);

        System.out.println("Suma: " + suma);

        if (contador > 0) {
            double promedio = (double) suma / contador;
            System.out.println("Promedio: " + promedio);
        } else {
            System.out.println("No se ingresaron números.");
        }
    }
}
