package dia05;

public class PruebaFiguras {
    public static void main(String[] args) {
        Figura[]  figuras = new Figura[2];
        Rectangulo rectangulo = new Rectangulo(4, 2);
        Circulo circulo = new Circulo(1);
        figuras[0] = rectangulo;
        figuras[1] = circulo;
        for (int i = 0; i <= figuras.length -1; i++){
            figuras[i].describir();
        }
        try{
            rectangulo.escalar(2);
            rectangulo.describir();
            rectangulo.escalar(5);
        }catch(IllegalArgumentException e){
            System.out.println("Error: "+e.getMessage());
        }
        System.out.println("¿Factor 3 válido? " + rectangulo.factorValido(3));
    }
}
