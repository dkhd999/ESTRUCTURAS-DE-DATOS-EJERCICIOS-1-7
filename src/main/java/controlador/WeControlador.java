package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.WeModelo;
import vista.WeVista;

public class WeControlador implements ActionListener {

    private WeVista vista;
    private WeModelo modelo;

    public WeControlador(WeVista vista, WeModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;
        
        // Escuchamos el botón de la vista
        this.vista.btnAccion.addActionListener(this);
    }

    public void iniciar() {
        // Hacemos visible la ventana y le ponemos título
        vista.setTitle("Sistema de Ejercicios MVC");
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 1. Capturar datos de las cajas de texto
        String d1 = vista.txtDato1.getText();
        String d2 = vista.txtDato2.getText();
        
        // 2. Enviar al modelo para procesar
        String respuesta = modelo.resolverEjercicio(d1, d2);
        
        // 3. Mostrar el resultado en el área de texto
        vista.txtResultado.setText(respuesta);
    }
}