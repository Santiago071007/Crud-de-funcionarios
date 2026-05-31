import java.util.List;

public interface InventarioDAO {

    List<Inventario> listar();

    void insertar(Inventario i) throws Exception;

    void actualizar(Inventario i) throws Exception;

    void eliminar(int id) throws Exception;
}
