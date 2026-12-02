package com.mycompany.ejercicio_2_actividad5;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class VentanaHabitaciones extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel[] habitaciones;
    private JLabel[] disponibilidad;

    private JLabel habitacionSeleccionada;

    private JSpinner campoHabitacionSeleccionada;
    private SpinnerNumberModel modeloSpinner;

    private JButton botonAceptar;

    private Hotel hotel;

    public VentanaHabitaciones(Hotel hotel) {

        this.hotel = hotel;

        inicio();

        setTitle("Habitaciones");
        setSize(650, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void inicio() {

        contenedor = getContentPane();

        contenedor.setLayout(new GridLayout(4, 5, 10, 10));

        habitaciones = new JLabel[10];
        disponibilidad = new JLabel[10];

        for (int i = 0; i < 10; i++) {

            JPanel panel = new JPanel();

            panel.setLayout(new GridLayout(2, 1));

            habitaciones[i] = new JLabel(
                    "Habitación " + (i + 1),
                    SwingConstants.CENTER
            );

            boolean disponible = hotel.listaHabitaciones
                    .get(i).getDisponible();

            disponibilidad[i] = new JLabel(
                    disponible ? "Disponible" : "No disponible",
                    SwingConstants.CENTER
            );

            disponibilidad[i].setForeground(
                    disponible ? Color.GREEN.darker() : Color.RED
            );

            panel.add(habitaciones[i]);
            panel.add(disponibilidad[i]);

            panel.setBorder(
                    BorderFactory.createLineBorder(Color.GRAY)
            );

            contenedor.add(panel);
        }

        habitacionSeleccionada = new JLabel(
                "Habitación a reservar:"
        );

        modeloSpinner = new SpinnerNumberModel(1, 1, 10, 1);

        campoHabitacionSeleccionada = new JSpinner(modeloSpinner);

        botonAceptar = new JButton("Aceptar");

        JPanel panelSeleccion = new JPanel();

        panelSeleccion.add(habitacionSeleccionada);
        panelSeleccion.add(campoHabitacionSeleccionada);
        panelSeleccion.add(botonAceptar);

        contenedor.add(panelSeleccion);

        botonAceptar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == botonAceptar) {

            int habitacion = (int)
                    campoHabitacionSeleccionada.getValue();

            if (!hotel.buscarHabitaciónOcupada(habitacion)) {

                VentanaIngreso ventana =
                        new VentanaIngreso(hotel, habitacion);

                ventana.setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "La habitación está ocupada",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }
}
