package com.mycompany.ejercicio_2_actividad5;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;

    private JMenuBar barraMenu;
    private JMenu menuOpciones;

    private JMenuItem itemMenu1;
    private JMenuItem itemMenu2;

    private Hotel hotel;

    public VentanaPrincipal(Hotel hotel) {

        this.hotel = hotel;

        inicio();

        setTitle("Hotel");
        setSize(250, 300);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());

        barraMenu = new JMenuBar();

        menuOpciones = new JMenu("Menú");

        itemMenu1 = new JMenuItem("Consultar habitaciones");
        itemMenu2 = new JMenuItem("Salida de huéspedes");

        menuOpciones.add(itemMenu1);
        menuOpciones.add(itemMenu2);

        barraMenu.add(menuOpciones);

        setJMenuBar(barraMenu);

        itemMenu1.addActionListener(this);
        itemMenu2.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == itemMenu1) {

            VentanaHabitaciones ventana =
                    new VentanaHabitaciones(hotel);

            ventana.setVisible(true);
        }

        if (evento.getSource() == itemMenu2) {

            try {

                String entrada = JOptionPane.showInputDialog(
                        this,
                        "Ingrese número de habitación:",
                        "Salida de huéspedes",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (entrada == null) {
                    return;
                }

                int numero = Integer.parseInt(entrada.trim());

                if (numero < 1 || numero > 10) {

                    JOptionPane.showMessageDialog(
                            this,
                            "El número de habitación debe estar entre 1 y 10",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                } else if (hotel.buscarHabitaciónOcupada(numero)) {

                    VentanaSalida ventana =
                            new VentanaSalida(hotel, numero);

                    ventana.setVisible(true);

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "La habitación ingresada no ha sido ocupada",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese un número de habitación válido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}