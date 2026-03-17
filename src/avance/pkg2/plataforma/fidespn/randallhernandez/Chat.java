package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.io.Serializable;
import java.util.ArrayList;

public class Chat implements Serializable {
    private ArrayList<Mensaje> mensajes = new ArrayList<>();

    public void agregarMensaje(Mensaje m) {
        mensajes.add(m);
    }

    public void mostrarMensajes() {
        for (Mensaje m : mensajes) {
            m.mostrarMensaje();
        }
    }
}
