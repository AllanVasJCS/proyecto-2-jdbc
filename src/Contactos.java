import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class Contactos extends Entidad {

    public void mostrar() {
        String sqlSELECT = "SELECT * FROM contactos";
        List<String> contactos = new ArrayList<>();

        try (Statement statement = conn.createStatement()) {
            ResultSet data = statement.executeQuery(sqlSELECT);

            System.out.println("ID - Nom  -  Ap  -  Tel -  Dir");
            while (data.next()) {
                contactos.add(data.getInt("idContacto") + " - "
                        + data.getString("nombreContacto")
                        + " - " + data.getString("apellidoContacto")
                        + " - " + data.getString("telefono") +
                        " - " + data.getString("direccion"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        contactos.forEach(System.out::println);
    }

    public void mostrarPorID(int idContacto) {
        String sqlSELECT = "SELECT * FROM contactos WHERE idContacto = ?";
        try (PreparedStatement statement = conn.prepareStatement(sqlSELECT)) {
            statement.setInt(1, idContacto);
            ResultSet data = statement.executeQuery();

            if (data.next()) {
                System.out.println("ID: " + data.getInt("idContacto"));
                System.out.println("Nombre: " + data.getString("nombreContacto"));
                System.out.println("Apellido: " + data.getString("apellidoContacto"));
                System.out.println("Teléfono: " + data.getString("telefono"));
                System.out.println("Dirección: " + data.getString("direccion"));
            } else {
                System.out.println("No se encontró un contacto con el ID " + idContacto);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertar(String nombre, String apellido, String tel, String dir) {
        String sqlINSERT = """
            INSERT INTO contactos (nombreContacto, apellidoContacto, telefono, direccion)
            VALUES (?, ?, ?, ?)""";

        try (PreparedStatement statement = conn.prepareStatement(sqlINSERT)) {
            statement.setString(1, nombre);
            statement.setString(2, apellido);
            statement.setString(3, tel);
            statement.setString(4, dir);
            statement.executeUpdate();
            System.out.println("Datos ingresados exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int idContacto) {
        String sqlDELETE = "DELETE FROM contactos WHERE idContacto = ?";
        try (PreparedStatement statement = conn.prepareStatement(sqlDELETE)) {
            statement.setInt(1, idContacto);
            int filas = statement.executeUpdate();
            if (filas > 0) {
                System.out.println("Contacto eliminado exitosamente");
            } else {
                System.out.println("No se encontró un contacto con ese ID");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void modificar(int idContacto, String nombre, String apellido, String tel, String dir) {
        String sqlUPDATE = """
        UPDATE contactos 
        SET nombreContacto = ?, apellidoContacto = ?, telefono = ?, direccion = ?
        WHERE idContacto = ?""";

        try (PreparedStatement statement = conn.prepareStatement(sqlUPDATE)) {
            statement.setString(1, nombre);
            statement.setString(2, apellido);
            statement.setString(3, tel);
            statement.setString(4, dir);
            statement.setInt(5, idContacto);

            int filas = statement.executeUpdate();
            if (filas > 0) {
                System.out.println("Contacto modificado exitosamente");
            } else {
                System.out.println("No se encontró un contacto con ese ID");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
