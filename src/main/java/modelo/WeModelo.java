package modelo;

public class WeModelo {

    public String resolverEjercicio(String dato1, String dato2) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== EJERCICIO 3: Estadísticas de Notas ===\n\n");

        if (dato1 == null || dato1.trim().isEmpty()) {
            return "Error: Ingresa las notas separadas por coma en Dato 1.";
        }

        try {
            // 1. Separar los datos
            String[] partes = dato1.split(",");
            
            double suma = 0;
            double mayor = -1;  // Iniciamos muy bajo
            double menor = 11;  // Iniciamos mas alto que la nota maxima posible (10)
            int contador = 0;
            
            sb.append("Notas registradas: ");

            for (String s : partes) {
                // Convertir texto a numero decimal
                double nota = Double.parseDouble(s.trim());
                
                // Validar rango lógico (0 a 10)
                if(nota < 0 || nota > 10){
                    return "Error: La nota " + nota + " no es válida (debe ser 0-10).";
                }

                sb.append("[").append(nota).append("] ");
                
                // Cálculos
                suma += nota;
                if (nota > mayor) mayor = nota;
                if (nota < menor) menor = nota;
                contador++;
            }
            
            double media = suma / contador;
            
            sb.append("\n\n--- Resultados ---\n")
              .append("Cantidad de notas: ").append(contador).append("\n")
              .append("Promedio (Media):  ").append(String.format("%.2f", media)).append("\n")
              .append("Nota Más Alta:     ").append(mayor).append("\n")
              .append("Nota Más Baja:     ").append(menor);

        } catch (NumberFormatException e) {
            return "Error: Uno de los valores ingresados NO es un número válido.";
        }

        return sb.toString();
    }
}