package modelo;

import java.util.ArrayList;
import java.util.Collections;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        // Validación básica
        if (dato1 == null || dato1.trim().isEmpty()) {
            return "Por favor ingresa palabras en el Dato 1.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== EJERCICIO 2: Lista Inversa ===\n\n");

        // 1. Convertir el texto (separado por comas) en un Array
        String[] arreglo = dato1.split(",");
        
        // 2. Crear y llenar la lista
        ArrayList<String> lista = new ArrayList<>();
        for (String palabra : arreglo) {
            lista.add(palabra.trim()); // trim() quita espacios extra
        }
        
        // Mostrar lista original
        sb.append("Lista Original: ").append(lista).append("\n\n");
        
        // 3. Crear otra lista e invertirla
        ArrayList<String> listaInversa = new ArrayList<>(lista);
        Collections.reverse(listaInversa); // Método mágico para invertir
        
        // Mostrar lista invertida elemento por elemento
        sb.append("--- Lista Invertida ---\n");
        for (String elemento : listaInversa) {
            sb.append(" -> ").append(elemento).append("\n");
        }

        return sb.toString();
    }
}