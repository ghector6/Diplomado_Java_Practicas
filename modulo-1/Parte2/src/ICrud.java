import java.util.Random;

// Interfaz: define el contrato que deben cumplir las clases que la implementan.
public interface ICrud {

    // Constante de la interfaz: implícitamente public, static y final.
    public static final int TIEMPOMAX=100; // milisegundos

    // Métodos abstractos que cada clase concreta debe implementar.
    public abstract boolean create();
    public abstract void read();
    public abstract boolean update();
    public abstract boolean delete();

    // Método default: ya tiene implementación y lo heredan todas las clases que implementan la interfaz.
    // Simula un tiempo de respuesta del servidor y verifica que no supere el tiempo máximo.
    default boolean ping(){
        boolean resultado;
        Random random = new Random();
        int tiempoUtilizado = random.nextInt(191) + 10; // valores entre 10 y 200
        if(tiempoUtilizado<=TIEMPOMAX){
            resultado = true;
        }
        else {
            resultado = false;
        }
        return resultado;
    }
}
