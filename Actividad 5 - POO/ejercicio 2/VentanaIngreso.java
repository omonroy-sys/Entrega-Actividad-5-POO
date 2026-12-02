package com.mycompany.ejercicio_2_actividad5;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

public class VentanaIngreso extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel habitacion;
    private JLabel nombre;
    private JLabel apellidos;
    private JLabel documentoIdentidad;
    private JLabel fechaIngreso;

    private JTextField campoNombre;
    private JTextField campoApellidos;
    private JTextField campoDocumentoIdentidad;
    private JTextField campoFechaIngreso;

    private JButton aceptar;
    private JButton cancelar;

    private Hotel hotel;
    private int numeroHabitacionReservada;

    public VentanaIngreso(Hotel hotel, int numeroHabitacionReservada) {

        this.hotel = hotel;
        this.numeroHabitacionReservada = numeroHabitacionReservada;

        inicio();

        setTitle("Registro de huésped");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(new GridLayout(6, 2, 8, 8));

        habitacion = new JLabel(
                "Habitación: " + numeroHabitacionReservada
        );

        fechaIngreso = new JLabel("Fecha de ingreso (yyyy-MM-dd):");
        campoFechaIngreso = new JTextField();

        nombre = new JLabel("Nombres:");
        campoNombre = new JTextField();

        apellidos = new JLabel("Apellidos:");
        campoApellidos = new JTextField();

        documentoIdentidad = new JLabel("Documento:");
        campoDocumentoIdentidad = new JTextField();

        aceptar = new JButton("Aceptar");
        cancelar = new JButton("Cancelar");

        contenedor.add(habitacion);
        contenedor.add(new JLabel(""));

        contenedor.add(fechaIngreso);
        contenedor.add(campoFechaIngreso);

        contenedor.add(nombre);
        contenedor.add(campoNombre);

        contenedor.add(apellidos);
        contenedor.add(campoApellidos);

        contenedor.add(documentoIdentidad);
        contenedor.add(campoDocumentoIdentidad);

        contenedor.add(aceptar);
        contenedor.add(cancelar);

        aceptar.addActionListener(this);
        cancelar.addActionListener(this);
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

        if (evento.getSource() == aceptar) {

            String nombres = campoNombre.getText().trim();
            String apellidos = campoApellidos.getText().trim();
            String documento = campoDocumentoIdentidad.getText().trim();
            String fecha = campoFechaIngreso.getText().trim();

            if (nombres.isEmpty() || apellidos.isEmpty()
                    || documento.isEmpty() || fecha.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Todos los campos son obligatorios",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            if (!documento.matches("[0-9]+")) {

                JOptionPane.showMessageDialog(
                        this,
                        "El documento debe contener solamente números",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            if (!validarFecha(fecha)) {

                JOptionPane.showMessageDialog(
                        this,
                        "La fecha debe tener el formato yyyy-MM-dd",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            if (hotel.buscarHabitaciónOcupada(numeroHabitacionReservada)) {

                JOptionPane.showMessageDialog(
                        this,
                        "La habitación ya está ocupada",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            try {

                SimpleDateFormat formato =
                        new SimpleDateFormat("yyyy-MM-dd");

                formato.setLenient(false);

                Date fechaIngreso = formato.parse(fecha);

                int documentoNumerico = Integer.parseInt(documento);

                Habitación habitacion = hotel.listaHabitaciones
                        .get(numeroHabitacionReservada - 1);

                Huésped huesped = new Huésped(
                        nombres,
                        apellidos,
                        documentoNumerico
                );

                huesped.setFechaIngreso(fechaIngreso);

                habitacion.setHuésped(huesped);
                habitacion.setDisponible(false);

                JOptionPane.showMessageDialog(
                        this,
                        "El huésped ha sido registrado correctamente",
                        "Registro exitoso",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "El documento supera el límite permitido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            } catch (ParseException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error al procesar la fecha",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }

        if (evento.getSource() == cancelar) {

            dispose();
        }
    }
}
