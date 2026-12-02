
package com.mycompany.ejercicio_2_actividad5;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

public class VentanaSalida extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel habitacion;
    private JLabel fechaIngreso;
    private JLabel fechaSalida;
    private JLabel cantidadDias;
    private JLabel totalPago;

    private JTextField campoFechaSalida;

    private JButton calcular;
    private JButton registrarSalida;

    private Hotel hotel;

    private int numeroHabitacion;
    private int posicionHabitacion;

    private Habitación habitacionOcupada;

    private boolean calculoRealizado = false;

    public VentanaSalida(Hotel hotel, int numero) {

        this.hotel = hotel;
        this.numeroHabitacion = numero;

        posicionHabitacion = numero - 1;

        habitacionOcupada = hotel.listaHabitaciones
                .get(posicionHabitacion);

        inicio();

        setTitle("Salida de huéspedes");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void inicio() {

        contenedor = getContentPane();

        contenedor.setLayout(new GridLayout(6, 2, 8, 8));

        habitacion = new JLabel(
                "Habitación: " + numeroHabitacion
        );

        String fecha = hotel.buscarFechaIngresoHabitación(
                numeroHabitacion
        );

        fechaIngreso = new JLabel(
                "Fecha de ingreso: " + fecha
        );

        fechaSalida = new JLabel(
                "Fecha de salida (yyyy-MM-dd):"
        );

        campoFechaSalida = new JTextField();

        calcular = new JButton("Calcular");

        cantidadDias = new JLabel(
                "Cantidad de días: "
        );

        totalPago = new JLabel(
                "Total: $0"
        );

        registrarSalida = new JButton(
                "Registrar salida"
        );

        registrarSalida.setEnabled(false);

        contenedor.add(habitacion);
        contenedor.add(new JLabel(""));

        contenedor.add(fechaIngreso);
        contenedor.add(new JLabel(""));

        contenedor.add(fechaSalida);
        contenedor.add(campoFechaSalida);

        contenedor.add(calcular);
        contenedor.add(new JLabel(""));

        contenedor.add(cantidadDias);
        contenedor.add(totalPago);

        contenedor.add(registrarSalida);
        contenedor.add(new JLabel(""));

        calcular.addActionListener(this);
        registrarSalida.addActionListener(this);
    }

    private boolean validarFecha(String fecha) {

        SimpleDateFormat formato =
                new SimpleDateFormat("yyyy-MM-dd");

        formato.setLenient(false);

        try {

            Date fechaValidada = formato.parse(fecha);

            return fecha.equals(formato.format(fechaValidada));

        } catch (ParseException e) {

            return false;
        }
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == calcular) {

            calculoRealizado = false;
            registrarSalida.setEnabled(false);

            String fechaS = campoFechaSalida.getText().trim();

            if (fechaS.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Ingrese la fecha de salida",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            if (!validarFecha(fechaS)) {

                JOptionPane.showMessageDialog(
                        this,
                        "La fecha debe tener el formato yyyy-MM-dd",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            try {

                SimpleDateFormat formato =
                        new SimpleDateFormat("yyyy-MM-dd");

                formato.setLenient(false);

                Date fecha2 = formato.parse(fechaS);

                Date fecha1 = habitacionOcupada
                        .getHuésped()
                        .getFechaIngreso();

                if (!fecha2.after(fecha1)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "La fecha de salida debe ser posterior a la fecha de ingreso",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                habitacionOcupada.getHuésped()
                        .setFechaSalida(fecha2);

                int dias = habitacionOcupada
                        .getHuésped()
                        .obtenerDíasAlojamiento();

                double total = dias *
                        habitacionOcupada.getPrecioDía();

                cantidadDias.setText(
                        "Cantidad de días: " + dias
                );

                totalPago.setText(
                        "Total: $" + String.format("%.0f", total)
                );

                calculoRealizado = true;

                registrarSalida.setEnabled(true);

            } catch (ParseException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error al procesar la fecha",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        if (evento.getSource() == registrarSalida) {

            if (!calculoRealizado) {
                return;
            }

            habitacionOcupada.setHuésped(null);

            habitacionOcupada.setDisponible(true);

            hotel.listaHabitaciones.set(
                    posicionHabitacion,
                    habitacionOcupada
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Se ha registrado la salida del huésped correctamente",
                    "Salida registrada",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
        }
    }
}