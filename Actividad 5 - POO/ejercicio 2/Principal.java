package com.mycompany.ejercicio_2_actividad5;

import javax.swing.SwingUtilities;

public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Hotel hotel = new Hotel();

            VentanaPrincipal ventana =
                    new VentanaPrincipal(hotel);

            ventana.setVisible(true);
        });
    }
}
