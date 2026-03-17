package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.io.*;
import java.net.*;

public class Cliente {
    private static final String HOST = "localhost";
    private static final int PUERTO = 12345;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("Conectado al servidor FidESPN");
            System.out.println(in.readLine()); // Mensaje de bienvenida

            String mensaje;
            while (true) {
                System.out.print("Escribe mensaje: ");
                mensaje = teclado.readLine();
                if (mensaje.equalsIgnoreCase("salir")) {
                    break;
                }
                out.println(mensaje);
                System.out.println("Respuesta servidor: " + in.readLine());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}