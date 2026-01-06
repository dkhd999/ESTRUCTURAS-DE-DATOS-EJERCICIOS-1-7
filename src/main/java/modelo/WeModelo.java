package modelo;

import java.util.Random;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        String respuesta = "=== EJERCICIO 5: Ordenar Aleatorios (Método Burbuja) ===\n\n";
        
        int[] lista = new int[10];
        Random rand = new Random();
        
        // 1. Llenar lista y mostrar original
        respuesta += "Lista Original: [ ";
        for(int i = 0; i < 10; i++) {
            lista[i] = rand.nextInt(100); // 0 al 99
            respuesta += lista[i] + " ";
        }
        respuesta += "]\n\n";
        
        // 2. ORDENAR MANUALMENTE (Método de la Burbuja)
        // Recorremos la lista varias veces comparando parejas
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - 1 - i; j++) {
                // Si el número actual es mayor al siguiente, los intercambiamos
                if (lista[j] > lista[j + 1]) {
                    int auxiliar = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = auxiliar;
                }
            }
        }
        
        // 3. Mostrar lista ya ordenada
        respuesta += "Lista Ordenada: [ ";
        for(int i = 0; i < 10; i++) {
            respuesta += lista[i] + " ";
        }
        respuesta += "]";
        
        return respuesta;
    }
}