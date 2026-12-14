package com.example.centrohidraulico_et.model;

public class Cremallera extends ComponenteHidraulico {
    public static final String TIPO_NOMBRE = "Cremallera";
    private static final double COSTO_BASE = 80000;
    private static final double COSTO_CROMADO = 20000;
    private static final double COSTO_POR_RETEN = 10000;

    private boolean cromado;
    private int cantidadRetenes;

    public Cremallera(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
    }

    public Cremallera(int cantidadRetenes, boolean cromado) {
        setCantidadRetenes(cantidadRetenes);
        setCromado(cromado);
    }

    public Cremallera(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadRetenes, boolean cromado) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
        setCantidadRetenes(cantidadRetenes);
        setCromado(cromado);
    }

    public Cremallera(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadRetenes, boolean cromado, Cliente cliente) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite, cliente);
        setCantidadRetenes(cantidadRetenes);
        setCromado(cromado);
    }

    @Override
    public String getTipoNombre() {
        return TIPO_NOMBRE;
    }

    @Override
    public double calcularCostoBase() {
        double total = COSTO_BASE + (getCantidadRetenes() * COSTO_POR_RETEN);
        if (isCromado()) {
            total += COSTO_CROMADO;
        }
        return total;
    }

    @Override
    public int calcularHorasEntrega() {
        return 24;
    }

    public int getCantidadRetenes() {
        if (cantidadRetenes <= 0) {
            throw new IllegalArgumentException("Ingresa una cantidad de retenes mayor a 0.");
        }
        return cantidadRetenes;
    }

    public void setCantidadRetenes(int cantidadRetenes) {
        if (cantidadRetenes <= 0) {
            throw new IllegalArgumentException("Ingresa una cantidad de retenes mayor a 0.");
        }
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
}

