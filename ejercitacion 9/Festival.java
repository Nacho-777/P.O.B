
public class Festival {
    public void realizarSoundCheck(Cantantes cantantes) throws EspectaculoCorto {
        if (cantantes.getCantidadDeCanciones() < 5) {
            throw new EspectaculoCorto("El cantante " + cantantes.getNombre() + "tiene menos de 5 canciones");
        }
    }
}
