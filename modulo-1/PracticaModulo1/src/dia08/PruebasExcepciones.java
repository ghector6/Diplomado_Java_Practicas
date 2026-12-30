package dia08;

public class PruebasExcepciones {

    public static void main(String[] args) {
        int[] datos = {10, 20, 30};
        int[] indices = {1, 2, 7};
        int[] divisores = {5, 0, 2};
        for(int i = 0; i <= datos.length - 1; i++){
            try{
                int elemento = Calculadora.elementoEn(datos, indices[i]);
                int resultado = Calculadora.dividir(elemento, divisores[i]);
                System.out.println("Resultado: " + resultado);

            }catch(ArithmeticException e){
                System.out.println("Error: "+e.getMessage());
            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Error: "+e.getMessage());
            }finally{
                System.out.println("Fin del caso: " + datos[i]  );
            }
        }

        try{
            Calculadora.validarEdad(20);
            Calculadora.validarEdad(-3);
            System.out.println("Esta linea no se imprime");
        }catch(IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }

    }

}
