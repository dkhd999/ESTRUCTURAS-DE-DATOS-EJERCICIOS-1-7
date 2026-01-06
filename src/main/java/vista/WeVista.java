package vista;

import javax.swing.*;
import java.awt.*;

public class WeVista extends javax.swing.JFrame {

    // --- TUS COMPONENTES (Públicos) ---
    public JTextField txtDato1;
    public JTextField txtDato2;
    public JTextArea txtResultado;
    public JButton btnAccion;

    // --- CONSTRUCTOR ---
    public WeVista() {
        // 1. Dejamos que NetBeans haga su carga inicial (obligatorio en Forms)
        initComponents(); 
        
        // 2. Ejecutamos NUESTRA carga manual inmediatamente después
        iniciarMisComponentes();
    }

    // --- TU DISEÑO MANUAL ---
    private void iniciarMisComponentes() {
        // Limpiamos cualquier cosa que NetBeans haya puesto por defecto
        getContentPane().removeAll(); 
        
        setTitle("Ejercicios MVC - Java 17");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Panel de entrada (Norte) ---
        JPanel panelNorte = new JPanel(new GridLayout(5, 1));
        panelNorte.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        
        panelNorte.add(new JLabel("Dato 1 (Números por coma / Texto / Opción):"));
        txtDato1 = new JTextField();
        panelNorte.add(txtDato1);
        
        panelNorte.add(new JLabel("Dato 2 (Solo necesario para el Ejercicio 7):"));
        txtDato2 = new JTextField();
        panelNorte.add(txtDato2);
        
        btnAccion = new JButton("EJECUTAR EJERCICIO");
        panelNorte.add(btnAccion);
        
        add(panelNorte, BorderLayout.NORTH);

        // --- Panel de resultados (Centro) ---
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.BOLD, 14));
        
        add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        
        // Refrescamos la ventana para asegurar que se vean los cambios
        revalidate();
        repaint();
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 465, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

