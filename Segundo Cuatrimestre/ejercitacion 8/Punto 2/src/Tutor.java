public class Tutor {
     private String Nombre;
    private int Telefono;
    private String Parentesco;

    public Tutor(String Nombre, int Telefono, String Parentesco) {
        this.Nombre = Nombre;
        this.Telefono = Telefono;
        this.Parentesco = Parentesco;
    }

    public String getNombre() {
        return Nombre;
    }

    public int getTelefono() {
        return Telefono;
    }

    public String getParentesco() {
        return Parentesco;
    }

    public void mostrarDatos() {
        System.out.println("Director Tecnico: " + Nombre);
        System.out.println("Telefono: " + Telefono);
        System.out.println("Parentesco: " + Parentesco);
    }
    
}
