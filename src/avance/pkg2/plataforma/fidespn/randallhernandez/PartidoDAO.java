package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.sql.*;
import java.util.ArrayList;

public class PartidoDAO {

    public void insertarPartido(Partido p) {
        String sql = "INSERT INTO partidos (fecha, hora, equipoLocal, equipoVisitante, corresponsalId) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(p.getFecha().getTime()));
            stmt.setTime(2, java.sql.Time.valueOf("15:00:00")); // ejemplo fijo
            stmt.setInt(3, p.getEquipoLocal().getIdEquipo());
            stmt.setInt(4, p.getEquipoVisitante().getIdEquipo());
            stmt.setInt(5, p.getCorresponsal().getIdUsuario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<String> obtenerPartidos() {
        ArrayList<String> lista = new ArrayList<>();
        String sql = "SELECT id, fecha FROM partidos";
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(rs.getInt("id") + " - " + rs.getDate("fecha"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
