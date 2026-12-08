package cl.duoc.talleramora.model;

import java.time.LocalDate;

public abstract class Zapato implements Certificado{

    protected int codigo;
    protected int talla;
    protected String color;
    protected LocalDate fechaRecibido;
    protected LocalDate fechaSalida;
    protected String tipoDano;
    protected String estado;
    protected Cliente cliente;

    public Zapato() {
    }

    public Zapato(int codigo, int talla, String color, LocalDate fechaRecibido, LocalDate fechaSalida, String tipoDano, String estado, Cliente cliente) {
        this.codigo = codigo;
        setTalla(talla);
        this.color = color;
        this.fechaRecibido = fechaRecibido;
        this.fechaSalida = fechaSalida;
        this.tipoDano = tipoDano;
        this.estado = estado;
        this.cliente = cliente;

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

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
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
