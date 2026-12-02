package com.mycompany.ejercicio_2_actividad5;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class Hotel {

    public static Vector<Habitación> listaHabitaciones;

    public Hotel() {

        listaHabitaciones = new Vector<Habitación>();

        for (int i = 1; i <= 10; i++) {

            double precio = (i <= 5) ? 120000 : 160000;

            Habitación habitación = new Habitación(i, true, precio);

            listaHabitaciones.add(habitación);
        }
    }

    public String buscarFechaIngresoHabitación(int número) {

        for (Habitación habitación : listaHabitaciones) {

            if (habitación.getNúmeroHabitación() == número
                    && habitación.getHuésped() != null) {

                Date fecha = habitación.getHuésped().getFechaIngreso();

                DateFormat formatoFecha =
                        new SimpleDateFormat("yyyy-MM-dd");

                return formatoFecha.format(fecha);
            }
        }

        return "";
    }

    public boolean buscarHabitaciónOcupada(int número) {

        for (Habitación habitación : listaHabitaciones) {

            if (habitación.getNúmeroHabitación() == número
                    && !habitación.getDisponible()) {

                return true;
            }
        }

        return false;
    }
}