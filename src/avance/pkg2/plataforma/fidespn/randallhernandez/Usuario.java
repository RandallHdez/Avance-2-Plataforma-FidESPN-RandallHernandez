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

    // Getters y setters
    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public abstract void mostrarMenu();
}
