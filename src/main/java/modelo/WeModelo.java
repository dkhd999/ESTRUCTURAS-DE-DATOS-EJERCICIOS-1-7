package modelo;

import java.util.Random;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== EJERCICIO 1: Aleatorios, Cuadrados y Cubos ===\n\n");
        
        Random generador = new Random();
        
        // Generamos 10 números
        for (int i = 1; i <= 10; i++) {
            int numero = generador.nextInt(10) + 1; // 1 al 10
            
            int cuadrado = numero * numero;
            int cubo = numero * numero * numero;
            
            sb.append("Posición ").append(i).append(": \n")
              .append("   > Número: ").append(numero).append("\n")
              .append("   > Cuadrado: ").append(cuadrado).append("\n")
              .append("   > Cubo: ").append(cubo).append("\n")
              .append("----------------------------\n");
        }
        
        return sb.toString();
    }
}