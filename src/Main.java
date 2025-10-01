
import java.util.Scanner;



public class Main {



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);



        // 1. Ingresar notas con un for

        int[] notas = new int[5];

        for (int i = 0; i < notas.length; i++) {

            System.out.print("Ingrese la nota del alumno " + (i + 1) + ": ");

            notas[i] = sc.nextInt();

        }



        System.out.println("\nClasificación de notas:");

        //todo: mostrar la situacion de cada alumno: Desaprobado, Aprobado, Sobresaliente
        for (int i = 0; i <notas.length ; i++) {
            if (notas[i]<13){
                System.out.println("El alumno "+(i+1)+" : Desaprobo" );
            }else if (notas[i]<19){
                System.out.println("El alumno "+(i+1)+" : Aprobo");
            }else{
                System.out.println("El alumno "+(i+1)+" : obtuvo Sobresaliente");
            }
        }


        int opcion;

        do {

            System.out.println("\n--- Menú ---");

            System.out.println("1. Ver todas las notas");

            System.out.println("2. Ver promedio");

            System.out.println("3. Ver nota más alta");

            System.out.println("4. Salir");

            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();



            switch (opcion) {

                case 1:

                    System.out.println("Notas ingresadas:");
                    int i;
                    // todo: for de notas
                    for (i=0; i<notas.length; i++){
                        System.out.print(notas[i]+" ");
                    }
                    System.out.println();

                    break;

                case 2:

                    double promedio = 0;

                    // todo: calcular notas
                    double suma = 0;
                    //con este for sumamos todas las notas y luego dividimos entre la cantidad de notas
                    for (int e = 0; e < notas.length; e++) {
                        suma += notas[e];
                    }
                    promedio = suma / notas.length;

                    System.out.println("Promedio de notas: " + promedio);

                    break;

                case 3:

                    int max = notas[0];

                    // todo: obtener la nota maxima
                    //con este for recorremos todas las notas y comparamos cual es la mayor
                    for (int j = 1; j < notas.length; j++) {
                        if (notas[j] > max) {
                            max = notas[j];
                        }
                    }

                    System.out.println("La nota más alta es: " + max);

                    break;

                case 4:

                    System.out.println("Saliendo del programa...");

                    break;

                default:

                    System.out.println("Opción inválida. Intente nuevamente.");

            }

        } while (opcion != 4);



        sc.close();

    }



}