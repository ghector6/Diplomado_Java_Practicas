package dia01;

public class Mascota {
    private String nombre;
    private String especie;

    public Mascota() {
        this.nombre = "Sin nombre";
        this.especie = "Desconocida";
    }

    public Mascota(String nombre) {
        this();//Esta linea resuelve la Exception que avienta por Null value
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    @Override
    public String toString() {
        return nombre + " (" + especie + ")";
    }

    public static void main(String[] args) {
        Mascota m1 = new Mascota();
        Mascota m2 = new Mascota("Firulais");
        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m1.getEspecie().length());
        System.out.println(m2.getEspecie().length());
    }
}