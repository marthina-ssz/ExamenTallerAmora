package cl.duoc.talleramora.repository;

import cl.duoc.talleramora.model.Tacon;
import cl.duoc.talleramora.model.Zapatilla;
import cl.duoc.talleramora.model.Zapato;
import cl.duoc.talleramora.utils.Conexion;

import java.sql.*;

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

    public boolean eliminarZapato(Zapato) throws SQLException{

    }
}
