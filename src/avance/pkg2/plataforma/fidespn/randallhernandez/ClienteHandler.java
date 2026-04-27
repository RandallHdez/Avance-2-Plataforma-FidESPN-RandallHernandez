package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.io.*;
import java.net.*;
import java.util.*;

public class ClienteHandler implements Runnable {
    private Socket cliente;
    private static List<PrintWriter> clientes = Collections.synchronizedList(new ArrayList<>());

    public ClienteHandler(Socket cliente) {
        this.cliente = cliente;
    }

    @Override
    public void run() {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
             PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {

            clientes.add(out);
            out.println("Bienvenido al servidor FidESPN!");

            String mensaje;
            while ((mensaje = in.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);
                broadcast("Servidor recibió: " + mensaje);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void broadcast(String mensaje) {
        synchronized (clientes) {
            for (PrintWriter pw : clientes) {
                pw.println(mensaje);
            }
        }
    }
}
