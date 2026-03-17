package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.Date;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Lógica en consola
        Administrador admin = new Administrador(1, "Mario", "admin@fidespn.com", "1234");
        Corresponsal corresponsal = new Corresponsal(2, "Carlos", "corresponsal@fidespn.com", "abcd");
        Fanatico fan = new Fanatico(3, "Randall", "fan@fidespn.com", "pass");

        Equipo local = new Equipo(1, "Costa Rica");
        local.agregarJugador(new Jugador(1, "Keylor Navas", "Portero"));
        local.agregarJugador(new Jugador(2, "Joel Campbell", "Delantero"));

        Equipo visitante = new Equipo(2, "Alemania");
        visitante.agregarJugador(new Jugador(3, "Manuel Neuer", "Portero"));
        visitante.agregarJugador(new Jugador(4, "Thomas Müller", "Delantero"));

        Partido partido = new Partido(1, new Date(), local, visitante, corresponsal);
        admin.crearPartido(partido);
        corresponsal.asignarPartido(partido);

        Evento gol = new Evento(1, "Gol", 15, "Gol de Joel Campbell");
        corresponsal.reportarEvento(partido, gol);

        Mensaje mensaje = new Mensaje(1, fan, "¡Qué golazo!");
        fan.participarChat(partido, mensaje);

        System.out.println("\n--- Minuto a Minuto ---");
        partido.mostrarMinutoAMinuto();

        System.out.println("\n--- Chat del Partido ---");
        partido.getChat().mostrarMensajes();

        // Abrir GUI
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}