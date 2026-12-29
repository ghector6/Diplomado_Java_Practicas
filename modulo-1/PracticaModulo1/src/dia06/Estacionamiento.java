package dia06;

public class Estacionamiento {
    public static void main(String[] args) {
        Vehiculo v1 = new Auto("ABC-123");
        Vehiculo v2 = new Motocicleta("XYZ");
        Vehiculo[] vehiculos = new Vehiculo[]{v1, v2};
        for (Vehiculo v : vehiculos){
            System.out.println(v);
            System.out.println(v.getPlaca() + " por 4 horas: " + v1.calcularTotal(4));

        }
    }
}
