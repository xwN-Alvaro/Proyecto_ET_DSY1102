package com.example.centrohidraulico_et.model;

public class Cliente {
    private String rut;
    private String nombreCompleto;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String rut, String nombreCompleto, String telefono) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
    }

    public String getRut() {
        if (rut == null || rut.trim().length() < 8) {
            throw new IllegalArgumentException("Ingresa un RUT válido.");
        }
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().length() < 8) {
            throw new IllegalArgumentException("Ingresa un RUT válido.");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getNombreCompleto() {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre completo del cliente.");
        }
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre completo del cliente.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        if (telefono == null || telefono.trim().length() < 8) {
            throw new IllegalArgumentException("Ingresa un número de teléfono válido.");
        }
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().length() < 8) {
            throw new IllegalArgumentException("Ingresa un número de teléfono válido.");
        }
        this.telefono = telefono.trim();
    }
}
