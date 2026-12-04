
import java.util.ArrayList;

public class Mundial {

    private ArrayList<Seleccion> selecciones;

    public Mundial() {
        selecciones = new ArrayList<>();
    }

    public void agregarSeleccion(Seleccion seleccion) {
        selecciones.add(seleccion);
    }

    public void consultarSeleccion(int posicion) {
        try {
            Seleccion seleccion = selecciones.get(posicion);
            seleccion.mostrarDatos();

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: No existe una seleccion en esa posicion.");

        } finally {
            System.out.println("Fin de la consulta.");
        }
    }
    
    public void actualizarPuntos(int posicion, String puntosIngresados) {
        try {
            int puntos = Integer.parseInt(puntosIngresados);

            Seleccion seleccion = selecciones.get(posicion);
            seleccion.actualizarPuntos(puntos);

            System.out.println("Puntos actualizados correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un mumero valido.");

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: La seleccion no existe.");

        } finally {
            System.out.println("Fin de la actualizacion.");
        }
    }

    public void consultarDirectorTecnico(int posicion) {
        try {
            Seleccion seleccion = selecciones.get(posicion);
            seleccion.consultarDirectorTecnico();

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: La seleccion no existe.");

        } catch (NullPointerException e) {
            System.out.println("Error: Esta seleccion no tiene director tecnico asignado.");

        } finally {
            System.out.println("Fin de la consulta del entrenador.");
        }
    }

    public void validarCantidadJugadores(Seleccion seleccion) {
        try {
            seleccion.validarJugadores();
            System.out.println("Cantidad de jugadores valida.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Fin de la validacion.");
        }
    }

    public void verificarPartido(int posicion) {
        try {
            Seleccion seleccion = selecciones.get(posicion);
            seleccion.disputarPartido();

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: La seleccion no existe.");

        } catch (JugadoresInsuficientesException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Fin de la verificacion del partido.");
        }
    }
}
