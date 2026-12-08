// Clase final: ninguna otra clase puede heredar de Conductor.
public final class Conductor extends Usuario {
    private String licencia;

    // Constructor sin parámetros: llama explícitamente al constructor del padre.
    public Conductor() {
        super();
        this.licencia = "";
    }

    // Constructor sobrecargado: super(nombre) inicializa la parte heredada de Usuario.
    public Conductor(String nombre, String licencia) {
        super(nombre);
        this.licencia = licencia;
    }

    public String getLicencia() {
        return licencia;
    }


    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    // Sobrescritura: un conductor debe tener al menos 25 años.
    @Override
    public void setEdad(double edad){
        if(edad>=25){
            super.setEdad(edad);
        }
        else{
            super.setEdad(25);
        }
    }
    // Implementa el método abstracto heredado de Usuario.
    @Override
    public boolean altaEnBDD(){
        return true;
    }

    // Implementa los métodos definidos en la interfaz ICrud.
    @Override
    public boolean create(){
        return this.altaEnBDD();
    }


    @Override
    public boolean update(){
        return true;
    }

    @Override
    public boolean delete(){
        return true;
    }

    @Override
    public void  read(){
        System.out.println("Leyendo los datos del conductor");
    }

    // Sobrescribe toString() y reutiliza la versión del padre con super.
    @Override
    public String toString() {
        return super.toString()+ " Conductor{" +
                "licencia='" + licencia + '\'' +
                '}';
    }
}
