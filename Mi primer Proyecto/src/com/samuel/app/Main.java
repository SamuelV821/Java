package com.samuel.app;

public class Main {
    public static void main(String[] args) {
        // 1. Declaración estricta
        double voltajeEntrada = 220.5;
        int voltajeEntero = (int) voltajeEntrada; // "Casting": Forzamos la conversión

        // 2. Concatenación (Igual que JS)
        System.out.println("Voltaje Real: " + voltajeEntrada + "V");
        System.out.println("Voltaje para Display: " + voltajeEntero + "V");

        // 3. Constantes (En JS usabas 'const', acá usás 'final')
        final double PI = 3.14159;
        // PI = 3.14; // Si descomentás esto, el IDE te grita.

        System.out.println("Constante de cálculo: " + PI);
    }
}