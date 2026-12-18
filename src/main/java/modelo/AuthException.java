package modelo;

/**
 * Error producido durante el inicio de sesión.
 */
public class AuthException extends Exception {

    /** Motivos de fallo recogidos en la ficha CU01. */
    public enum Motivo { CREDENCIALES, CODIGO_2FA, SIN_CONEXION }

    private final Motivo motivo;

    /**
     * @param motivo causa del fallo
     */
    public AuthException(Motivo motivo) {
        super(motivo.name());
        this.motivo = motivo;
    }

    /**
     * @return causa del fallo
     */
    public Motivo getMotivo() {
        return motivo;
    }
}
