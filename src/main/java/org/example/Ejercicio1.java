package org.example;

public class Ejercicio1 {
    public static void main(String[] args) {
        String texto = "12345";

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Conversión correcta. El número es: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: No se puede convertir el texto a un número entero.");
        }
    }
}
