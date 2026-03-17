package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;

public class FanaticoFrame extends JFrame {

    public FanaticoFrame() {
        setTitle("Panel Fanático");
        setSize(400,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea(
            "Opciones:\n" +
            "- Seleccionar equipos favoritos\n" +
            "- Ver minuto a minuto\n" +
            "- Participar en chat"
        );
        area.setEditable(false);
        add(area);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FanaticoFrame().setVisible(true));
    }
}