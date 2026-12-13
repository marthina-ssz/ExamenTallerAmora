package cl.duoc.talleramora.model;

import java.sql.Date;
import java.time.LocalDate;

public abstract class Zapato implements Certificado{

    protected int codigo;
    protected int talla;
    protected String color;
    protected LocalDate fechaRecibido;
    protected LocalDate fechaSalida;
    protected String tipoDano;
    protected String estado;
    protected String tipoZapato;
    protected Cliente cliente;
    protected double precio;

    public Zapato() {
    }

    public Zapato(int codigo, int talla, String color, LocalDate fechaRecibido, LocalDate fechaSalida, String tipoDano, String estado, Cliente cliente, String tipoZapato) {
        setCodigo(codigo);
        setTalla(talla);
        setColor(color);
        setFechaRecibido(fechaRecibido);
        setFechaSalida(fechaSalida);
        this.tipoDano = tipoDano;
        this.estado = estado;
        this.cliente = cliente;
        this.tipoZapato = tipoZapato;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if(codigo<0){
            throw new IllegalArgumentException("El codigo no puede ser menor a 0");
        }else {
            this.codigo = codigo;
        }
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
        if(color==null || color.isBlank()){
            throw new IllegalArgumentException("El color no puede quedar nulo ni vacio");
        }else {
            this.color = color;
        }
    }

    public Date getFechaRecibido() {
        return (fechaRecibido != null) ? Date.valueOf(fechaRecibido) : null;
    }

    public void setFechaRecibido(LocalDate fechaRecibido) {
        if(fechaRecibido==null){
            throw new IllegalArgumentException("Fecha de ingreso no puede quedar vacía");
        }else{
            this.fechaRecibido = fechaRecibido;
        }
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

    public Date getFechaSalida() {
        return (fechaSalida != null) ? Date.valueOf(fechaSalida) : null;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        if(fechaSalida != null && this.fechaRecibido !=null && fechaSalida.isBefore(this.fechaRecibido)){
            throw new IllegalArgumentException("La fecha de entrega no puede ser antes que la fecha de ingreso");
        }else {
            this.fechaSalida = fechaSalida;
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getTipoZapato() {
        return tipoZapato;
    }

    public void setTipoZapato(String tipoZapato) {
        this.tipoZapato = tipoZapato;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getRutCliente() {
        return (cliente != null) ? cliente.getRutCliente() : "";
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

    public abstract double calcularPrecioFinal(int cantidadParesTipo);

    @Override
    public String ingresoReparacion() {
        return "====Certificado de ingreso====\n" +
                "rut cliente: " + this.cliente.getRutCliente() + "\n" +
                "Tipo de Zapato: "+ this.tipoZapato + "\n" +
                "Talla: " + this.talla +"\n" +
                "Fecha de ingreso: " + this.fechaRecibido + "\n" +
                "Tipo de daño: " + this.tipoDano+"\n";
    }

    @Override
    public String certificadoEntrega() {
        return "====Certificado de entrega====\n" +
                "Codigo Zapato: "+this.codigo+"\n" +
                "Rut cliente: "+this.cliente.getRutCliente() +"\n" +
                "Tipo de Zapato: "+this.tipoZapato +
                "Fecha de entrega: "+this.fechaSalida;
    }

    public abstract String getDetalle();
}
