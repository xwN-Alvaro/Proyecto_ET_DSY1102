package com.example.centrohidraulico_et.model;

public class CajaDireccion extends ComponenteHidraulico {
    public static final String TIPO_NOMBRE = "Caja de dirección";
    private static final double COSTO_BASE = 120000;
    private static final double COSTO_RECTIFICADO = 35000;
    private static final double COSTO_POR_RODAMIENTO = 15000;

    private boolean rectificadoSinfin;
    private int cantidadRodamientos;

    public CajaDireccion() {
    }

    public CajaDireccion(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
    }

    public CajaDireccion(int cantidadRodamientos, boolean rectificadoSinfin) {
        setCantidadRodamientos(cantidadRodamientos);
        setRectificadoSinfin(rectificadoSinfin);
    }

    public CajaDireccion(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadRodamientos, boolean rectificadoSinfin) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
        setCantidadRodamientos(cantidadRodamientos);
        setRectificadoSinfin(rectificadoSinfin);
    }

    public CajaDireccion(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadRodamientos, boolean rectificadoSinfin, Cliente cliente) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite, cliente);
        setCantidadRodamientos(cantidadRodamientos);
        setRectificadoSinfin(rectificadoSinfin);
    }

    @Override
    public String getTipoNombre() {
        return TIPO_NOMBRE;
    }

    @Override
    public double calcularCostoBase() {
        double total = COSTO_BASE + (getCantidadRodamientos() * COSTO_POR_RODAMIENTO);
        if (isRectificadoSinfin()) {
            total += COSTO_RECTIFICADO;
        }
        return total;
    }

    @Override
    public int calcularHorasEntrega() {
        return 24;
    }

    public int getCantidadRodamientos() {
        if (cantidadRodamientos <= 0) {
            throw new IllegalArgumentException("Ingresa una cantidad de rodamientos mayor a 0.");
        }
        return cantidadRodamientos;
    }

    public void setCantidadRodamientos(int cantidadRodamientos) {
        if (cantidadRodamientos <= 0) {
            throw new IllegalArgumentException("Ingresa una cantidad de rodamientos mayor a 0.");
        }
        this.cantidadRodamientos = cantidadRodamientos;
    }

    public boolean isRectificadoSinfin() {
        return rectificadoSinfin;
    }

    public void setRectificadoSinfin(boolean rectificadoSinfin) {
        this.rectificadoSinfin = rectificadoSinfin;
    }

    @Override
    public String toString() {
        return "CajaDireccion{" +
                "cantidadRodamientos=" + cantidadRodamientos +
                ", rectificadoSinfin=" + rectificadoSinfin +
                '}';
    }
}
