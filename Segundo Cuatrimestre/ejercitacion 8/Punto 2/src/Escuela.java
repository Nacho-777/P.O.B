import java.util.ArrayList;

public class Escuela {
    private ArrayList<Alumno> alumnos;
    public Escuela(){
        alumnos = new ArrayList<Alumno>();
    }
    public void AgregarAlumno(Alumno alumno){
        alumnos.add(alumno);
    }
    public void ConsultarAlumno(int posicion){
        try{
            Alumno alumno = alumnos.get(posicion);
            alumno.MostrarDatos();
        }catch(IndexOutOfBoundsException e){
            System.out.println("Error: Posicion invalida. No existe un alumno en esa posicion");   
        }finally{
            System.out.println("Consulta finalizada");
        }
    }

    public void RegistrarInasistencias(int posicion, String CantidadIngresada){
        try{
            int cantidad = Integer.parseInt(CantidadIngresada);

            Alumno alumno = alumnos.get(posicion);
            alumno.RegistrarInasistencia(cantidad);

            System.out.println("Inasistencias registradas correctamente.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un numero valido.");

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: El alumno no existe.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Fin del registro de inasistencias.");
        }
    }

    public void ConsultarTutor(int posicion) {
        try {
            Alumno alumno = alumnos.get(posicion);
            alumno.ConsultarTutor();

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: El alumno no existe.");

        } catch (NullPointerException e) {
            System.out.println("Error: El alumno no tiene un tutor registrado.");

        } finally {
            System.out.println("Fin de la consulta del tutor.");
        }
    }

    public void ValidarInasistencias(int posicion) {
        try {
            Alumno alumno = alumnos.get(posicion);
            alumno.ValidarInasistencia();

            System.out.println("Cantidad de inasistencias valida.");

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: El alumno no existe.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Fin de la validacion.");
        }
    }

    public void RealizarOperacionAcademica(int posicion) {
        try {
            Alumno alumno = alumnos.get(posicion);
            alumno.operacionAcademica();

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: El alumno no existe.");

        } catch (AlumnoLibreException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Fin de la operacion academica.");
        }
    }
}

        


