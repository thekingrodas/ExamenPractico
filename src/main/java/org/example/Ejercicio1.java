package org.example;

public class Ejercicio1 {
    public void ejecutar() {
        String texto = "12345";

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("Conversión correcta. El número es: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("No se puede convertir el txt a un número entero.");
        }
    }
}
