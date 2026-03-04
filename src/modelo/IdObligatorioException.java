package modelo;

/**
 * Excepción que se lanza cuando un identificador obligatorio no está presente
 * o es inválido al crear objetos del modelo (por ejemplo, idSocio o idReserva).
 * Esta excepción se utiliza para señalar errores de validación en constructores.
 */
public class IdObligatorioException extends Exception {
    public IdObligatorioException(String msg) {
        super(msg);
    }
}
