package cl.duoc.talleramora.model;

import java.time.LocalDate;

public class Tacon extends Zapato {
    private int cmAltura;
    private boolean plataforma;
    private boolean abierto;

    public Tacon() {
    }

    public Tacon(int codigo, int talla, String color, LocalDate fechaRecibido, LocalDate fechaSalida, String tipoDano, String estado, Cliente cliente, String tipoZapato, int cmAltura, boolean plataforma, boolean abierto) {
        super(codigo, talla, color, fechaRecibido, fechaSalida, tipoDano, estado, cliente, tipoZapato);
        setCmAltura(cmAltura);
        this.plataforma = plataforma;
        this.abierto = abierto;
    }

    public int getCmAltura() {
        return cmAltura;
    }

    public void setCmAltura(int cmAltura) {
        if(cmAltura<0 || cmAltura>40){
            throw new IllegalArgumentException("Los cm de altura no puede ser negativo");
        }else {
            this.cmAltura = cmAltura;
        }
    }

    public boolean isPlataforma() {
        return plataforma;
    }

    public void setPlataforma(boolean plataforma) {
        this.plataforma = plataforma;
    }

    public boolean isAbierto() {
        return abierto;
    }

    public void setAbierto(boolean abierto) {
        this.abierto = abierto;
    }

    @Override
    public String toString() {
        return "Tacon{" +
                "cmAltura=" + cmAltura +
                ", plataforma=" + plataforma +
                ", abierto=" + abierto +
                '}';
    }

    @Override
    public double calcularPrecioFinal(int cantidadTacones) {
        double precioBase = 25000;
        double total = precioBase;

        if (cantidadTacones >= 2) {
            total=  precioBase - (precioBase * 0.15);
        }

        if(this.getTipoDano().equals("Roto")){
            total += 5000;
        }
        return total;
    }

    @Override
    public String getDetalle() {
        return "Tacon | "+  cmAltura +"cm";
    }
}
