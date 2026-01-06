package modelo;
import java.util.ArrayList;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        // Validación básica
        if (dato1 == null || dato1.trim().isEmpty()) {
            return "Por favor ingresa números separados por coma en Dato 1.";
        }

        // Usamos una variable String normal
        String respuesta = "=== EJERCICIO 4: Lectura hasta negativo ===\n\n";

        String[] partes = dato1.split(",");
        ArrayList<Integer> lista = new ArrayList<>();
        boolean paroPorNegativo = false;

        try {
            // Recorremos los números uno por uno
            for (String s : partes) {
                int numero = Integer.parseInt(s.trim());
                
                // Si es negativo, ROMPEMOS el ciclo (break)
                if (numero < 0) {
                    paroPorNegativo = true;
                    break; 
                }
                
                // Si es positivo, lo guardamos
                lista.add(numero);
            }
            
            // Concatenamos con el signo +
            respuesta += "Números leídos válidos: " + lista.toString() + "\n\n";
            
            if (paroPorNegativo) {
                respuesta += "⚠️ AVISO: Se encontró un número negativo y se detuvo la lectura.";
            } else {
                respuesta += "✅ Se leyeron todos los números (no hubo negativos).";
            }

        } catch (NumberFormatException e) {
            return "Error: Asegúrate de ingresar solo números enteros.";
        }

        return respuesta;
    }
}