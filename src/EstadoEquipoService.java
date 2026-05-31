import java.util.List;

public class EstadoEquipoService {

    private EstadoEquipoDAO dao;

    public EstadoEquipoService(EstadoEquipoDAO dao) {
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

    public void crear(String token, EstadoEquipo e) throws Exception {
        Funcionario u = validar(token);
        soloAdmin(u);
        dao.insertar(e);
    }

    public List<EstadoEquipo> listar(String token) {
        validar(token);
        return dao.listar();
    }

    public void actualizar(String token, EstadoEquipo e) throws Exception {
        Funcionario u = validar(token);
        soloAdmin(u);
        dao.actualizar(e);
    }

    public void eliminar(String token, int id) throws Exception {
        Funcionario u = validar(token);
        soloAdmin(u);
        dao.eliminar(id);
    }
}