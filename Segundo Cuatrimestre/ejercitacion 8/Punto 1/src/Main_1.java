
import java.util.Scanner;

public class Main_1 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        Mundial mundial = new Mundial();

        // Crear directores técnicos
        DirectorTecnico dt1 = new DirectorTecnico(
            "Lionel Scaloni", 48, "Argentina"
        );

        DirectorTecnico dt2 = new DirectorTecnico(
            "Luis de la Fuente", 65, "España"
        );

        // Crear selecciones
        Seleccion argentina = new Seleccion(
            "Argentina", "America", 9, 26, true, dt1
        );

        Seleccion espana = new Seleccion(
            "España", "Europa", 7, 25, true, dt2
        );

        Seleccion brasil = new Seleccion(
            "Brasil", "América", 6, 10, true, null
        );

        // Agregar selecciones
        mundial.agregarSeleccion(argentina);
        mundial.agregarSeleccion(espana);
        mundial.agregarSeleccion(brasil);

        int opcion;

        do {
            System.out.println("\n===== SISTEMA DE GESTIÓN DEL MUNDIAL =====");
            System.out.println("1. Consultar selección");
            System.out.println("2. Actualizar puntos");
            System.out.println("3. Consultar director técnico");
            System.out.println("4. Validar cantidad de jugadores");
            System.out.println("5. Verificar si puede disputar un partido");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(teclado.nextLine());

                switch (opcion) {

                    case 1:
                        System.out.print("Ingrese la posición: ");
                        int posicion = Integer.parseInt(teclado.nextLine());
                        mundial.consultarSeleccion(posicion);
                        break;

                    case 2:
                        System.out.print("Ingrese la posición: ");
                        int pos = Integer.parseInt(teclado.nextLine());

                        System.out.print("Ingrese los nuevos puntos: ");
                        String puntos = teclado.nextLine();

                        mundial.actualizarPuntos(pos, puntos);
                        break;

                    case 3:
                        System.out.print("Ingrese la posición: ");
                        int posDT = Integer.parseInt(teclado.nextLine());
                        mundial.consultarDirectorTecnico(posDT);
                        break;

                    case 4:
                        System.out.print("Ingrese la posición: ");
                        int posJugadores = Integer.parseInt(teclado.nextLine());

                        Seleccion seleccion = null;

                        try {
                            // Se prueba la consulta mediante el ArrayList
                            mundial.consultarSeleccion(posJugadores);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 5:
                        System.out.print("Ingrese la posición: ");
                        int posPartido = Integer.parseInt(teclado.nextLine());
                        mundial.verificarPartido(posPartido);
                        break;

                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción incorrecta.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número.");

                opcion = -1;
            }

        } while (opcion != 0);

        teclado.close();
    }
}
