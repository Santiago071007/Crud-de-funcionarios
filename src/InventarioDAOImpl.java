import java.sql.*;
import java.util.*;

public class InventarioDAOImpl implements InventarioDAO {

    private Connection conn;

    public InventarioDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Inventario> listar() {

        List<Inventario> lista = new ArrayList<>();

        try {

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM inventario");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Inventario i = new Inventario();

                i.setId(rs.getInt("id"));
                i.setNombre(rs.getString("nombre"));
                i.setEstado(rs.getString("estado"));

                lista.add(i);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void insertar(Inventario i) throws Exception {

        String sql = "INSERT INTO inventario(nombre, estado) VALUES (?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, i.getNombre());
        ps.setString(2, i.getEstado());

        ps.executeUpdate();
    }

    @Override
    public void actualizar(Inventario i) throws Exception {

        String sql = "UPDATE inventario SET nombre=?, estado=? WHERE id=?";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, i.getNombre());
        ps.setString(2, i.getEstado());
        ps.setInt(3, i.getId());

        ps.executeUpdate();
    }

    @Override
    public void eliminar(int id) throws Exception {

        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM inventario WHERE id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();
    }
}