import java.util.List;

public interface TipoEquipoDAO {

    List<TipoEquipo> listar();

    void insertar(TipoEquipo t) throws Exception;

    void actualizar(TipoEquipo t) throws Exception;

    void eliminar(int id) throws Exception;
}