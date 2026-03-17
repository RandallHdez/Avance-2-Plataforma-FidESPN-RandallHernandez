package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.ArrayList;

public class Corresponsal extends Usuario {
    private ArrayList<Partido> partidosAsignados = new ArrayList<>();

    public Corresponsal(int id, String nombre, String correo, String password) {
        super(id, nombre, correo, password, "Corresponsal");
    }

    public void reportarEvento(Partido p, Evento e) {
        p.agregarEvento(e);
        System.out.println("Evento reportado: " + e.getDescripcion());
    }

    public void asignarPartido(Partido p) {
        partidosAsignados.add(p);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menú Corresponsal: Reportar eventos...");
    }
}