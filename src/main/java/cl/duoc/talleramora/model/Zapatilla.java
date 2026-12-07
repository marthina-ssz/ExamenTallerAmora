package cl.duoc.talleramora.model;

import java.time.LocalDate;

public class Zapatilla extends Zapato {
    private String tipoPisada;
    private String tipoZapatilla;

    public Zapatilla() {
    }

    public Zapatilla(int codigo, int talla, String color, LocalDate fechaRecibido, String tipoDano, String estado, String tipoPisada, String tipoZapatilla) {
        super(codigo, talla, color, fechaRecibido, tipoDano, estado);
        this.tipoPisada = tipoPisada;
        this.tipoZapatilla = tipoZapatilla;
    }

    public String getTipoPisada() {
        return tipoPisada;
    }

    public void setTipoPisada(String tipoPisada) {
        this.tipoPisada = tipoPisada;
    }

    public String getTipoZapatilla() {
        return tipoZapatilla;
    }

    public void setTipoZapatilla(String tipoZapatilla) {
        this.tipoZapatilla = tipoZapatilla;
    }

    @Override
    public String toString() {
        return "Zapatilla{" +
                "tipoPisada='" + tipoPisada + '\'' +
                ", tipoZapatilla='" + tipoZapatilla + '\'' +
                '}';
    }

    @Override
    public double getPrecio() {
        return 0;
    }
}




