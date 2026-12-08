package dia02;

import java.sql.SQLOutput;

public class PruebaProducto {
    public static void main(String[]args){

        Producto p1 = new Producto("A-01", "Cuaderno", 35.5, 10);
        Producto p2 = new Producto("A-01", "Cuaderno rayado", 40, 5);
        System.out.println("p1 = " + p1);
        System.out.println("p1 == p2: " + (p1 == p2));
        System.out.println("p1.equals(p2): " + p1.equals(p2));
        p1.vender(3);
        System.out.println("Existencias despues de vender" + p1.getExistencias());
        try{
            p1.setPrecio(-5);
        }catch(IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }
        try{
            Producto p3 = new Producto("A-01", "Cuaderno", 0, 2);
        }catch(IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }
        try{
            p1.vender(50);
        }catch(IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }
        try{
            p1.vender(0);
        }catch(IllegalArgumentException e){
            System.out.println("Error: " +e.getMessage());
        }

        System.out.println("Precio final de p1: " + p1.getPrecio());




    }
}
