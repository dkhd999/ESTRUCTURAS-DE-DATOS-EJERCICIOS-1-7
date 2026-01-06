package modelo;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        String respuesta = "=== EJERCICIO 7: Búsqueda Secuencial ===\n\n";

        // Validamos que ambas cajas tengan datos
        if (dato1 == null || dato1.trim().isEmpty() || dato2 == null || dato2.trim().isEmpty()) {
            return "Error: Ingresa la LISTA en Dato 1 y el NÚMERO A BUSCAR en Dato 2.";
        }

        try {
            String[] partes = dato1.split(",");
            int buscado = Integer.parseInt(dato2.trim());
            
            boolean encontrado = false;
            String posiciones = "";

            respuesta += "Buscando el número [" + buscado + "] en la lista...\n\n";

            // Recorremos la lista para buscar
            for (int i = 0; i < partes.length; i++) {
                int numeroActual = Integer.parseInt(partes[i].trim());
                
                if (numeroActual == buscado) {
                    encontrado = true;
                    // Guardamos la posición (le sumamos 1 para que sea más humano, posición 1, 2, etc.)
                    posiciones += " -> Encontrado en la posición: " + (i + 1) + "\n";
                }
            }

            if (encontrado) {
                respuesta += "¡ÉXITO! Se encontró el número:\n" + posiciones;
            } else {
                respuesta += "RESULTADO: El número " + buscado + " NO existe en la lista.";
            }

        } catch (NumberFormatException e) {
            return "Error: Asegúrate de ingresar solo números enteros en ambas casillas.";
        }

        return respuesta;
    }
}