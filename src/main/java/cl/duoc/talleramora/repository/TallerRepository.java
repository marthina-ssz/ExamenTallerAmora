package cl.duoc.talleramora.repository;

import cl.duoc.talleramora.model.Zapato;
import cl.duoc.talleramora.utils.Conexion;

import java.sql.*;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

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

            String sql = "INSERT INTO zapato (codigo, talla, color, fecha_entrada, fecha_salida, tipo_dano, estado, tipo_zapato," +
                        "cm_altura, tiene_plataforma)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);

        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }return resp;

    }

    public boolean eliminarZapato(Zapato) throws SQLException
}
