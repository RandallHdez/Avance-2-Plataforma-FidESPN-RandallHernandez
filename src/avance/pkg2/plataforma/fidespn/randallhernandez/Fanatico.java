package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.ArrayList;

public class Fanatico extends Usuario {
    private ArrayList<Equipo> equiposFavoritos = new ArrayList<>();

    public Fanatico(int id, String nombre, String correo, String password) {
        super(id, nombre, correo, password, "Fanatico");
    }

    public void agregarEquipoFavorito(Equipo e) {
        equiposFavoritos.add(e);
    }

    public void participarChat(Partido p, Mensaje m) {
        p.getChat().agregarMensaje(m);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú Fanático: Ver partidos favoritos, participar en chat...");
    }
}