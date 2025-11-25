import java.util.HashMap;

public class HashMap_Ejemplo {
    public static void main(String[] args) {

        HashMap<String, Double> calificaciones =
                new HashMap<>();

        calificaciones.put("Jostin", 40.0);
        calificaciones.put("Jerson", 50.0);
        calificaciones.put("Argein", 25.0);
        calificaciones.put("Jorel", 30.0);
        calificaciones.put("Grace", 50.0);
        calificaciones.put("Matias", 0.0);

        System.out.println("Calificaciones (sin actualizar): " + calificaciones);

        // Buscar y mostrar una calificacion en especifico

        String estudianteBuscado = "Jostin";
        System.out.println("Calificacion de " +estudianteBuscado+
                " : " +calificaciones.get(estudianteBuscado));

        //Metodo Put - Actualizacion de datos

        calificaciones.put("Matias", 30.0);
        System.out.println("Calificaciones actualizadas: " + calificaciones);


    }
}
