package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.sql.*;

public class EventoDAO {

    public void insertarEvento(int idPartido, Evento e) {
        String sql = "INSERT INTO eventos (idPartido, tipo, minuto, descripcion) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPartido);
            stmt.setString(2, e.getTipo());
            stmt.setInt(3, e.getMinuto());
            stmt.setString(4, e.getDescripcion());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
