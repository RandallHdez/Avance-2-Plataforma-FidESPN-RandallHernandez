package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.ArrayList;

public class Equipo {
    private int idEquipo;
    private String nombre;
    private ArrayList<Jugador> jugadores = new ArrayList<>();

    public Equipo(int id, String nombre) {
        this.idEquipo = id;
        this.nombre = nombre;
    }

    public void agregarJugador(Jugador j) {
        jugadores.add(j);
    }

    public void mostrarAlineacion() {
        System.out.println("Alineación de " + nombre + ":");
        for (Jugador j : jugadores) {
            j.mostrarDatos();
        }
    }

    // Getters y setters
    public int getIdEquipo() { return idEquipo; }
    public void setIdEquipo(int idEquipo) { this.idEquipo = idEquipo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public ArrayList<Jugador> getJugadores() { return jugadores; }
}
