package avance.pkg2.plataforma.fidespn.randallhernandez;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.sql.*;

public class FanaticoFrame extends JFrame {
    private JComboBox<String> comboFavoritos = new JComboBox<>();
    private JTextArea areaChat = new JTextArea(10,30);
    private JTextField txtMensaje = new JTextField(20);
    private JButton btnEnviar = new JButton("Enviar");

    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public FanaticoFrame() {
        setTitle("Panel Fanático");
        setSize(500,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(comboFavoritos, BorderLayout.NORTH);
        panel.add(new JScrollPane(areaChat), BorderLayout.CENTER);

        JPanel abajo = new JPanel();
        abajo.add(txtMensaje);
        abajo.add(btnEnviar);
        panel.add(abajo, BorderLayout.SOUTH);

        add(panel);

        cargarFavoritos();
        conectarServidor();

        btnEnviar.addActionListener(e -> {
            String mensaje = txtMensaje.getText();
            out.println(mensaje);
            MensajeDAO dao = new MensajeDAO();
            dao.insertarMensaje(1, 3, mensaje); // ejemplo: partido 1, fanático 3
            txtMensaje.setText("");
        });

        new Thread(() -> {
            try {
                String linea;
                while ((linea = in.readLine()) != null) {
                    areaChat.append(linea + "\n");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void cargarFavoritos() {
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT e.nombre FROM favoritos f JOIN equipos e ON f.idEquipo=e.id WHERE f.idFanatico=3")) {
            while (rs.next()) {
                comboFavoritos.addItem(rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void conectarServidor() {
        try {
            socket = new Socket("localhost", 12345);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
