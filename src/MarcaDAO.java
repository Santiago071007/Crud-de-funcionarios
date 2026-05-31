import java.util.List;

public interface MarcaDAO {

    List<Marca> listar();

    void insertar(Marca m) throws Exception;

    void actualizar(Marca m) throws Exception;

    void eliminar(int id) throws Exception;
}
