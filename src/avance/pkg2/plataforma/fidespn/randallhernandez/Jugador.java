package avance.pkg2.plataforma.fidespn.randallhernandez;

public class Jugador {
    private int idJugador;
    private String nombre;
    private String posicion;

    public Jugador(int id, String nombre, String posicion) {
        this.idJugador = id;
        this.nombre = nombre;
        this.posicion = posicion;
    }

    public void mostrarDatos() {
        System.out.println(nombre + " - " + posicion);
    }
}