package com.example.centrohidraulico_et.model;

public class Cremallera extends ComponenteHidraulico implements Entrega {
    public static final String TIPO_NOMBRE = "Cremallera";
    private static final double COSTO_BASE = 80000;
    private static final double COSTO_CROMADO = 20000;
    private static final double COSTO_POR_RETEN = 10000;
    public static final int MIN_RETENES = 1;
    public static final int MAX_RETENES = 8;

    private boolean cromado;
    private int cantidadRetenes;

    public Cremallera(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
    }

    public Cremallera(int cantidadRetenes, boolean cromado) {
        this.cantidadRetenes = cantidadRetenes;
        this.cromado = cromado;
    }

    public Cremallera(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadRetenes, boolean cromado) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
        this.cantidadRetenes = cantidadRetenes;
        this.cromado = cromado;
    }

    public int getCantidadRetenes() {
        return cantidadRetenes;
    }

    public void setCantidadRetenes(int cantidadRetenes) {
        this.cantidadRetenes = cantidadRetenes;
    }

    public boolean isCromado() {
        return cromado;
    }

    public void setCromado(boolean cromado) {
        this.cromado = cromado;
    }

    @Override
    public String toString() {
        return "Cremallera{" +
                "cantidadRetenes=" + cantidadRetenes +
                ", cromado=" + cromado +
                '}';
    }
    @Override
    public int calcularHorasEntrega() {
        return 24;
    }
}

