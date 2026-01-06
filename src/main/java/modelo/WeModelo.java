package modelo;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        String respuesta = "=== EJERCICIO 6: Días del Mes (Sin Switch) ===\n\n";

        // Validamos que hayan escrito algo
        if (dato1 == null || dato1.trim().isEmpty() || dato2 == null || dato2.trim().isEmpty()) {
            return "Error: Por favor ingresa el MES en Dato 1 y el AÑO en Dato 2.";
        }

        try {
            int mes = Integer.parseInt(dato1.trim());
            int anio = Integer.parseInt(dato2.trim());
            int dias = 0;

            // Verificamos que el mes sea válido
            if (mes < 1 || mes > 12) {
                return "Error: El mes debe ser un número entre 1 y 12.";
            }

            // --- LÓGICA CON IF / ELSE ---
            
            // Grupo de meses con 31 días
            if (mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12) {
                dias = 31;
            } 
            // Grupo de meses con 30 días
            else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
                dias = 30;
            } 
            // Caso especial: Febrero
            else if (mes == 2) {
                // Verificamos si es bisiesto
                if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                    dias = 29;
                    respuesta += "¡El año " + anio + " es Bisiesto!\n";
                } else {
                    dias = 28;
                }
            }

            respuesta += "El mes " + mes + " del año " + anio + " tiene: " + dias + " días.";

        } catch (NumberFormatException e) {
            return "Error: Asegúrate de ingresar solo números enteros en ambas casillas.";
        }

        return respuesta;
    }
}