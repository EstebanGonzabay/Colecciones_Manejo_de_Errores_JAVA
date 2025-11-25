import java.util.HashSet;

public class HashSet_Ejemplo {
    public static void main(String[] args) {

        HashSet<String> nombres = new HashSet<>();

        nombres.add("Jostin");
        nombres.add("Jerson");
        nombres.add("Argei");
        nombres.add("Jorel");
        nombres.add("Grace");
        nombres.add("Matias");
        nombres.add("Jostin");
        nombres.add("Esteban");
        nombres.add("Argei");

        System.out.println("Hashset Nombres: " + nombres);
        System.out.println("Tamaño del hashset: " + nombres.size());

        System.out.println("¿Contiene Jostin? \n" + nombres.contains("Jostin"));


    }
}
