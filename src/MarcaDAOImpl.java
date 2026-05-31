import java.sql.*;
import java.util.*;

public class MarcaDAOImpl implements MarcaDAO {

    private Connection conn;

    public MarcaDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<Marca> listar() {

        List<Marca> lista = new ArrayList<>();

        try {

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM marca");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Marca m = new Marca();
                m.setId(rs.getInt("id"));
                m.setNombre(rs.getString("nombre"));

                lista.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void insertar(Marca m) throws Exception {

        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO marca(nombre) VALUES (?)"
        );

        ps.setString(1, m.getNombre());
        ps.executeUpdate();
    }

    @Override
    public void actualizar(Marca m) throws Exception {

        PreparedStatement ps = conn.prepareStatement(
            "UPDATE marca SET nombre=? WHERE id=?"
        );

        ps.setString(1, m.getNombre());
        ps.setInt(2, m.getId());

        ps.executeUpdate();
    }

    @Override
    public void eliminar(int id) throws Exception {

        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM marca WHERE id=?"
        );

        ps.setInt(1, id);
        ps.executeUpdate();
    }
}