package cl.duoc.talleramora.model;

import java.time.LocalDate;

public class Zapatilla extends Zapato {
    private String tipoPisada;
    private String tipoZapatilla;

    public Zapatilla() {
    }

    public Zapatilla(int codigo, int talla, String color, LocalDate fechaRecibido, LocalDate fechaSalida, String tipoDano, String estado, Cliente cliente, String tipoZapato, String tipoPisada, String tipoZapatilla) {
        super(codigo, talla, color, fechaRecibido, fechaSalida, tipoDano, estado, cliente, tipoZapato);
        setTipoPisada(tipoPisada);
        setTipoZapatilla(tipoZapatilla);
    }

    public String getTipoPisada() {
        return tipoPisada;
    }

    public void setTipoPisada(String tipoPisada) {
        if(tipoPisada==null || tipoPisada.isBlank()){
            throw new IllegalArgumentException("Seleccione un tipo de pisada");
        }else {
            this.tipoPisada = tipoPisada;
        }
    }

    public String getTipoZapatilla() {
        return tipoZapatilla;
    }

    public void setTipoZapatilla(String tipoZapatilla) {
        if(tipoZapatilla==null || tipoZapatilla.isBlank()){
            throw new IllegalArgumentException("Seleccione el tipo de zapatilla");
        }else {
            this.tipoZapatilla = tipoZapatilla;
        }
    }

    @Override
    public String toString() {
        return "Zapatilla{" +
                "tipoPisada='" + tipoPisada + '\'' +
                ", tipoZapatilla='" + tipoZapatilla + '\'' +
                '}';
    }

    @Override
    public double calcularPrecioFinal(int cantidadZapatillas) {
        double precioBase = 30000;
        double total = precioBase;

        if (cantidadZapatillas >= 3) {
            total=  precioBase - (precioBase * 0.20);
        }
        if(this.getTipoDano().equals("Roto")){
            total += 5000;
        }
        return total;
    }

    @Override
    public String getDetalle() {
        return "Zapatilla | "+tipoZapatilla;
    }
}




