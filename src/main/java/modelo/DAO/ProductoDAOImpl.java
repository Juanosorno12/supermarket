
package modelo.DAO;


import db.ConexionBD;
import modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ProductoDAOImpl implements ProductoDAO {

    @Override
    public List<Producto> obtenerTodos() throws Exception {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, precio, tiempo_ms FROM producto";
        try (Connection c = ConexionBD.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Producto(rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("tiempo_ms")));
            }
        }
        return lista;
    }

    @Override
    public Producto buscarPorId(int id) throws Exception {
        String sql = "SELECT id, nombre, precio, tiempo_ms FROM producto WHERE id = ?";
        try (Connection c = ConexionBD.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Producto(rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("tiempo_ms"));
                }
            }
        }
        return null;
    }

    @Override
    public int insertar(Producto p) throws Exception {
        String sql = "INSERT INTO producto (nombre, precio, tiempo_ms) VALUES (?, ?, ?)";
        try (Connection c = ConexionBD.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getTiempoMs());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return 0;
    }
}