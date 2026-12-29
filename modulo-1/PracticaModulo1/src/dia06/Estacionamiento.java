package dia06;

public class Estacionamiento {
    public static void main(String[] args) {
        Vehiculo v1 = new Auto("ABC-123");
        Vehiculo v2 = new Motocicleta("XYZ-99");
        Vehiculo[] vehiculos = new Vehiculo[]{v1, v2};
        for (Vehiculo v : vehiculos){
            System.out.println(v);
            System.out.println(v.getPlaca() + " por 4 horas: $" +v.calcularTotal(4));
        }
        try{
            System.out.println(v1.calcularTotal(0));
        }catch(IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
    }
}
