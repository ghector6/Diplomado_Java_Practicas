public class ClaseGenerica<T, T2> {
    //Clase que tiene sus atributos
    public int aEntero;
    public T atributoGenerico;
    public T2 atributoGenerico2;


    //sus metodos
    public void metodoImprime(){
        for(int i = 0; i<=this.aEntero; i++){
            System.out.println(this.atributoGenerico);
        }
    }
    //metodo generico
    public boolean metodoCompara(T atributo){
        return atributo.equals(this.atributoGenerico);//uso equals porque no puedo comparar objetos con ref
    }

}
