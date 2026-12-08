public class Casa {
    // Atributos: describen el estado de cada objeto Casa.
    double superficie;
    double precio;
    String direccion;
    int recamaras;
    int banos;
    int mediosBanos;
    boolean jardin;
    String color;

    // Constructores: se llaman igual que la clase y no tienen tipo de retorno.
    // Constructor sin parámetros: asigna valores iniciales a todos los atributos.
    public Casa(){
        this.superficie=1;
        this.precio=100_000;
        this.direccion="Desconocido";
        this.recamaras=1;
        this.banos=1;
        this.mediosBanos=0;
        this.jardin=false;
        this.color="Blanco";
    }
    // Sobrecarga de constructores: this() reutiliza el constructor sin parámetros
    // y después se asigna la superficie recibida.
    public Casa(double superficie) {
        this();
        this.superficie = superficie;
    }
    // Se ejecuta con new Casa('A'); un tipo sin case conserva los valores de this().
    public Casa(char tipo){
        this();
        switch(tipo){
            case 'A':
                this.superficie=200;
                this.precio=200_000;
                this.recamaras=2;
                this.color="Negro";
                break;
            case 'B':
                this.superficie=300;
                this.precio=300_000;
                this.recamaras=3;
                this.color="Azul";
                break;
        }
    }


    // Métodos: definen el comportamiento de los objetos.
    public void imprimir(){
        System.out.println("Casa de color: "+this.color +" con precio: "+this.precio);
    }

    // Método con retorno: precio con un 48 % de incremento.
    public double precioDeVenta(){
        return this.precio * 1.48;
    }
}
