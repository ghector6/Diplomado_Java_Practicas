package dia08;


public class Calculadora {
    public static int dividir(int dividendo, int divisor)  {
        return dividendo/divisor;
    }

    public static int elementoEn(int[] lista, int indice){
        return lista[indice];
    }

    public static void validarEdad(int edad){
        if(edad < 0){
            throw new IllegalArgumentException("La edad no puede ser negativa: " + edad);
        }
        System.out.println("La edad es valida: " + edad);

    }
}
