import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TokenService {

    // Guarda token -> usuario
    private static Map<String, Funcionario> tokens = new HashMap<>();

    // Genera un token cuando el login es correcto
    public static String generarToken(Funcionario usuario) {

        String token = UUID.randomUUID().toString();

        tokens.put(token, usuario);

        return token;
    }

    // Valida si el token existe y devuelve el usuario
    public static Funcionario validar(String token) {

        return tokens.get(token);
    }

    // Elimina token (logout opcional)
    public static void eliminar(String token) {

        tokens.remove(token);
    }
}