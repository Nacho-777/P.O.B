
import java.util.Scanner;

public class Main_2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Escuela escuela = new Escuela();

        Tutor tutor1 = new Tutor(
            "Carlos Gomez", 1122334455, "Padre"
        );

        Tutor tutor2 = new Tutor(
            "Maria Lopez", 1166778899, "Madre"
        );

        Alumno alumno1 = new Alumno(
             "Juan" ,"Perez",45123456, "5A", 10, "Regular", tutor1
        );

        Alumno alumno2 = new Alumno(
            "Lucas" ,"Fernandez", 46234567, "5B", 20, "Regular", tutor2
        );

        Alumno alumno3 = new Alumno(
            "Mateo", "Rodriguez", 47345678, "5A", 26, "Condicional", null
        );

        escuela.AgregarAlumno(alumno1);
        escuela.AgregarAlumno(alumno2);
        escuela.AgregarAlumno(alumno3);

        int opcion = -1;

        do {
            System.out.println("\n===== SISTEMA DE PRESENTISMO ESCOLAR =====");
            System.out.println("1. Consultar alumno");
            System.out.println("2. Registrar inasistencias");
            System.out.println("3. Consultar tutor");
            System.out.println("4. Validar inasistencias");
            System.out.println("5. Realizar operacion academica");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {

                    case 1:
                        System.out.print("Ingrese la posicion: ");
                        int posicion = Integer.parseInt(teclado.nextLine());

                        escuela.ConsultarAlumno(posicion);
                        break;

                    case 2:
                        System.out.print("Ingrese la posicion: ");
                        int pos = Integer.parseInt(teclado.nextLine());

                        System.out.print("Ingrese la cantidad de inasistencias: ");
                        String cantidad = teclado.nextLine();

                        escuela.RegistrarInasistencias(pos, cantidad);
                        break;

                    case 3:
                        System.out.print("Ingrese la posicion: ");
                        int posTutor = Integer.parseInt(teclado.nextLine());

                        escuela.ConsultarTutor(posTutor);
                        break;

                    case 4:
                        System.out.print("Ingrese la posicion: ");
                        int posValidar = Integer.parseInt(teclado.nextLine());

                        escuela.ValidarInasistencias(posValidar);
                        break;

                    case 5:
                        System.out.print("Ingrese la posicion: ");
                        int posOperacion = Integer.parseInt(teclado.nextLine());

                        escuela.RealizarOperacionAcademica(posOperacion);
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion incorrecta.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero.");
            }

        } while (opcion != 0);

        teclado.close();
    }
}
