package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.ArrayList;

public class Administrador extends Usuario {
    private ArrayList<Partido> listaPartidos = new ArrayList<>();

    public Administrador(int id, String nombre, String correo, String password) {
        super(id, nombre, correo, password, "Administrador");
    }

    public void crearPartido(Partido p) {
        listaPartidos.add(p);
        System.out.println("Partido creado: " + p);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú Administrador: Crear partidos, asignar corresponsales...");
    }
}