public class Main {

    public static void main(String[] args) {

        VendedorService.eliminarVendedor();

        VendedorService.modificarVendedor();

        System.out.println("\nLISTADO DE VENDEDORES:");

        VendedorService.listarVendedores();
    }
}