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

    // Getters y setters
    public int getIdEvento() { return idEvento; }
    public void setIdEvento(int idEvento) { this.idEvento = idEvento; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getMinuto() { return minuto; }
    public void setMinuto(int minuto) { this.minuto = minuto; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Date getFechaHora() { return fechaHora; }
    public void setFechaHora(Date fechaHora) { this.fechaHora = fechaHora; }
}
