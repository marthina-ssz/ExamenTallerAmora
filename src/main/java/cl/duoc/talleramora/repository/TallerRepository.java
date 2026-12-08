package cl.duoc.talleramora.repository;

import cl.duoc.talleramora.model.Tacon;
import cl.duoc.talleramora.model.Zapatilla;
import cl.duoc.talleramora.model.Zapato;
import cl.duoc.talleramora.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TallerRepository {

    private Connection coneLocal;

    public TallerRepository() {
    }

    public boolean agregarZapato(Zapato z) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sqlCliente = "INSERT IGNORE INTO cliente (rut_cliente, p_nombre, p_apellido, s_apellido, telefono)" +
                                "VALUES (?,?,?,?,?)";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1, z.getCliente().getRutCliente());
            psCliente.setString(2, z.getCliente().getNombre());
            psCliente.setString(3, z.getCliente().getpApellido());
            psCliente.setString(4, z.getCliente().getsApellido());
            psCliente.setInt(5, z.getCliente().getTelefono());

            psCliente.executeUpdate();

            String sql = "INSERT INTO zapato (talla, color, fecha_entrada, fecha_salida, tipo_dano, estado, tipo_zapato," +
                        "cm_altura, tiene_plataforma, es_abierto, tipo_zapatilla, pisada, rut_cliente)" +
                        "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, z.getTalla());
            ps.setString(2, z.getColor());
            ps.setDate(3, z.getFechaRecibido());
            ps.setDate(4, z.getFechaSalida());
            ps.setString(5, z.getTipoDano());
            ps.setString(6, z.getEstado());
            ps.setString(7, z.getTipoZapato());
            if(z instanceof Zapatilla){
                Zapatilla za = (Zapatilla)z;
                ps.setString(8, za.getTipoZapatilla());
                ps.setString(9, za.getTipoPisada());
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.BOOLEAN);
                ps.setNull(12, Types.BOOLEAN);
            } else if (z instanceof Tacon) {
                Tacon t = (Tacon) z;
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, t.getCmAltura());
                ps.setBoolean(11, t.isPlataforma());
                ps.setBoolean(12, t.isAbierto());
            }

            ps.setString(13, z.getCliente().getRutCliente());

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
            String sqlCliente = "UPDATE cliente SET p_nombre=?, p_apellido=?, s_apellido=?, telefono=?" +
                                "WHERE rut_cliente=?";
            PreparedStatement psCliente = coneLocal.prepareStatement(sqlCliente);
            psCliente.setString(1, z.getCliente().getNombre());
            psCliente.setString(2, z.getCliente().getpApellido());
            psCliente.setString(3, z.getCliente().getsApellido());
            psCliente.setInt(4, z.getCliente().getTelefono());
            psCliente.setString(5, z.getCliente().getRutCliente());
            psCliente.executeUpdate();

            psCliente.executeUpdate();

            String sql = "UPDATE zapato SET talla=?, color=?, fecha_entrada=?, fecha_salida=?, tipo_dano=?,estado=?, tipo_zapato=?," +
                        "cm_altura=?, tiene_plataforma=?, es_abierto=?, tipo_zapatilla=?, pisada=?, rut_cliente=?" +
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
                Zapatilla za = (Zapatilla)z;
                ps.setString(8, za.getTipoZapatilla());
                ps.setString(9, za.getTipoPisada());
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.BOOLEAN);
                ps.setNull(12, Types.BOOLEAN);
            } else if (z instanceof Tacon) {
                Tacon t = (Tacon) z;
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setInt(10, t.getCmAltura());
                ps.setBoolean(11, t.isPlataforma());
                ps.setBoolean(12, t.isAbierto());
            }

            ps.setString(13, z.getCliente().getRutCliente());
            ps.setInt(14, z.getCodigo());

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

    public ArrayList<Zapato> obtenerZapatos() throws SQLException {
        ArrayList<Zapato> zapatos = new ArrayList<>();
        try{
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM zapato";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next() ){
                Zapato z;
                int codigo = rs.getInt(1);
                int talla = rs.getInt(2);
                String color = rs.getString(3);
                LocalDate fechaRecibido = rs.getDate(4).toLocalDate();
                LocalDate fechaEntregado = rs.getDate(5).toLocalDate();
                String tipoDano = rs.getString(6);
                String estado = rs.getString(7);

                String tipoZapato = rs.getString(8);
                if(tipoZapato.equals("Zapatilla")){
                    String tipoZapatilla = rs.getString(9);
                    String pisada = rs.getString(10);

                    z = new Zapatilla(codigo,talla, color, fechaRecibido,fechaEntregado, tipoDano, estado, cliente, tipoZapato, pisada, tipoZapatilla);
                }else {
                    int cmAltura = rs.getInt(11);
                    boolean tienePlataforma = rs.getBoolean(12);
                    boolean esAbierto = rs.getBoolean(13);

                    z = new Tacon(codigo,talla,color, fechaRecibido, fechaEntregado, tipoDano, estado, cliente, tipoZapato, cmAltura, tienePlataforma, esAbierto);
                }
                zapatos.add(z);
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return zapatos;
    }

    public Zapato obtenerZapato(int codigo) throws SQLException{
        Zapato z = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM zapato WHERE codigo=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, codigo);
            ResultSet rs =ps.executeQuery();
            while( rs.next()) {
                int codigo = rs.getInt(1);
                int talla = rs.getInt(2);
                String color = rs.getString(3);
                LocalDate fechaRecibido = rs.getDate(4).toLocalDate();
                LocalDate fechaEntregado = rs.getDate(5).toLocalDate();
                String tipoDano = rs.getString(6);
                String estado = rs.getString(7);

                String tipoZapato = rs.getString(8);
                if(tipoZapato.equals("Zapatilla")){
                    String tipoZapatilla = rs.getString(9);
                    String pisada = rs.getString(10);

                    z = new Zapatilla(codigo,talla, color, fechaRecibido,fechaEntregado, tipoDano, estado, cliente, tipoZapato, pisada, tipoZapatilla);
                }else {
                    int cmAltura = rs.getInt(11);
                    boolean tienePlataforma = rs.getBoolean(12);
                    boolean esAbierto = rs.getBoolean(13);

                    z = new Tacon(codigo,talla,color, fechaRecibido, fechaEntregado, tipoDano, estado, cliente, tipoZapato, cmAltura, tienePlataforma, esAbierto);
                }
            }

        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }return z;
    }
}
