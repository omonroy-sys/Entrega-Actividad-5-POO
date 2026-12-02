package com.mycompany.ejercicio_1_actividad5;

public class Principal {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            VentanaPrincipal miVentanaPrincipal =
                    new VentanaPrincipal();

            miVentanaPrincipal.setVisible(true);
            miVentanaPrincipal.setResizable(false);

        });
    }
}
