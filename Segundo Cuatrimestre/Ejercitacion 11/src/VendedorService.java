import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VendedorService {

    public static void eliminarVendedor() {

        String sql = "DELETE FROM vendedores WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, 4);

            int filas = ps.executeUpdate();

            System.out.println("Vendedores eliminados: " + filas);

        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    public static void modificarVendedor() {

        String sql = "UPDATE vendedores SET apellido = ?, rubro = ? WHERE id = ?";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, "Rodriguez");
            ps.setString(2, "Comercio");
            ps.setInt(3, 2);

            int filas = ps.executeUpdate();

            System.out.println("Vendedores modificados: " + filas);

        } catch (SQLException e) {
            System.out.println("Error al modificar: " + e.getMessage());
        }
    }


    public static void listarVendedores() {

        String sql = "SELECT * FROM vendedores";

        try (Connection conexion = Conexion.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                int dni = rs.getInt("dni");
                String rubro = rs.getString("rubro");
                boolean actual = rs.getBoolean("actual");

                System.out.println(
                        id + " | " + nombre + " | " + apellido +
                                " | " + dni + " | " + rubro + " | " + actual
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
    }
}