import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Tareas extends Entidad {

    public void mostrar() {
        String sqlSELECT = """
                SELECT t.idTareas, t.nombreTarea, t.fechaEntrega, t.entrega, c.nombreContacto, c.apellidoContacto FROM tareas t
                INNER JOIN contactos c ON t.idContacto = c.idContacto;
              """;
        try (Statement statement = conn.createStatement()) {
            ResultSet data = statement.executeQuery(sqlSELECT);

            System.out.println("Id - Nom - Fech - Ent - Nom - Ap");
            while (data.next()) {
                System.out.println(data.getInt("idTareas") + " - "
                        + data.getString("nombreTarea") + " | "
                        + data.getString("fechaEntrega") + " | "
                        + data.getString("entrega") + " | "
                        + data.getString("nombreContacto") + " "
                        + data.getString("apellidoContacto"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void mostrarPorID(int idTarea) {
        String sqlSELECT = "SELECT * FROM tareas WHERE idTareas = ?";
        try (PreparedStatement statement = conn.prepareStatement(sqlSELECT)) {
            statement.setInt(1, idTarea);
            ResultSet data = statement.executeQuery();

            if (data.next()) {
                System.out.println("ID: " + data.getInt("idTareas"));
                System.out.println("Nombre: " + data.getString("nombreTarea"));
                System.out.println("Fecha Entrega: " + data.getString("fechaEntrega"));
                System.out.println("Entrega: " + data.getString("entrega"));
                System.out.println("ID Contacto: " + data.getInt("idContacto"));
            } else {
                System.out.println("No se encontró una tarea con el ID " + idTarea);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertar(String nombre, String fecha, String entrega, int contacto) {
        String sqlINSERT = """
            INSERT INTO tareas (nombreTarea, fechaEntrega, entrega, idContacto)
            VALUES (?, ?, ?, ?)""";
        try (PreparedStatement statement = conn.prepareStatement(sqlINSERT)) {
            statement.setString(1, nombre);
            statement.setString(2, fecha);
            statement.setString(3, entrega);
            statement.setInt(4, contacto);
            statement.executeUpdate();
            System.out.println("Tarea insertada exitosamente");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void eliminar(int idTarea) {
        String sqlDELETE = "DELETE FROM tareas WHERE idTareas = ?";
        try (PreparedStatement statement = conn.prepareStatement(sqlDELETE)) {
            statement.setInt(1, idTarea);
            int filas = statement.executeUpdate();
            if (filas > 0) {
                System.out.println("Tarea eliminada exitosamente");
            } else {
                System.out.println("No se encontró una tarea con ese ID");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void modificar(int idTarea, String nombre, String fecha, String entrega, int contacto) {
        String sqlUPDATE = """
            UPDATE tareas 
            SET nombreTarea = ?, fechaEntrega = ?, entrega = ?, idContacto = ?
            WHERE idTareas = ?""";

        try (PreparedStatement statement = conn.prepareStatement(sqlUPDATE)) {
            statement.setString(1, nombre);
            statement.setString(2, fecha);
            statement.setString(3, entrega);
            statement.setInt(4, contacto);
            statement.setInt(5, idTarea);

            int filas = statement.executeUpdate();
            if (filas > 0) {
                System.out.println("Tarea modificada exitosamente");
            } else {
                System.out.println("No se encontró una tarea con ese ID");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
