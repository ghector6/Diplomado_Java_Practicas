// Subclase de Usuario: extends hereda sus atributos y métodos.
public class Cliente extends Usuario {
    private int plan;
    private double saldo;

    // Constructor sin parámetros: invoca implícitamente a super().
    public Cliente() {
        this.setNombre("Perro");
        this.plan = 0;
        this.saldo = 0;
    }

    // Constructor sobrecargado: super(nombre) llama al constructor de la clase padre.
    public Cliente(String nombre, int plan, double saldo) {
        super(nombre);
        this.plan = plan;
        this.saldo = saldo;
    }

    public int getPlan() {
        return plan;
    }

    public void setPlan(int plan) {
        this.plan = plan;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Implementa el método abstracto heredado de Usuario.
    @Override
    public boolean altaEnBDD() {
        // Simula el registro del cliente en la base de datos.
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
        System.out.println("Leyendo los datos del cliente");
    }

    // Sobrescribe toString() y reutiliza la versión del padre con super.
    @Override
    public String toString() {
        return "Cliente{" +
                "plan=" + plan +
                ", saldo=" + saldo +
                '}' + super.toString();
    }
}
