
public class Seleccion {

    private String nombre;
    private String continente;
    private int puntos;
    private int jugadoresConvocados;
    private boolean clasificada;
    private DirectorTecnico directorTecnico;

    public Seleccion(String nombre, String continente, int puntos,
                     int jugadoresConvocados, boolean clasificada,
                     DirectorTecnico directorTecnico) {

        this.nombre = nombre;
        this.continente = continente;
        this.puntos = puntos;
        this.jugadoresConvocados = jugadoresConvocados;
        this.clasificada = clasificada;
        this.directorTecnico = directorTecnico;

        validarJugadores();
    }

    public void validarJugadores() {
        if (jugadoresConvocados < 1 || jugadoresConvocados > 26) {
            throw new IllegalArgumentException(
                "La cantidad de jugadores debe estar entre 1 y 26."
            );
        }
    }

    public void actualizarPuntos(int nuevosPuntos) {
        puntos = nuevosPuntos;
    }

    public void mostrarDatos() {
        System.out.println("Selección: " + nombre);
        System.out.println("Continente: " + continente);
        System.out.println("Puntos: " + puntos);
        System.out.println("Jugadores convocados: " + jugadoresConvocados);
        System.out.println("Clasificada: " + clasificada);
    }

    public void consultarDirectorTecnico() {
        directorTecnico.mostrarDatos();
    }

    public void disputarPartido() throws JugadoresInsuficientesException {
        if (jugadoresConvocados < 11) {
            throw new JugadoresInsuficientesException(
                "La selección " + nombre +
                " no puede disputar el partido porque tiene menos de 11 jugadores."
            );
        }

        System.out.println(nombre + " está habilitada para disputar el partido.");
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }
}
