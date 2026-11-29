public class Cantantes implements Contratable{
    private String Nombre;
    private String GeneroMusical;
    private int Pago;
    private int CantidadDeCanciones;
    private String Manager;
    private String escenario;

    public Cantantes(String Nombre, String GeneroMusical, int Pago, int CantidadDeCanciones, String Manager){
        this.Nombre = Nombre;
        this.GeneroMusical = GeneroMusical;
        this.Pago = Pago;
        this.CantidadDeCanciones = CantidadDeCanciones;
        this.Manager = Manager;
    }
    public String getNombre(){
        return Nombre;
    }
    public String getGeneroMusical(){
        return GeneroMusical;
    }
    public int getPago(){return Pago;}
    public int getCantidadDeCanciones(){
        return CantidadDeCanciones;
    }
    public String getManager(){
        return Manager;
    }

@Override
    public void liquidarHonorarios(double impuestos) throws IllegalArgumentException{
        if (impuestos < 0 || impuestos > 100) {
            throw new IllegalArgumentException("El porcentaje de impuestos debe estar entre 0 y 100.");
        }
        double honorariosFinales = Pago - (Pago * impuestos / 100);

        System.out.println("Honorarios de " + Nombre + ": $" + honorariosFinales);
    }
    @Override
    public void asignarEscenario(String nombreEscenario)
            throws NullPointerException {

        if (nombreEscenario == null) {
            throw new NullPointerException(
                    "El nombre del escenario no puede ser nulo."
            );
        }

        this.escenario = nombreEscenario;

        System.out.println(Nombre + " asignado al escenario: " + escenario);
    }

    public void mostrarManager() {
        System.out.println("Manager: " + Manager.toUpperCase());
    }
}
