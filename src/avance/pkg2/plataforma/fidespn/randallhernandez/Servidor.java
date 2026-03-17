package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class Servidor {
    private static final int PUERTO = 12345;
    private static ExecutorService pool = Executors.newFixedThreadPool(10);

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("Servidor iniciado en puerto " + PUERTO);
            while (true) {
                Socket cliente = serverSocket.accept();
                pool.execute(new ClienteHandler(cliente));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}