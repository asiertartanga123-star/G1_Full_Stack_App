package modelo;

/**
 * Servicio de autenticación.
 * <p>
 * El tipo de usuario lo da la clase devuelta: {@code Administrador},
 * {@code Administrativo} o {@code Veterinario} (subtipos de {@code Empleado}).
 * No existe ningún atributo "rol".
 * <p>
 * IMPORTANTE: esta versión solo tiene un administrador de prueba para poder
 * ver la ventana. Sustituir por una consulta Hibernate a Empleado por usuario
 * (devuelve ya el subtipo correcto), comparar el hash de la contraseña y
 * registrar la operación en el log. Ejemplo de consulta:
 * <pre>
 * session.createQuery("from Empleado e where e.usuario = :u", Empleado.class)
 *        .setParameter("u", usuario).uniqueResult();
 * </pre>
 */
public class AuthService {

    /**
     * Valida usuario y contraseña.
     *
     * @return el empleado autenticado, en su subtipo
     * @throws AuthException si las credenciales no son válidas o no hay conexión
     */
    public Empleado autenticar(String usuario, String contrasena) throws AuthException {
        // TODO: consulta Hibernate + log de la operación.
        if ("admin".equals(usuario) && "admin".equals(contrasena)) {
            return new Administrador(1, "Admin", "Prueba", "admin@tolotolopet.com",
                    "admin", "admin", "600000000", "Donostia", "2000-01-01", "123456");
        }
        throw new AuthException(AuthException.Motivo.CREDENCIALES);
    }

    /**
     * Comprueba el código 2FA del administrador contra su atributo af2.
     *
     * @param admin  administrador que intenta entrar
     * @param codigo código de 6 dígitos introducido
     * @throws AuthException si el código es erróneo
     */
    public void verificarCodigo2fa(Administrador admin, String codigo) throws AuthException {
        // TODO: si af2 pasa a ser un secreto TOTP, validar el código con una librería TOTP.
        if (!codigo.equals(admin.getAf2())) {
            throw new AuthException(AuthException.Motivo.CODIGO_2FA);
        }
    }
}