import java.util.List;

public class MarcaService {

    private MarcaDAO dao;

    public MarcaService(MarcaDAO dao) {
        this.dao = dao;
    }

    private Funcionario validar(String token) {
        Funcionario u = TokenService.validar(token);
        if (u == null) throw new RuntimeException("Token inválido");
        return u;
    }

    private void soloAdmin(Funcionario u) {
        if (!u.getRol().equals("administrador")) {
            throw new RuntimeException("Solo admin");
        }
    }

    public void crear(String token, Marca m) throws Exception {
        Funcionario u = validar(token);
        soloAdmin(u);
        dao.insertar(m);
    }

    public List<Marca> listar(String token) {
        validar(token);
        return dao.listar();
    }

    public void actualizar(String token, Marca m) throws Exception {
        Funcionario u = validar(token);
        soloAdmin(u);
        dao.actualizar(m);
    }

    public void eliminar(String token, int id) throws Exception {
        Funcionario u = validar(token);
        soloAdmin(u);
        dao.eliminar(id);
    }
}