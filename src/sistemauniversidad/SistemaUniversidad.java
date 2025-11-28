/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemauniversidad;

import java.util.*;

/**
 *
 * @author JOHANNA
 */
public class SistemaUniversidad {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> estudiantes = new ArrayList<>();
        ArrayList<Integer> calificaciones = new ArrayList<>();
        int opcion = 0;
        
        do {
            menu();
            // control de ingreso solo numeros en las opciones
            try{
            opcion = teclado.nextInt();}catch(InputMismatchException e){
                System.out.println("Ingrese valor  numerico");
               break;
                
               
            }
            switch (opcion) {

                case 1 -> {
                    agregarEstudiante(teclado, estudiantes, calificaciones);
                }
                case 2 -> {
                    eliminarEstudiante(teclado, estudiantes, calificaciones);
                }
                case 3 -> {
                    historialCalificaciones(estudiantes, calificaciones);
                }
                case 4 -> {
                    promedio(calificaciones);

                }
                case 5 -> {
                    System.out.println("Saliendo....");
                }
                default -> {
                    System.out.println("Dijite una opcion correcta");
                }

            }

        } while (opcion != 5);
        
    }
// metodo para visualizar el menu
    static void menu() {
        System.out.println("Bienvenido al Sistema de calificacion Universitario");
        System.out.println("1.Agregar estudiante-Calificaciones ");
        System.out.println("2.Eliminar estudiante-calificaciones");
        System.out.println("3.Historial de calificaciones  ");
        System.out.println("4.Promedio del curso");
        System.out.println("5.Salir");
        System.out.println("Ingrese una opcion");
    }
   
// metodo para agregar un estudiante 
    static void agregarEstudiante(Scanner teclado, ArrayList<String> estudiantes, ArrayList<Integer> calificaciones) {
        teclado.nextLine();
        int calificacion;
        System.out.println("Nombre completo del  estudiante");
        String nombre = teclado.nextLine();

        System.out.println("Agrega la calificacion correspondiente (0-50) ");
        calificacion = teclado.nextInt();
//if anidados para tomar cada condicion propuesta en las calificaciones
        // 0-29 
        if (calificacion >= 0 && calificacion <= 29) {
            System.out.println("Su calificacion es F  " + " Usted esta reprobado del curso");
            estudiantes.add(nombre);
            calificaciones.add(calificacion);
            System.out.println("Agregado con exito");

            // si no   
        } else {
            // 30-35
            if (calificacion >= 30 && calificacion <= 35) {
                System.out.println("Su calificacion es D  " + " Usted necesita Mejorar");
                estudiantes.add(nombre);
                calificaciones.add(calificacion);
                System.out.println("Agregado con exito");
                //sino
            } else {
                // 36-40 
                if (calificacion >= 36 && calificacion <= 40) {
                    System.out.println("Su calificacion es C  " + " Trabajo Satisfactorio");
                    estudiantes.add(nombre);
                    calificaciones.add(calificacion);
                    System.out.println("Agregado con exito");
                    //sino
                } else {
                    if (calificacion >= 41 && calificacion <= 45) {
                        System.out.println("Su calificacion es B  " + " Buen Trabajo");
                        estudiantes.add(nombre);
                        calificaciones.add(calificacion);
                        System.out.println("Agregado con exito");
                    } else {
                        if (calificacion >= 46 && calificacion <= 50) {
                            System.out.println(" Su calificacion es A" + "Excelente Trabajo");
                            estudiantes.add(nombre);
                            calificaciones.add(calificacion);
                            System.out.println("Agregado con exito");
                        } else {
                            System.out.println("Nota no valida");
                            agregarEstudiante(teclado, estudiantes, calificaciones); // se retorna para volverlo a usar 

                        }
                    }
                }
            }
        }

    }
// metodo para eliminar un estudiante 
    static void eliminarEstudiante(Scanner teclado, ArrayList<String> estudiantes, ArrayList<Integer> calificaciones) {
       if (!estudiantes.isEmpty() && !calificaciones.isEmpty()) {
        System.out.println("Estudiantes por posicion");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println("Posicion " + (i) + estudiantes.get(i));
        }
        
       // excepcion para controlar el ingreso de posiciones sea adecuado 
        
        try{
        System.out.println("Dijite la posicion de el estudiante a eliminar ");
        int posicion = teclado.nextInt();

            estudiantes.remove(posicion);
            calificaciones.remove(posicion);
            System.out.println("Eliminado correctamente");
        }catch(IndexOutOfBoundsException e){
            System.out.println("Posicion inextistente");
            eliminarEstudiante( teclado, estudiantes, calificaciones); // y se retorna el metodo para volverlo a usar
            }
        
       }
         else {
            System.out.println("El historial esta vacio ");

        }

    }

    static void historialCalificaciones(ArrayList<String> estudiantes, ArrayList<Integer> calificaciones) {
        if (!estudiantes.isEmpty() && !calificaciones.isEmpty()) {
            System.out.println("Historila de calificaciones por estudiante ");
            for (int i = 0; i < estudiantes.size(); i++) {
                System.out.println("Nombre " + estudiantes.get(i) + "  calificacion :" + calificaciones.get(i));

            }
        } else {
            System.out.println("El historial esta vacio");
        }
    }

    static void promedio(ArrayList<Integer> calificaciones) {
        float suma = 0;

        for (int i = 0; i < calificaciones.size(); i++) {
            suma += calificaciones.get(i);
        }
        float promedio = suma / calificaciones.size();
        if (!calificaciones.isEmpty()) {
            System.out.println("El promedio general " + promedio);
        } else {
            System.out.println("El historial esta vacio");
        }

    }
}
