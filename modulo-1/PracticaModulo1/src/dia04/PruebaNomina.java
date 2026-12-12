package dia04;

public class PruebaNomina {
    public static void main(String[] args) {
        Empleado[] personas = new Empleado[4];
        Empleado ana = new Empleado("Ana",15_000);
        Empleado luis = new Gerente("Luis", 25_000, 5000);
        Empleado sofia = new Becario("Sofia");
        Empleado marta = new Gerente("Marta", 20_000, 3000);
        personas[0] = ana;
        personas[1] = luis;
        personas[2] = sofia;
        personas[3] = marta;
        for(int i = 0; i < personas.length; i++){
            System.out.println(personas[i].getNombre() + ": " +personas[i].calcularSueldo() );
        }
        System.out.println("Nómina total: " + calcularNomina(personas));
    }

    public static double calcularNomina(Empleado[] plantilla){
        double total = 0;
        for(Empleado p :  plantilla){
            total += p.calcularSueldo();
        }
        return total;

    }


}
