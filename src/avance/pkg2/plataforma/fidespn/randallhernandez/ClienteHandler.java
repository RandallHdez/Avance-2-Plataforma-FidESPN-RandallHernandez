package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.io.*;
import java.net.*;

public class ClienteHandler implements Runnable {
    private Socket cliente;

    public ClienteHandler(Socket cliente) {
        this.cliente = cliente;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {

            out.println("Bienvenido al servidor FidESPN!");
            String mensaje;
            while ((mensaje = in.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);
                out.println("Servidor recibió: " + mensaje);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}