public class Main {
    public static void main(String[] args) {
        String[][] datosCantantes = {
                {"Taylor Swift", "Pop", "1500000", "18", "Tree Paine"},
                {"Bad Bunny", "Reggaeton", "RECHAZADO", "12", "Noah Assad"},
                // <- Error Numérico
                {"Coldplay", "Rock", "1200000", "3", "Phil Harvey"}, // Cantidad de canciones
                {"Duki", "Trap", "500000", "14", null} // <- Manager Nulo
        };
        Festival festival = new Festival();

        for (int i = 0; i < datosCantantes.length; i++) {
            System.out.println("\n---Procesando cantante " + (i + 1) + "---");
            try{
                String Nombre=datosCantantes[i][0];
                String GeneroMusical=datosCantantes[i][1];
                int Pago=Integer.parseInt(datosCantantes[i][2]);
                int CantidadDeCanciones=Integer.parseInt(datosCantantes[i][3]);
                String Manager=datosCantantes[i][4];

                Cantantes cantantes = new Cantantes(Nombre,GeneroMusical,Pago,CantidadDeCanciones,Manager);
                System.out.println("Cantante creado: " + cantantes.getNombre());

                cantantes.asignarEscenario("Escenario Principal");
                cantantes.liquidarHonorarios(10);
                cantantes.mostrarManager();

                festival.realizarSoundCheck (cantantes);

            }
            catch (NumberFormatException e) {

                System.out.println(
                        "Error numérico: los datos del cantante no son válidos."
                );

            }
            catch (NullPointerException e) {

                System.out.println(
                        "Error: se encontró un dato nulo."
                );

            }
            catch (IllegalArgumentException e) {

                System.out.println(
                        "Error en los argumentos: " + e.getMessage()
                );

            }
            catch (EspectaculoCorto e) {

                System.out.println(
                        "Espectáculo corto: " + e.getMessage()
                );

            }
            finally {

                System.out.println(
                        "Finalizó el procesamiento de este cantante."
                );
            }
        }
        System.out.println("\nFestival finalizado.");
    }

}


