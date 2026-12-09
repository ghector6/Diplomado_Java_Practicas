package dia03;

public class PruebaEmpleados {
    public static void main(String[] args) {
        Empleado empleado1 = new Empleado("Ana", 15000);
        System.out.println(empleado1);
        Gerente gerente = new Gerente("Luis",30000, 5000);
        System.out.println(gerente);
        Becario becario = new Becario("Sofia");
        System.out.println(becario);
        System.out.println("Ana con 2 horas extra: " + empleado1.calcularSueldo(2));
        System.out.println("Luis con 2 horas extra: " + gerente.calcularSueldo(2));
        System.out.println("Sofia con 2 horas extra: " + becario.calcularSueldo(2));



        /*
        Empleado{nombre='Ana', sueldo=15000.0}
        Empleado{nombre='Luis', sueldo=30000.0} Gerente{bono=5000.0}
        Empleado{nombre='Sofía', sueldo=6000.0}
        Ana con 2 horas extra: 15300.0
        Luis con 2 horas extra: 30300.0
        Sofía con 2 horas extra: 6000.0*/
    }
}
