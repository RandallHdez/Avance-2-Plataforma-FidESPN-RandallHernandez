package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class CorresponsalFrame extends JFrame {
    private JComboBox<String> comboPartidos = new JComboBox<>();
    private JTextField txtTipo = new JTextField(10);
    private JTextField txtMinuto = new JTextField(5);
    private JTextField txtDescripcion = new JTextField(20);
    private JButton btnReportar = new JButton("Reportar Evento");

    public CorresponsalFrame() {
        setTitle("Panel Corresponsal");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5,2));
        panel.add(new JLabel("Partido:"));
        panel.add(comboPartidos);
        panel.add(new JLabel("Tipo (Gol, Tarjeta...):"));
        panel.add(txtTipo);
        panel.add(new JLabel("Minuto:"));
        panel.add(txtMinuto);
        panel.add(new JLabel("Descripción:"));
        panel.add(txtDescripcion);
        panel.add(new JLabel(""));
        panel.add(btnReportar);

        add(panel);

        cargarPartidos();

        btnReportar.addActionListener(e -> {
            int idPartido = Integer.parseInt(comboPartidos.getSelectedItem().toString().split("-")[0]);
            Evento evento = new Evento(0, txtTipo.getText(), Integer.parseInt(txtMinuto.getText()), txtDescripcion.getText());
            EventoDAO dao = new EventoDAO();
            dao.insertarEvento(idPartido, evento);
            JOptionPane.showMessageDialog(this, "Evento reportado y guardado en BD");
        });
    }

    private void cargarPartidos() {
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, fecha FROM partidos")) {
            while (rs.next()) {
                comboPartidos.addItem(rs.getInt("id") + "- " + rs.getDate("fecha"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
