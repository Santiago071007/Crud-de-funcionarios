import java.util.List;

public class InventarioService {

    private InventarioDAO dao;

    public InventarioService(InventarioDAO dao) {
        this.dao = dao;
    }

    private Funcionario validarToken(String token) {

        Funcionario user = TokenService.validar(token);

        if (user == null) {
            throw new RuntimeException("Token inválido");
        }

        return user;
    }

    public void crear(String token, Inventario i) throws Exception {

        Funcionario user = validarToken(token);

        if (!user.getRol().equals("administrador")) {
            throw new RuntimeException("Solo admin puede crear");
        }

        dao.insertar(i);
    }

    public List<Inventario> listar(String token) {

        validarToken(token);

        return dao.listar();
    }

    public void actualizar(String token, Inventario i) throws Exception {

        Funcionario user = validarToken(token);

        if (!user.getRol().equals("administrador")) {
            throw new RuntimeException("Solo admin puede actualizar");
        }

        dao.actualizar(i);
    }

    public void eliminar(String token, int id) throws Exception {

        Funcionario user = validarToken(token);

        if (!user.getRol().equals("administrador")) {
            throw new RuntimeException("Solo admin puede eliminar");
        }

        dao.eliminar(id);
    }
}