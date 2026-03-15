import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TurnoDAO {

    public void insertarTurno(Turno turno) {
        String sql = "INSERT INTO turnos (persona, hora_inicio, hora_fin) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, turno.persona);
            stmt.setInt(2, turno.horaInicio);
            stmt.setInt(3, turno.horaFin);

            stmt.executeUpdate();
            System.out.println("Turno guardado en la base de datos.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminarTurno(Turno turno) {
        String sql = "DELETE FROM turnos WHERE persona = ? AND hora_inicio = ? AND hora_fin = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, turno.persona);
            stmt.setInt(2, turno.horaInicio);
            stmt.setInt(3, turno.horaFin);

            int filasAfectadas = stmt.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Turno eliminado de la base de datos.");
            } else {
                System.out.println("No se encontró el turno en la base de datos.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}