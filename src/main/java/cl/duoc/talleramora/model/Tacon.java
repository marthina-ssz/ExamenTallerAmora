package cl.duoc.talleramora.model;

import java.time.LocalDate;

public class Tacon extends Zapato{
    private int cmAltura;
    private boolean plataforma;
    private boolean abierto;

    public Tacon(int cmAltura, boolean plataforma, boolean abierto) {
        this.cmAltura = cmAltura;
        this.plataforma = plataforma;
        this.abierto = abierto;
    }

    public Tacon(int codigo, int talla, String color, LocalDate fechaRecibido, String tipoDano, String estado, int cmAltura, boolean plataforma, boolean abierto) {
        super(codigo, talla, color, fechaRecibido, tipoDano, estado);
        this.cmAltura = cmAltura;
        this.plataforma = plataforma;
        this.abierto = abierto;
    }


    public int getCmAltura() {
        return cmAltura;
    }

    public void setCmAltura(int cmAltura) {
        this.cmAltura = cmAltura;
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
}
