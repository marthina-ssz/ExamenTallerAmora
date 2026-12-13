package cl.duoc.talleramora.repository;

import cl.duoc.talleramora.model.Cliente;
import cl.duoc.talleramora.model.Tacon;
import cl.duoc.talleramora.model.Zapatilla;
import cl.duoc.talleramora.model.Zapato;
import cl.duoc.talleramora.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TallerRepository {

    private static Connection coneLocal;

    public TallerRepository() {
    }

    public boolean agregarZapato(Zapato z) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sqlCliente = "INSERT IGNORE INTO cliente (rut_cliente, nombre, p_apellido, s_apellido, telefono)" +
                                "VALUES (?,?,?,?,?)";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1, z.getCliente().getRutCliente());
            psCliente.setString(2, z.getCliente().getNombre());
            psCliente.setString(3, z.getCliente().getpApellido());
            psCliente.setString(4, z.getCliente().getsApellido());
            psCliente.setInt(5, z.getCliente().getTelefono());

            psCliente.executeUpdate();

            String sql = "INSERT INTO zapato (talla, color, fecha_entrada, fecha_salida, tipo_dano, estado, tipo_zapato," +
                        "cm_altura, tiene_plataforma, es_abierto, tipo_zapatilla, pisada, rut_cliente, precio)" +
                        "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, z.getTalla());
            ps.setString(2, z.getColor());
            ps.setDate(3, z.getFechaRecibido());
            ps.setDate(4, z.getFechaSalida());
            ps.setString(5, z.getTipoDano());
            ps.setString(6, z.getEstado());
            ps.setString(7, z.getTipoZapato());
            if(z instanceof Zapatilla){
                Zapatilla za = (Zapatilla) z;
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.BOOLEAN);
                ps.setString(11, za.getTipoZapatilla());
                ps.setString(12, za.getTipoPisada());
            } else if (z instanceof Tacon) {
                Tacon t = (Tacon) z;
                ps.setInt(8, t.getCmAltura());
                ps.setBoolean(9, t.isPlataforma());
                ps.setBoolean(10, t.isAbierto());
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
            }

            ps.setString(13, z.getCliente().getRutCliente());
            ps.setDouble(14, z.getPrecio());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }

        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }return resp;

    }

    public boolean modificarZapato(Zapato z) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sqlCliente = "UPDATE cliente SET nombre=?, p_apellido=?, s_apellido=?, telefono=? " +
                                "WHERE rut_cliente=?";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1, z.getCliente().getNombre());
            psCliente.setString(2, z.getCliente().getpApellido());
            psCliente.setString(3, z.getCliente().getsApellido());
            psCliente.setInt(4, z.getCliente().getTelefono());
            psCliente.setString(5, z.getCliente().getRutCliente());
            psCliente.executeUpdate();


            String sql = "UPDATE zapato SET talla=?, color=?, fecha_entrada=?, fecha_salida=?, tipo_dano=?,estado=?, tipo_zapato=?," +
                        "cm_altura=?, tiene_plataforma=?, es_abierto=?, tipo_zapatilla=?, pisada=?, rut_cliente=?, precio=? " +
                        "WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, z.getTalla());
            ps.setString(2, z.getColor());
            ps.setDate(3, z.getFechaRecibido());
            ps.setDate(4, z.getFechaSalida());
            ps.setString(5, z.getTipoDano());
            ps.setString(6, z.getEstado());
            ps.setString(7, z.getTipoZapato());
            if(z instanceof Zapatilla){
                Zapatilla za = (Zapatilla) z;
                ps.setNull(8, Types.INTEGER);
                ps.setNull(9, Types.BOOLEAN);
                ps.setNull(10, Types.BOOLEAN);
                ps.setString(11, za.getTipoZapatilla());
                ps.setString(12, za.getTipoPisada());
            } else if (z instanceof Tacon) {
                Tacon t = (Tacon) z;
                ps.setInt(8, t.getCmAltura());
                ps.setBoolean(9, t.isPlataforma());
                ps.setBoolean(10, t.isAbierto());
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.VARCHAR);
            }

            ps.setString(13, z.getCliente().getRutCliente());
            ps.setDouble(14, z.getPrecio());
            ps.setDouble(15, z.getCodigo());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }

        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }return resp;
    }

    public boolean eliminarZapato(int codigo) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM zapato WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, codigo);

            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }return resp;
    }

    public static ArrayList<Zapato> obtenerZapatos(String rutCliente) throws SQLException {
        ArrayList<Zapato> zapatos = new ArrayList<>();
        try{
            coneLocal = new Conexion().getCone();
            String sqlCliente = "SELECT * FROM cliente WHERE rut_cliente=?";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1, rutCliente);
            ResultSet rsCliente = psCliente.executeQuery();

            Cliente cliente = null;
            if(rsCliente.next()){
                cliente = new Cliente(
                        rsCliente.getString(1),
                        rsCliente.getString(2),
                        rsCliente.getString(3),
                        rsCliente.getString(4),
                        rsCliente.getInt(5)
                );
            }

            if(cliente==null){
                return zapatos;
            }

            String sql ="SELECT * FROM zapato WHERE rut_cliente=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rutCliente);
            ResultSet rs = ps.executeQuery();

            while (rs.next() ){
                Zapato z;
                int codigo = rs.getInt(1);
                int talla = rs.getInt(2);
                String color = rs.getString(3);
                LocalDate fechaRecibido = rs.getDate(4).toLocalDate();
                Date sqlSalida = rs.getDate(5);
                LocalDate fechaEntregado = (sqlSalida != null) ? sqlSalida.toLocalDate() : null;
                String tipoDano = rs.getString(6);
                String estado = rs.getString(7);

                String tipoZapato = rs.getString(8);
                if(tipoZapato.equals("Tacon")){
                    int cmAltura = rs.getInt(9);
                    boolean tienePlataforma = rs.getBoolean(10);
                    boolean esAbierto = rs.getBoolean(11);

                    z = new Tacon(codigo,talla,color, fechaRecibido, fechaEntregado, tipoDano, estado, cliente, tipoZapato, cmAltura, tienePlataforma, esAbierto);

                }else {
                    String tipoZapatilla = rs.getString(12);
                    String pisada = rs.getString(13);

                    z = new Zapatilla(codigo,talla, color, fechaRecibido,fechaEntregado, tipoDano, estado, cliente, tipoZapato, pisada, tipoZapatilla);

                }

                double precio = rs.getDouble(15);
                z.setPrecio(precio);
                zapatos.add(z);
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return zapatos;
    }

    public Zapato obtenerZapato(int codigoBuscado) throws SQLException{
        Zapato z = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM zapato WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, codigoBuscado);
            ResultSet rs =ps.executeQuery();
            while( rs.next()) {
                int codigo = rs.getInt(1);
                int talla = rs.getInt(2);
                String color = rs.getString(3);
                LocalDate fechaRecibido = rs.getDate(4).toLocalDate();
                Date sqlSalida = rs.getDate(5);
                LocalDate fechaEntregado = (sqlSalida != null) ? sqlSalida.toLocalDate() : null;
                String tipoDano = rs.getString(6);
                String estado = rs.getString(7);
                String rutCliente = rs.getString(14);

                double precio = rs.getDouble(15);
                Cliente cliente = null;
                String sqlCliente = "SELECT * FROM cliente WHERE rut_cliente=?";
                PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
                psCliente.setString(1, rutCliente);
                ResultSet rsCliente = psCliente.executeQuery();
                if (rsCliente.next()) {
                    cliente = new Cliente(
                            rsCliente.getString(1),
                            rsCliente.getString(2),
                            rsCliente.getString(3),
                            rsCliente.getString(4),
                            rsCliente.getInt(5)
                    );
                }

                String tipoZapato = rs.getString(8);
                if(tipoZapato.equals("Tacon")){
                    int cmAltura = rs.getInt(9);
                    boolean tienePlataforma = rs.getBoolean(10);
                    boolean esAbierto = rs.getBoolean(11);

                    z = new Tacon(codigo,talla,color, fechaRecibido, fechaEntregado, tipoDano, estado, cliente, tipoZapato, cmAltura, tienePlataforma, esAbierto);

                }else {
                    String tipoZapatilla = rs.getString(12);
                    String pisada = rs.getString(13);

                    z = new Zapatilla(codigo,talla, color, fechaRecibido,fechaEntregado, tipoDano, estado, cliente, tipoZapato, pisada, tipoZapatilla);

                }

                z.setPrecio(precio);
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }return z;
    }

    public static int zapatosCliente(String rutCliente) throws SQLException{
        int total = 0;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT COUNT(*) FROM zapato WHERE rut_cliente =? AND estado!='Entregado'";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rutCliente);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                total = rs.getInt(1);
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return total;
    }

    public static int zapatosSinEntregar(String tipoZapato) throws SQLException{
        int total=0;
        try {
            coneLocal = new Conexion().getCone();
            String sql ="SELECT COUNT(*) FROM zapato WHERE tipo_zapato=? AND estado!='Entregado'";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, tipoZapato);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                total = rs.getInt(1);
            }

        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return total;
    }

    public void descuentoCliente(String rutCliente) throws SQLException {
        ArrayList<Zapato> listaZapatos = obtenerZapatos(rutCliente);
        int cantSinEntregar = zapatosCliente(rutCliente);
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE zapato SET precio=? WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

            for (Zapato z : listaZapatos) {
                double precioFinal = z.calcularPrecioFinal(cantSinEntregar);
                if (!z.getEstado().equals("Entregado") && cantSinEntregar >= 3) {
                    precioFinal = precioFinal * 0.90;
                }

                ps.setDouble(1, precioFinal);
                ps.setInt(2, z.getCodigo());
                ps.executeUpdate();
            }

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
    }


    public static ArrayList<Zapato> obtenerZapatos() throws SQLException {
        ArrayList<Zapato> zapatos = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM zapato";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Zapato z;
                int codigo = rs.getInt(1);
                int talla = rs.getInt(2);
                String color = rs.getString(3);
                LocalDate fechaRecibido = rs.getDate(4).toLocalDate();
                Date sqlSalida = rs.getDate(5);
                LocalDate fechaEntregado = (sqlSalida != null) ? sqlSalida.toLocalDate() : null;
                String tipoDano = rs.getString(6);
                String estado = rs.getString(7);
                String tipoZapato = rs.getString(8);

                // Traemos al cliente de esa fila (columna 14 es rut_cliente)
                String rutCliente = rs.getString(14);
                Cliente cliente = null;
                String sqlCliente = "SELECT * FROM cliente WHERE rut_cliente=?";
                PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
                psCliente.setString(1, rutCliente);
                ResultSet rsCliente = psCliente.executeQuery();
                if (rsCliente.next()) {
                    cliente = new Cliente(
                            rsCliente.getString(1),
                            rsCliente.getString(2),
                            rsCliente.getString(3),
                            rsCliente.getString(4),
                            rsCliente.getInt(5)
                    );
                }

                if (tipoZapato.equals("Tacon")) {
                    int cmAltura = rs.getInt(9);
                    boolean tienePlataforma = rs.getBoolean(10);
                    boolean esAbierto = rs.getBoolean(11);
                    z = new Tacon(codigo, talla, color, fechaRecibido, fechaEntregado, tipoDano, estado, cliente, tipoZapato, cmAltura, tienePlataforma, esAbierto);
                } else {
                    String tipoZapatilla = rs.getString(12);
                    String pisada = rs.getString(13);
                    z = new Zapatilla(codigo, talla, color, fechaRecibido, fechaEntregado, tipoDano, estado, cliente, tipoZapato, pisada, tipoZapatilla);
                }
                double precio = rs.getDouble(15);
                z.setPrecio(precio);
                zapatos.add(z);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return zapatos;
    }
}
