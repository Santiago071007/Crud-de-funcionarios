import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstadoEquipoDAOImpl implements EstadoEquipoDAO {

    private Connection conexion;

    public EstadoEquipoDAOImpl(Connection conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<EstadoEquipo> listar() {

        List<EstadoEquipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM estado_equipo";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                EstadoEquipo e = new EstadoEquipo();
                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void insertar(EstadoEquipo e) throws Exception {

        String sql = "INSERT INTO estado_equipo(nombre) VALUES (?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(EstadoEquipo e) throws Exception {

        String sql = "UPDATE estado_equipo SET nombre=? WHERE id=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setInt(2, e.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws Exception {

        String sql = "DELETE FROM estado_equipo WHERE id=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}