package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;

public class CorresponsalFrame extends JFrame {

    public CorresponsalFrame() {
        setTitle("Panel Corresponsal");
        setSize(400,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea(
            "Opciones:\n" +
            "- Visualizar partidos asignados\n" +
            "- Reportar eventos"
        );
        area.setEditable(false);
        add(area);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CorresponsalFrame().setVisible(true));
    }
}