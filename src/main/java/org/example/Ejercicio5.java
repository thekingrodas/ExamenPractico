package org.example;

import java.util.Scanner;

public class Ejercicio5 {
    public void ejecutar(){
        String[] lenguajes = {"C++", "Java", "Python", "JavaScript"};

        for (String lang : lenguajes) {
            if (lang.length() > 5) {
                System.out.println(lang + " es un nombre largo");
            } else {
                System.out.println(lang);
            }
        }
    }
}