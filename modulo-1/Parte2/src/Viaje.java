public class Viaje implements ICrud {
    public static int DURACIONMAXIMA = 200;

    //Atributos
    private String fechaDeViaje;
    private double precio;
    private double duracionMinutos;
    private String origen;
    private String destino;
    private Cliente cliente;
    private Conductor conductor;



    //Constructores, setter, getter, toSTring()

    public static String welcome(){
        return "Bienvenido al servicio ";
    }
    public static String topViajes(){
        // SELECT TOP 10 * FROM tabla_viaje ORDER BY precio DESC
        return "De zicalo a bla bla\n\n" +
                "BLA BLA \n\n ";
    }


    public String getFechaDeViaje() {
        return fechaDeViaje;
    }

    public void setFechaDeViaje(String fechaDeViaje) {
        this.fechaDeViaje = fechaDeViaje;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(double duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Conductor getConductor() {
        return conductor;
    }

    public void setConductor(Conductor conductor) {
        this.conductor = conductor;
    }


    public boolean altaEnBDD(){
        //todo el show de bdd
        return true;
    }

    @Override
    public boolean create(){
        return this.altaEnBDD();
    }


    @Override
    public boolean update(){
        return true;
    }

    @Override
    public boolean delete(){
        return true;
    }

    @Override
    public void  read(){
        System.out.println("Leyendo el valor del usuario");
    }

    @Override
    public String toString() {
        return "Viaje{" +
                "fechaDeViaje='" + fechaDeViaje + '\'' +
                ", precio=" + precio +
                ", duracionMinutos=" + duracionMinutos +
                ", origen='" + origen + '\'' +
                ", destino='" + destino + '\'' +
                ", cliente=" + cliente +
                ", conductor=" + conductor +
                '}';
    }
}
