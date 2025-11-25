public class ManejoExcepciones{
    public static void main(String[] args) {

        try{
            int numerador = 10;
            int denominador = 0;

            int resultado =  numerador/denominador;

            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e){
            System.out.println("ERROR: NO SE PUEDE DIVIDIR");
            System.out.println("Mesanje de error: " + e.getMessage());
        }


        try{
            int [] array = {1,2,3,4,5};
            System.out.println("Decimo Elemento: " + array[9]);
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ERROR: INDICE FUERA DE RANGO");
            System.out.println("Mensaje de error: " + e.getMessage());
        }

        System.out.println("CONTINUAR CON EL PROGRAMA");




    }
}
