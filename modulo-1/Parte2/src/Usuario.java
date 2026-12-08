import java.util.Objects;

// Clase padre abstracta: no se puede instanciar, pero sí puede tener subclases.
// Al implementar ICrud, delega a sus subclases concretas la implementación de los métodos de la interfaz.
public abstract class Usuario implements ICrud {
    // Atributos privados: encapsulamiento.

    private String nombre;
    private String contrasena;
    private String correo;
    private int tipoUsuario;
    private double edad;
    private String nombreCompleto;
    private boolean activo;

    // Constructores: se llaman igual que la clase y no tienen tipo de retorno.
    // Se ejecutan cuando una subclase invoca super(), por ejemplo con new Cliente().
    public Usuario(){
        this.nombre = "";
        this.contrasena = "";
        this.correo = "";
        this.tipoUsuario = 0;
        this.edad = 0;
        this.nombreCompleto = "";
        this.activo = false;

    }

    // Sobrecarga de constructores: this() reutiliza el constructor sin parámetros
    // para que ningún atributo quede en null.
    public Usuario(String user) {
        this();
        this.setNombre(user);
        this.setContrasena("12345");
        this.setCorreo("gmail.com");
    }




    // Getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(int tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public double getEdad() {
        return edad;
    }

    // Setter con validación: lanza una excepción no comprobada si la edad es inválida.
    public void setEdad(double edad) {
        if(edad>=18){
            this.edad = edad;
        }
        else{
            IllegalArgumentException newException = new IllegalArgumentException("Solo mayores ");
            throw  newException;
        }
    }

    // Método final: las subclases no pueden sobrescribirlo.
    public final String getNombreCompleto() {
        return nombreCompleto.toUpperCase();
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }


    // Método abstracto: no tiene cuerpo y cada subclase concreta debe implementarlo.
    public abstract boolean altaEnBDD();

    // Sobrescribe el método heredado de Object.
    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + getNombre() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", tipoUsuario=" + getTipoUsuario() +
                ", edad=" + getEdad() +
                ", activo=" + isActivo() +
                '}';
    }

    // Sobrescribe equals(): dos usuarios son iguales si tienen la misma clase, edad, correo y nombre completo.
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Double.compare(getEdad(), usuario.getEdad()) == 0 && Objects.equals(getCorreo(), usuario.getCorreo()) && Objects.equals(getNombreCompleto(), usuario.getNombreCompleto());
    }

    // Se sobrescribe junto con equals() usando los mismos atributos.
    @Override
    public int hashCode() {
        return Objects.hash(getCorreo(), getEdad(), getNombreCompleto());
    }
}

