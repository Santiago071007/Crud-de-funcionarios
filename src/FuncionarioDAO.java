import java.util.List;

public interface FuncionarioDAO {

    List<Funcionario> listar();

    void insertar(Funcionario f) throws Exception;

    void actualizar(Funcionario f) throws Exception;

    void eliminar(int id) throws Exception;

    Funcionario buscarPorCorreo(String correo);

    Funcionario login(String correo, String password);
}