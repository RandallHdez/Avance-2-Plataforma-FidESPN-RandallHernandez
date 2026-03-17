package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.io.Serializable;
import java.util.Date;

public class Mensaje implements Serializable {
    private int idMensaje;
    private Fanatico autor;
    private String contenido;
    private Date fechaHora;

    public Mensaje(int id, Fanatico autor, String contenido) {
        this.idMensaje = id;
        this.autor = autor;
        this.contenido = contenido;
        this.fechaHora = new Date();
    }

    public void mostrarMensaje() {
        System.out.println("[" + fechaHora + "] " + autor.getNombre() + ": " + contenido);
    }
}