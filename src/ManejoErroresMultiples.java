public class ManejoErroresMultiples {
    public static void main(String[] args) {

        try{
            String texto = null;
//            System.out.println(texto.length());

            int [] numeros = {1,2,3};
//            System.out.println(numeros[5]);

            int division = 10/0;
//            System.out.println(division);
        } catch (NullPointerException e){
            System.out.println("ERROR: REFERENCIA NULA");
        } catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ERROR: INDICE FUERA DE RANGO");
        } catch (ArithmeticException e) {
            System.out.println("ERROR: DIVISION PARA CERO");
        } catch (Exception e){
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            System.out.println("El programa va a continuar");
        }
    }
}
