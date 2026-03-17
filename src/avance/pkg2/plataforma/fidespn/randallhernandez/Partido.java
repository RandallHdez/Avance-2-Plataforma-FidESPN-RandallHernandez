package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.ArrayList;
import java.util.Date;

public class Partido {
    private int idPartido;
    private Date fecha;
    private Equipo equipoLocal;
    private Equipo equipoVisitante;
    private Corresponsal corresponsal;
    private ArrayList<Evento> eventos = new ArrayList<>();
    private Chat chat = new Chat();

    public Partido(int id, Date fecha, Equipo local, Equipo visitante, Corresponsal c) {
        this.idPartido = id;
        this.fecha = fecha;
        this.equipoLocal = local;
        this.equipoVisitante = visitante;
        this.corresponsal = c;
    }

    public void agregarEvento(Evento e) {
        eventos.add(e);
    }

    public void mostrarMinutoAMinuto() {
        for (Evento e : eventos) {
            e.mostrarEvento();
        }
    }

    public Chat getChat() {
        return chat;
    }

    @Override
    public String toString() {
        return equipoLocal.getNombre() + " vs " + equipoVisitante.getNombre() + " (" + fecha + ")";
    }
}
