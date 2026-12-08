package cl.duoc.talleramora.model;

public class Cliente {
    //crear clase atributos rut, p_nombre, p_apellido, s_apellido, telefono
    private String rutCliente;
    private String Nombre;
    private String pApellido;
    private String sApellido;
    private int telefono;

    public Cliente() {
    }

    public Cliente(String rutCliente, String nombre, String pApellido, String sApellido, int telefono) {
        this.rutCliente = rutCliente;
        Nombre = nombre;
        this.pApellido = pApellido;
        this.sApellido = sApellido;
        this.telefono = telefono;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRut(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getpApellido() {
        return pApellido;
    }

    public void setpApellido(String pApellido) {
        this.pApellido = pApellido;
    }

    public String getsApellido() {
        return sApellido;
    }

    public void setsApellido(String sApellido) {
        this.sApellido = sApellido;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    @Override
    public String
    toString() {
        return "Cliente{" +
                "rut='" + rutCliente + '\'' +
                ", Nombre='" + Nombre + '\'' +
                ", pApellido='" + pApellido + '\'' +
                ", sApellido='" + sApellido + '\'' +
                ", telefono=" + telefono +
                '}';
    }
}
