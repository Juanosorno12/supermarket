
package modelo.DAO;

import db.ConexionBD;
import modelo.Compra;
import modelo.ItemCompra;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CompraDAOImpl implements CompraDAO {

    @Override
    public int guardarCompra(Compra compra) throws Exception {
        String sqlCompra = "INSERT INTO compra (cliente_id, cajera, total, tiempo_total_ms) VALUES (?, ?, ?, ?)";
        String sqlItem = "INSERT INTO detalle_compra (compra_id, producto_nombre, precio, tiempo_ms) VALUES (?, ?, ?, ?)";

        try (Connection c = ConexionBD.getConnection()) {
            c.setAutoCommit(false);

            int compraId;
            try (PreparedStatement ps = c.prepareStatement(sqlCompra, Statement.RETURN_GENERATED_KEYS)) {
                Integer clienteId = compra.getCliente() != null ? compra.getCliente().getId() : null;
                if (clienteId != null) ps.setInt(1, clienteId);
                else ps.setNull(1, java.sql.Types.INTEGER);
                ps.setString(2, "Cajera-1"); // nombre de la cajera (fija)
                ps.setDouble(3, compra.getTotal());
                ps.setLong(4, compra.getTiempoTotalMs());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) compraId = rs.getInt(1);
                    else throw new RuntimeException("No se generó ID para compra");
                }
            }

            try (PreparedStatement ps2 = c.prepareStatement(sqlItem)) {
                for (ItemCompra it : compra.getItems()) {
                    ps2.setInt(1, compraId);
                    ps2.setString(2, it.getProductoNombre());
                    ps2.setDouble(3, it.getPrecio());
                    ps2.setInt(4, it.getTiempoMs());
                    ps2.addBatch();
                }
                ps2.executeBatch();
            }

            c.commit();
            return compraId;
        }
    }
}