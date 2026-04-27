package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField txtCorreo = new JTextField(20);
    private JPasswordField txtPassword = new JPasswordField(20);
    private JComboBox<String> comboRol = new JComboBox<>(new String[]{"Administrador", "Corresponsal", "Fanatico"});
    private JButton btnLogin = new JButton("Login");

    public LoginFrame() {
        setTitle("Plataforma FidESPN - Login");
        setSize(350,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Correo:"));
        panel.add(txtCorreo);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtPassword);
        panel.add(new JLabel("Rol:"));
        panel.add(comboRol);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(e -> {
            String correo = txtCorreo.getText().trim();
            String pass = new String(txtPassword.getPassword()).trim();
            String rolSeleccionado = (String) comboRol.getSelectedItem();

            String rolBD = validarLogin(correo, pass, rolSeleccionado);
            if(rolBD != null) {
                JOptionPane.showMessageDialog(this, "Login exitoso como " + rolBD);
                abrirPanel(rolBD);
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
            }
        });
    }

    // Ahora devuelve el rol encontrado en BD, o null si no coincide
    private String validarLogin(String correo, String pass, String rol) {
        String sql = "SELECT rol FROM usuarios WHERE correo=? AND password=? AND rol=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, correo);
            stmt.setString(2, pass);
            stmt.setString(3, rol);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("rol"); // devuelve el rol exacto de BD
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private void abrirPanel(String rol) {
        switch(rol) {
            case "Administrador":
                new AdminFrame().setVisible(true);
                break;
            case "Corresponsal":
                new CorresponsalFrame().setVisible(true);
                break;
            case "Fanatico":
                new FanaticoFrame().setVisible(true);
                break;
        }
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
