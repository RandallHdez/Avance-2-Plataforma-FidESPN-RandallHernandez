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

    // Getters y setters
    public int getIdJugador() { return idJugador; }
    public void setIdJugador(int idJugador) { this.idJugador = idJugador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }
}
