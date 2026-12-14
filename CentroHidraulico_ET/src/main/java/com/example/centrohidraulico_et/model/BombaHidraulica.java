package com.example.centrohidraulico_et.model;

public class BombaHidraulica extends ComponenteHidraulico implements Entrega{

    public static final String TIPO_NOMBRE = "Bomba hidráulica";
    private static final double COSTO_BASE = 60000;
    private static final double COSTO_POR_ORING = 5000;
    private static final double COSTO_PULIDO = 15000;
    public static final int MIN_ORINGS = 1;
    public static final int MAX_ORINGS = 12;

    private int cantidadOrings;
    private boolean pulido;

    public BombaHidraulica() {
    }

    public BombaHidraulica(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
    }

    public BombaHidraulica(int cantidadOrings, boolean pulido) {
        this.cantidadOrings = cantidadOrings;
        this.pulido = pulido;
    }

    public BombaHidraulica(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadOrings, boolean pulido) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
        this.cantidadOrings = cantidadOrings;
        this.pulido = pulido;
    }

    public int getCantidadOrings() {
        return cantidadOrings;
    }

    public void setCantidadOrings(int cantidadOrings) {
        this.cantidadOrings = cantidadOrings;
    }

    public boolean isPulido() {
        return pulido;
    }

    public void setPulido(boolean pulido) {
        this.pulido = pulido;
    }

    @Override
    public String toString() {
        return "BombaHidraulica{" +
                "cantidadOrings=" + cantidadOrings +
                ", pulido=" + pulido +
                '}';
    }
    @Override
    public int calcularHorasEntrega() {
        return 12;
    }
}
