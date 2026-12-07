package cl.duoc.talleramora.model;

import java.time.LocalDate;

public abstract class Zapato implements Certificado{

    protected int codigo;
    protected int talla;
    protected String color;
    protected LocalDate fechaRecibido;
    protected String tipoDano;
    protected String estado;

    public Zapato() {
    }

    public Zapato(int codigo, int talla, String color, LocalDate fechaRecibido, String tipoDano, String estado) {
        this.codigo = codigo;
        setTalla(talla);
        this.color = color;
        this.fechaRecibido = fechaRecibido;
        this.tipoDano = tipoDano;
        this.estado = estado;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        if(talla<14 || talla>52){
            throw new IllegalArgumentException("La talla debe ser entre 14 y 52");
        }else {
            this.talla = talla;
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if(color==null && color.isBlank()){
            throw new IllegalArgumentException("El color no puede quedar nulo ni vacio");
        }else {
            this.color = color;
        }
    }

    public LocalDate getFechaRecibido() {
        return fechaRecibido;
    }

    public void setFechaRecibido(LocalDate fechaRecibido) {
        this.fechaRecibido = fechaRecibido;
    }

    public String getTipoDano() {
        return tipoDano;
    }

    public void setTipoDano(String tipoDano) {
        this.tipoDano = tipoDano;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Zapato{" +
                "codigo=" + codigo +
                ", talla=" + talla +
                ", color='" + color + '\'' +
                ", fechaRecibido=" + fechaRecibido +
                ", tipoDano='" + tipoDano + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }

    public abstract double getPrecio();

    @Override
    public String ingresoReparacion() {
        return "";
    }

    @Override
    public String certificadoEntrega() {
        return "";
    }
}
