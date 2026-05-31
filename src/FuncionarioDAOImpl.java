import java.sql.*;
import java.util.*;

public class FuncionarioDAOImpl implements FuncionarioDAO {

    private Connection conexion;

    public FuncionarioDAOImpl(Connection conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionario";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Funcionario f = new Funcionario();

                f.setId(rs.getInt("id"));
                f.setNombre(rs.getString("nombre"));
                f.setApellido(rs.getString("apellido"));
                f.setCorreo(rs.getString("correo"));
                f.setTelefono(rs.getString("telefono"));
                f.setIdCargo(rs.getInt("id_cargo"));
                f.setIdDepartamento(rs.getInt("id_departamento"));

                f.setPassword(rs.getString("password"));
                f.setRol(rs.getString("rol"));

                lista.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void insertar(Funcionario f) throws Exception {

        String sql = "INSERT INTO funcionario(nombre, apellido, correo, telefono, id_cargo, id_departamento, password, rol) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, f.getNombre());
            ps.setString(2, f.getApellido());
            ps.setString(3, f.getCorreo());
            ps.setString(4, f.getTelefono());
            ps.setInt(5, f.getIdCargo());
            ps.setInt(6, f.getIdDepartamento());

            // 🔐 ENCRIPTACIÓN
            String passwordEncriptada = PasswordUtil.encriptar(f.getPassword());
            ps.setString(7, passwordEncriptada);

            ps.setString(8, f.getRol());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al insertar funcionario", e);
        }
    }

    @Override
    public void actualizar(Funcionario f) throws Exception {

        String sql = "UPDATE funcionario SET nombre=?, apellido=?, correo=?, telefono=?, id_cargo=?, id_departamento=?, password=?, rol=? WHERE id=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, f.getNombre());
            ps.setString(2, f.getApellido());
            ps.setString(3, f.getCorreo());
            ps.setString(4, f.getTelefono());
            ps.setInt(5, f.getIdCargo());
            ps.setInt(6, f.getIdDepartamento());

            // 🔐 ENCRIPTACIÓN
            String passwordEncriptada = PasswordUtil.encriptar(f.getPassword());
            ps.setString(7, passwordEncriptada);

            ps.setString(8, f.getRol());
            ps.setInt(9, f.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new Exception("Error al actualizar funcionario", e);
        }
    }

    @Override
    public void eliminar(int id) throws Exception {

        String sql = "DELETE FROM funcionario WHERE id=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new Exception("Error al eliminar funcionario", e);
        }
    }

    @Override
    public Funcionario buscarPorCorreo(String correo) {

        String sql = "SELECT * FROM funcionario WHERE correo=?";

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, correo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Funcionario f = new Funcionario();

                f.setId(rs.getInt("id"));
                f.setNombre(rs.getString("nombre"));
                f.setApellido(rs.getString("apellido"));
                f.setCorreo(rs.getString("correo"));
                f.setTelefono(rs.getString("telefono"));
                f.setIdCargo(rs.getInt("id_cargo"));
                f.setIdDepartamento(rs.getInt("id_departamento"));
                f.setPassword(rs.getString("password"));
                f.setRol(rs.getString("rol"));

                return f;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public Funcionario login(String correo, String password) {

        Funcionario f = buscarPorCorreo(correo);

        if (f != null &&
                PasswordUtil.verificar(password, f.getPassword())) {

            return f;
        }

        return null;
    }
}