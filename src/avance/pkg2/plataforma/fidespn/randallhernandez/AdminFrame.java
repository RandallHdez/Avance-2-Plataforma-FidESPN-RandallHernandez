package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("Panel Administrador");
        setSize(400,250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea(
            "Opciones:\n" +
            "- Crear partido\n" +
            "- Asignar corresponsal\n" +
            "- Definir alineaciones"
        );
        area.setEditable(false);
        add(area);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminFrame().setVisible(true));
    }
}