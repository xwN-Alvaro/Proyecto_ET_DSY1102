package com.example.centrohidraulico_et.model;

public class BombaHidraulica extends ComponenteHidraulico {
    public static final String TIPO_NOMBRE = "Bomba hidráulica";
    private static final double COSTO_BASE = 60000;
    private static final double COSTO_POR_ORING = 5000;
    private static final double COSTO_PULIDO = 15000;

    private int cantidadOrings;
    private boolean pulido;

    public BombaHidraulica() {
    }

    public BombaHidraulica(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
    }

    public BombaHidraulica(int cantidadOrings, boolean pulido) {
        setCantidadOrings(cantidadOrings);
        setPulido(pulido);
    }

    public BombaHidraulica(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadOrings, boolean pulido) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite);
        setCantidadOrings(cantidadOrings);
        setPulido(pulido);
    }

    public BombaHidraulica(int anioModelo, String codigo, boolean conIva, String estado, String marcaVehiculo, String tipoAceite, int cantidadOrings, boolean pulido, Cliente cliente) {
        super(anioModelo, codigo, conIva, estado, marcaVehiculo, tipoAceite, cliente);
        setCantidadOrings(cantidadOrings);
        setPulido(pulido);
    }

    @Override
    public String getTipoNombre() {
        return TIPO_NOMBRE;
    }

    @Override
    public double calcularCostoBase() {
        double total = COSTO_BASE + (getCantidadOrings() * COSTO_POR_ORING);
        if (isPulido()) {
            total += COSTO_PULIDO;
        }
        return total;
    }

    @Override
    public int calcularHorasEntrega() {
        return 12;
    }

    public int getCantidadOrings() {
        if (cantidadOrings <= 0) {
            throw new IllegalArgumentException("Ingresa una cantidad de o-rings mayor a 0.");
        }
        return cantidadOrings;
    }

    public void setCantidadOrings(int cantidadOrings) {
        if (cantidadOrings <= 0) {
            throw new IllegalArgumentException("Ingresa una cantidad de o-rings mayor a 0.");
        }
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
}
