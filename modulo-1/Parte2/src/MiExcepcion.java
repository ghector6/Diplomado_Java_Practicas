// Excepción personalizada: al heredar de RuntimeException es no comprobada.
public class MiExcepcion extends RuntimeException {
    // super(message) envía el mensaje al constructor de la clase padre; se recupera con getMessage().
    public MiExcepcion(String message) {
        super(message);
    }
}
