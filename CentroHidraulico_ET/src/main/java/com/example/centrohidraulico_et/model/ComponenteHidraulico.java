package com.example.centrohidraulico_et.model;

import java.util.Arrays;
import java.util.List;

public abstract class ComponenteHidraulico implements Entrega {
    public static final List<String> ESTADOS_VALIDOS = Arrays.asList(
            "En diagnóstico",
            "Presupuestado",
            "En reparación",
            "Entregado"
    );

    private String codigo;
    private String marcaVehiculo;
    private String tipoAceite;
    private int anioModelo;
    private boolean conIva;
    private String estado;
    private Cliente cliente;

    public ComponenteHidraulico() {
    }

    public ComponenteHidraulico(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        setAnioModelo(anioModelo);
        setCodigo(codigo);
        setConIva(conIva);
        setEstado(estado);
        setMarcaVehiculo(marcaVehiculo);
        setTipoAceite(tipoAceite);
    }

    public ComponenteHidraulico(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, Cliente cliente) {
        setAnioModelo(anioModelo);
        setCodigo(codigo);
        setConIva(conIva);
        setEstado(estado);
        setMarcaVehiculo(marcaVehiculo);
        setTipoAceite(tipoAceite);
        setCliente(cliente);
    }

    public abstract String getTipoNombre();

    public abstract double calcularCostoBase();

    public double calcularTotal() {
        double base = calcularCostoBase();
        if (isConIva()) {
            return base * 1.19;
        }
        return base;
    }

    public String getNombreCliente() {
        return cliente != null ? cliente.getNombreCompleto() : "";
    }

    public String getRutCliente() {
        return cliente != null ? cliente.getRut() : "";
    }

    public int getHorasEntrega() {
        return calcularHorasEntrega();
    }

    public int getAnioModelo() {
        if (anioModelo <= 0) {
            throw new IllegalArgumentException("Ingresa un año válido.");
        }
        return anioModelo;
    }

    public void setAnioModelo(int anioModelo) {
        if (anioModelo <= 0) {
            throw new IllegalArgumentException("Ingresa un año válido.");
        }
        this.anioModelo = anioModelo;
    }

    public String getCodigo() {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el código.");
        }
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa el código.");
        }
        this.codigo = codigo.trim().toUpperCase();
    }

    public boolean isConIva() {
        return conIva;
    }

    public void setConIva(boolean conIva) {
        this.conIva = conIva;
    }

    public String getEstado() {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecciona un estado.");
        }
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecciona un estado.");
        }
        this.estado = estado.trim();
    }

    public String getMarcaVehiculo() {
        if (marcaVehiculo == null || marcaVehiculo.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa la marca del vehículo.");
        }
        return marcaVehiculo;
    }

    public void setMarcaVehiculo(String marcaVehiculo) {
        if (marcaVehiculo == null || marcaVehiculo.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingresa la marca del vehículo.");
        }
        this.marcaVehiculo = marcaVehiculo.trim();
    }

    public String getTipoAceite() {
        if (tipoAceite == null || tipoAceite.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecciona un tipo de aceite.");
        }
        return tipoAceite;
    }

    public void setTipoAceite(String tipoAceite) {
        if (tipoAceite == null || tipoAceite.trim().isEmpty()) {
            throw new IllegalArgumentException("Selecciona un tipo de aceite.");
        }
        this.tipoAceite = tipoAceite.trim();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Debes asignar un cliente.");
        }
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "ComponenteHidraulico{" +
                "anioModelo=" + anioModelo +
                ", codigo='" + codigo + '\'' +
                ", marcaVehiculo='" + marcaVehiculo + '\'' +
                ", tipoAceite='" + tipoAceite + '\'' +
                ", conIva=" + conIva +
                ", estado='" + estado + '\'' +
                '}';
    }
}
