package com.mycompany.wejercicios;

import controlador.WeControlador;
import modelo.WeModelo;
import vista.WeVista;

public class Wejercicios {

    public static void main(String[] args) {
        // 1. Instanciar Modelo y Vista
        WeModelo modelo = new WeModelo();
        WeVista vista = new WeVista();
        
        // 2. Instanciar Controlador conectando ambos
        WeControlador controlador = new WeControlador(vista, modelo);
        
        // 3. Iniciar la aplicación
        controlador.iniciar();
    }
}