package com.example.centrohidraulico_et.model;

public abstract class ComponenteHidraulico {
    private String codigo;
    private String marcaVehiculo;
    private String tipoAceite;
    private int anioModelo;
    private boolean conIva;
    private String estado;

    public ComponenteHidraulico() {
    }

    public ComponenteHidraulico(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        this.anioModelo = anioModelo;
        this.codigo = codigo;
        this.conIva = conIva;
        this.estado = estado;
        this.marcaVehiculo = marcaVehiculo;
        this.tipoAceite = tipoAceite;
    }

    public int getAnioModelo() {
        return anioModelo;
    }

    public void setAnioModelo(int anioModelo) {
        this.anioModelo = anioModelo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public boolean isConIva() {
        return conIva;
    }

    public void setConIva(boolean conIva) {
        this.conIva = conIva;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMarcaVehiculo() {
        return marcaVehiculo;
    }

    public void setMarcaVehiculo(String marcaVehiculo) {
        this.marcaVehiculo = marcaVehiculo;
    }

    public String getTipoAceite() {
        return tipoAceite;
    }

    public void setTipoAceite(String tipoAceite) {
        this.tipoAceite = tipoAceite;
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
