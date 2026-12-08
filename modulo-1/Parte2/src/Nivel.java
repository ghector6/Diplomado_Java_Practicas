// Enumeración con atributos: cada constante es un objeto único creado con el constructor.
public enum Nivel {
    GRATUITO(0,0, 0.01 ),
    BRONCE(100, 1, 0.03),
    PLATA(200, 2, 0.05),
    ORO(300, 5, 0.1);
    // Atributos privados y final: sus valores no cambian después de crear la constante.
    private final int precio; // pago mensual de cada nivel
    private final int viajesGratisAlMes;
    private final double descuento;

    // Constructor implícitamente privado: recibe un valor para cada atributo.
    Nivel(int precio, int viajesGratisAlMes,  double descuento) {
        this.precio = precio;
        this.viajesGratisAlMes = viajesGratisAlMes;
        this.descuento = descuento;
    }
    public int getPrecio(){
        return this.precio;
    }

    public int getViajesGratisAlMes(){
        return this.viajesGratisAlMes;
    }

    public double getDescuento(){
        return this.descuento;
    }

    // Sobrescribe toString(); name() devuelve el nombre de la constante.
    @Override
    public String toString() {
        return "Nivel{" +
                "nombre=" + name() +
                ", precio=" + precio +
                ", viajesGratisAlMes=" + viajesGratisAlMes +
                ", descuento=" + descuento +
                '}';
    }
}
