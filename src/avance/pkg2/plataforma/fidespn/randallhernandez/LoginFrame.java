package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;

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
            String correo = txtCorreo.getText();
            String pass = new String(txtPassword.getPassword());
            String rol = (String) comboRol.getSelectedItem();

            if(!correo.isEmpty() && !pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Login exitoso como " + rol);
                abrirPanel(rol);
            } else {
                JOptionPane.showMessageDialog(this, "Debe ingresar correo y contraseña");
            }
        });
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