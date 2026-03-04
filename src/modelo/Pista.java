package modelo;

/**
 * Representa una pista disponible en el club.
 * Contiene identificador único, deporte asociado, descripción y estado de disponibilidad.
 */
public class Pista {
    // identificador único de la pista
    private final String idPista;
    // deporte asociado (ej. tenis, pádel)
    private String deporte;
    // descripción libre
    private String descripcion;
    // disponibilidad actual
    private boolean disponible;

    /**
     * Crea una nueva pista con los datos especificados.
     *
     * @param idPista    identificador único de la pista (inmutable)
     * @param deporte     deporte asociado a la pista
     * @param descripcion descripción libre
     * @param disponible  estado de disponibilidad de la pista
     */
    public Pista(String idPista, String deporte, String descripcion, boolean disponible) {
        this.idPista = idPista;
        this.deporte = deporte;
        this.descripcion = descripcion;
        this.disponible = disponible;
    }

    /**
     * Obtiene el identificador único de la pista. Es inmutable después de la creación.
     *
     * @return id de la pista
     */
    public String getIdPista() {
        return idPista;
    }

    /**
     * Obtiene el deporte asociado a la pista (p. ej. "tenis").
     *
     * @return deporte asociado o null si no está definido
     */
    public String getDeporte() {
        return deporte;
    }

    /**
     * Cambia el deporte asociado a la pista.
     *
     * @param deporte nuevo deporte
     */
    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }

    /**
     * Obtiene la descripción libre de la pista.
     *
     * @return descripción o null si no existe
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece/actualiza la descripción de la pista.
     *
     * @param descripcion nueva descripción
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Indica si la pista está disponible para reservas.
     *
     * @return true si disponible, false si no
     */
    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Marca la pista como disponible/no disponible.
     * Nota: la lógica de negocio (ClubDeportivo) puede impedir deshabilitar una pista
     * que tiene reservas futuras; este setter no realiza esa comprobación.
     *
     * @param disponible nuevo estado
     */
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
