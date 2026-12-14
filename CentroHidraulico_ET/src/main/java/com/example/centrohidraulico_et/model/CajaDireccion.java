package com.example.centrohidraulico_et.model;

public class CajaDireccion extends ComponenteHidraulico implements Entrega {
    public static final String TIPO_NOMBRE = "Caja de dirección";
    private static final double COSTO_BASE = 120000;
    private static final double COSTO_RECTIFICADO = 35000;
    private static final double COSTO_POR_RODAMIENTO = 15000;
    public static final int MIN_RODAMIENTOS = 1;
    public static final int MAX_RODAMIENTOS = 6;

    private boolean rectificadoSinfin;
    private int cantidadRodamientos;

    public CajaDireccion() {
    }

    public CajaDireccion(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
    }

    public CajaDireccion(int cantidadRodamientos, boolean rectificadoSinfin) {
        this.cantidadRodamientos = cantidadRodamientos;
        this.rectificadoSinfin = rectificadoSinfin;
    }

    public CajaDireccion(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadRodamientos, boolean rectificadoSinfin) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
        this.cantidadRodamientos = cantidadRodamientos;
        this.rectificadoSinfin = rectificadoSinfin;
    }

    public int getCantidadRodamientos() {
        return cantidadRodamientos;
    }

    public void setCantidadRodamientos(int cantidadRodamientos) {
        this.cantidadRodamientos = cantidadRodamientos;
    }

    public boolean isRectificadoSinfin() {
        return rectificadoSinfin;
    }

    public void setRectificadoSinfin(boolean rectificadoSinfin) {
        this.rectificadoSinfin = rectificadoSinfin;
    }

    @Override
    public String
    toString() {
        return "CajaDireccion{" +
                "cantidadRodamientos=" + cantidadRodamientos +
                ", rectificadoSinfin=" + rectificadoSinfin +
                '}';
    }
    @Override
    public int calcularHorasEntrega() {
        return 24;
    }
}
