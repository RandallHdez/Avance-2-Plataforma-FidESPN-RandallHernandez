package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.sql.*;

public class MensajeDAO {

    public void insertarMensaje(int idPartido, int idFanatico, String contenido) {
        String sql = "INSERT INTO mensajes (idPartido, idFanatico, contenido) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPartido);
            stmt.setInt(2, idFanatico);
            stmt.setString(3, contenido);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
