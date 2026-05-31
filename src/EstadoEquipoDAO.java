import java.util.List;

public interface EstadoEquipoDAO {

    List<EstadoEquipo> listar();

    void insertar(EstadoEquipo e) throws Exception;

    void actualizar(EstadoEquipo e) throws Exception;

    void eliminar(int id) throws Exception;
}