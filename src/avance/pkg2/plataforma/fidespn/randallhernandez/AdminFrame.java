package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class AdminFrame extends JFrame {
    private JTextField txtFecha = new JTextField(10);
    private JTextField txtHora = new JTextField(5);
    private JTextField txtLocal = new JTextField(15);
    private JTextField txtVisitante = new JTextField(15);
    private JTextField txtCorresponsalId = new JTextField(5);
    private JButton btnCrear = new JButton("Crear Partido");

    public AdminFrame() {
        setTitle("Panel Administrador");
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6,2));
        panel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panel.add(txtFecha);
        panel.add(new JLabel("Hora (HH:MM:SS):"));
        panel.add(txtHora);
        panel.add(new JLabel("Equipo Local ID:"));
        panel.add(txtLocal);
        panel.add(new JLabel("Equipo Visitante ID:"));
        panel.add(txtVisitante);
        panel.add(new JLabel("Corresponsal ID:"));
        panel.add(txtCorresponsalId);
        panel.add(new JLabel(""));
        panel.add(btnCrear);

        add(panel);

        btnCrear.addActionListener(e -> {
            Partido partido = new Partido(
                0,
                java.sql.Date.valueOf(txtFecha.getText()),
                new Equipo(Integer.parseInt(txtLocal.getText()), "Local"),
                new Equipo(Integer.parseInt(txtVisitante.getText()), "Visitante"),
                new Corresponsal(Integer.parseInt(txtCorresponsalId.getText()), "","","")
            );
            PartidoDAO dao = new PartidoDAO();
            dao.insertarPartido(partido);
            JOptionPane.showMessageDialog(this, "Partido creado en BD");
        });
    }
}
