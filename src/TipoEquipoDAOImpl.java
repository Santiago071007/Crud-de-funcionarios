import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipoEquipoDAOImpl implements TipoEquipoDAO {

    private Connection conexion;

    public TipoEquipoDAOImpl(Connection conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<TipoEquipo> listar() {

        List<TipoEquipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM tipo_equipo";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoEquipo t = new TipoEquipo();
                t.setId(rs.getInt("id"));
                t.setNombre(rs.getString("nombre"));
                lista.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void insertar(TipoEquipo t) throws Exception {

        String sql = "INSERT INTO tipo_equipo(nombre) VALUES (?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, t.getNombre());
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(TipoEquipo t) throws Exception {

        String sql = "UPDATE tipo_equipo SET nombre=? WHERE id=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, t.getNombre());
            ps.setInt(2, t.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws Exception {

        String sql = "DELETE FROM tipo_equipo WHERE id=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}