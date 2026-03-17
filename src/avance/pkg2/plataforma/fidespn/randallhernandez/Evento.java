package avance.pkg2.plataforma.fidespn.randallhernandez;

import java.util.Date;

public class Evento {
    private int idEvento;
    private String tipo;
    private int minuto;
    private String descripcion;
    private Date fechaHora;

    public Evento(int id, String tipo, int minuto, String descripcion) {
        this.idEvento = id;
        this.tipo = tipo;
        this.minuto = minuto;
        this.descripcion = descripcion;
        this.fechaHora = new Date();
    }

    public void mostrarEvento() {
        System.out.println("[" + minuto + "'] " + tipo + ": " + descripcion);
    }

    public String getDescripcion() {
        return descripcion;
    }
}