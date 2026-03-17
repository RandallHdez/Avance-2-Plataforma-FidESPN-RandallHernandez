package avance.pkg2.plataforma.fidespn.randallhernandez;

public abstract class Usuario {
    protected int idUsuario;
    protected String nombre;
    protected String correo;
    protected String password;
    protected String tipoUsuario;

    public Usuario(int id, String nombre, String correo, String password, String tipo) {
        this.idUsuario = id;
        this.nombre = nombre;
        this.correo = correo;
        this.password = password;
        this.tipoUsuario = tipo;
    }

    public boolean login(String correo, String password) {
        return this.correo.equals(correo) && this.password.equals(password);
    }

    public void logout() {
        System.out.println(nombre + " ha cerrado sesión.");
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void mostrarMenu();
}