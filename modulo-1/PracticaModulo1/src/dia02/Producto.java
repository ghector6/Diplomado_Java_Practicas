package dia02;

import java.util.Objects;

public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int existencias;

    public Producto(String codigo, String nombre, double precio, int existencia) {
        setCodigo(codigo);
        setNombre(nombre);
        setPrecio(precio);
        setExistencias(existencia);
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }
        this.precio = precio;
    }

    public int getExistencias() {
        return existencias;
    }

    public void setExistencias(int existencias) {
        if (existencias < 0) {
            throw new IllegalArgumentException("Existencias no pueden ser negativas");
        }
        this.existencias = existencias;
    }

    public void vender(int cantidad){
        if(cantidad > getExistencias()){
            throw new IllegalArgumentException("Existencias insuficientes");
        }
        if(cantidad <= 0){
            throw new IllegalArgumentException("Solo ventas de números mayores que 0");
        }
        int existenciaActual = getExistencias() - cantidad;
        setExistencias(existenciaActual);
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(getCodigo(), producto.getCodigo());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getCodigo());
    }

    @Override
    public String toString() {
        return "Producto{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", existencias=" + existencias +
                '}';
    }
}
