public class Alumno {
    private String Nombre;
    private String Apellido;
    private int DNI;
    private String Curso;
    private int Inasistencia;
    private String Estado;
    private Tutor tutor;
    
    public Alumno(String Nombre, String Apellido, int DNI, String Curso, int Inasistencia, String Estado, Tutor tutor){
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.DNI = DNI;
        this.Curso = Curso;
        this.Inasistencia = Inasistencia;
        this.Estado = Estado;
        this.tutor = tutor;

        ValidarInasistencia();
    }
    public void ValidarInasistencia() {
        if(Inasistencia < 0){
            throw new IllegalArgumentException("La inasistencia no puede ser negativa");
        }
    }

    public void RegistrarInasistencia(int cantidad) {
        Inasistencia += cantidad;
        ValidarInasistencia();
    }

    public void MostrarDatos(){
        System.out.println("Nombre: " + Nombre);
        System.out.println("Apellido: " + Apellido);
        System.out.println("DNI: " + DNI);
        System.out.println("Curso: " + Curso);
        System.out.println("Inasistencia: " + Inasistencia);
        System.out.println("Estado: " + Estado);
    }

    public void ConsultarTutor() {
        tutor.mostrarDatos();
    }

        public void operacionAcademica() throws AlumnoLibreException {
        if (Inasistencia > 25) {
            throw new AlumnoLibreException("El alumno " + Nombre + " " +Apellido +" esta libre por superar las 25 inasistencias.");
        }

        System.out.println("El alumno puede realizar la operacion academica.");
    }
    public String  getNombre(){return Nombre;}
    public String  getApellido(){return Apellido;}
    public int getInasistencia(){return Inasistencia;}

}