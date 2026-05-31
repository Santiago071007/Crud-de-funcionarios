public class AuthMiddleware {

    // Valida si el usuario del token es administrador
    public static boolean esAdmin(String token) {

        Funcionario f = TokenService.validar(token);

        return f != null && "administrador".equals(f.getRol());
    }

    // Valida si el usuario del token es docente
    public static boolean esDocente(String token) {

        Funcionario f = TokenService.validar(token);

        return f != null && "docente".equals(f.getRol());
    }

    // Devuelve el usuario del token
    public static Funcionario getUser(String token) {
        return TokenService.validar(token);
    }
}