
// Programa que me permita el ingreso de estudiantes, agregar su calificacion,
//  revisar promedios.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaGestionEstudiantes {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        //String es la clave
//        Arraylist<double> es el valor

        HashMap <String, ArrayList<Double>> estudiantes = new HashMap<>();

        while (true){
            try{
                System.out.println("**SISTEMA DE GESTION**");
                System.out.println("1. Agregar Estudiantes");
                System.out.println("2. Agregar calificacion");
                System.out.println("3. Ver promedio del estudiante");
                System.out.println("4. Salir");
                System.out.println("**SELECCIONE UNA OPCION**");

                int opcion = scanner.nextInt();

                switch (opcion){
                    case 1:
                        System.out.println("Ingrese el nombre del estudiante: ");
                        String nombre = scanner.nextLine();
                        if (estudiantes.containsKey(nombre)){
                            System.out.println("El estudiante ya existe");
                        } else {
                            estudiantes.put(nombre, new ArrayList<>());
                            System.out.println("Estudiante agregado con exito");
                        }
                        break;

                    case 2:

                        System.out.println("Ingrese el nombre del esutidante: ");
                        nombre = scanner.nextLine();

                        if(!estudiantes.containsKey(nombre)){
                            System.out.println("Estudiante no encontrado");
                        break;
                        }

                        System.out.println("Ingrese la calificacion: ");
                        double calificacion = scanner.nextDouble();
                        estudiantes.get(nombre).add(calificacion);
                        System.out.println("Calificacion agregada con exito");
                        break;

                    case 3:
                        System.out.println("Ingree el nombre del esutidante: ");
                        nombre = scanner.nextLine();
                        if(!estudiantes.containsKey(nombre)){
                            System.out.println("EL estudiante no existe");
                            break;
                        }

                        ArrayList<Double> calificaciones = estudiantes.get(nombre);
                        if(calificaciones.isEmpty()){
                            System.out.println("No hay calificaciones registradas");
                        } else {
                            double suma = 0;
                            for( double calif: calificaciones){
                                suma+=calif;
                            }

                            double promedio = suma/calificaciones.size();
                            System.out.println("Promedio de " +nombre+ " es: "+promedio);
                        }
                        break;

                    case 4:
                        System.out.println("Saliendo del sistema....");
                        scanner.close();
                        break;

                    default:
                        System.out.println("OPCION NO VALIDA");
                }

            } catch (InputMismatchException e){
                System.out.println("Error: Debe ingresar un numero valido");
            } catch (Exception e){
                System.out.println("Error inesperado" + e.getMessage());
            }
        }
    }
}