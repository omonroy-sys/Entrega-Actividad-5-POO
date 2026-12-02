package com.mycompany.ejercicio_1_actividad5;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;

public class VentanaNómina extends JFrame {

    private Container contenedor;
    private ListaEmpleados lista;

    private JLabel empleados, nómina;
    private JTable tabla;

    public VentanaNómina(ListaEmpleados lista) {

        this.lista = lista;

        inicio();

        setTitle("Nómina de Empleados");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    public void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        empleados = new JLabel("Lista de empleados:");
        empleados.setBounds(20, 10, 200, 23);

        String[][] datos = lista.obtenerMatriz();

        String[] titulos = {
            "NOMBRE",
            "APELLIDOS",
            "SUELDO"
        };

        DefaultTableModel model = new DefaultTableModel(datos, titulos) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 40, 310, 110);

        nómina = new JLabel();

        nómina.setText("Total nómina mensual = $ "
                + String.format("%.2f", lista.totalNómina));

        nómina.setBounds(20, 160, 300, 23);

        contenedor.add(empleados);
        contenedor.add(scroll);
        contenedor.add(nómina);
    }
}

