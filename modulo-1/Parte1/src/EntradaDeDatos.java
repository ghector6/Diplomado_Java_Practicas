import java.util.Scanner; // Scanner pertenece al paquete java.util y debe importarse.
public class EntradaDeDatos {
    public static void main(String[] args) {
        System.out.println("Entrada de Datos con scanner");
        // Se crea un solo Scanner sobre System.in (la entrada estándar del teclado).
        Scanner tecladoEntrada = new Scanner(System.in);

        String nombre = "desconocido";
        System.out.println("¿Cual es tu nombre?");
        nombre = tecladoEntrada.nextLine(); // Lee la línea completa como String
        System.out.println("Hola " + nombre);
        int edad = 0;
        System.out.println("Cuantos años tienes");
        edad = tecladoEntrada.nextInt(); // Lee el siguiente valor como int
        System.out.println("Veo que tu edad es: " + edad + " años");
        double calificacion = 0;
        System.out.println("Que calificacion tienes?");
        calificacion = tecladoEntrada.nextDouble();

        System.out.println("Como obtuviste " + calificacion + " entonces estas");
        // Operador ternario: en una escala de 0 a 10 se aprueba con 6.
        String resultado = calificacion >= 6 ?  "Aprobado" : "Reprobado";
        System.out.println(resultado);

        if (edad >= 18){
            System.out.println("Eres un adulto");
        }
        else{
            System.out.println("No eres un adulto");
        }
        // Equivalente con operador ternario:
        //System.out.println(edad >= 18 ? "Eres un adulto" : "No eres un adulto");

        // switch compara valores exactos; el casting descarta los decimales (9.7 -> 9).
        switch((int)calificacion){
            case 8:
                System.out.println("50% beca");
                break;
            case 9:
                System.out.println("70% beca");
                break;
            case 10:
                System.out.println("100% beca");
                break;
            default:
                System.out.println("No tienes beca");
        }
        tecladoEntrada.close();
    }
}
