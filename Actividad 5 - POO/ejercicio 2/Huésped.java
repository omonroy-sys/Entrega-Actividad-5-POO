package com.mycompany.ejercicio_2_actividad5;

import java.util.Date;

public class Huésped {

    private String nombres;
    private String apellidos;
    private int documentoIdentidad;
    private Date fechaIngreso;
    private Date fechaSalida;

    public Huésped(String nombres, String apellidos, int documentoIdentidad) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documentoIdentidad = documentoIdentidad;
    }

    public void setFechaSalida(Date fecha) {
        fechaSalida = fecha;
    }

    public void setFechaIngreso(Date fecha) {
        fechaIngreso = fecha;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public Date getFechaSalida() {
        return fechaSalida;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public int getDocumentoIdentidad() {
        return documentoIdentidad;
    }

    public int obtenerDíasAlojamiento() {
        long diferencia = fechaSalida.getTime() - fechaIngreso.getTime();

        return (int) (diferencia / 86400000);
    }
}