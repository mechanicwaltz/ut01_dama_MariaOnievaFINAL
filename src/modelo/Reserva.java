package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Modelo que representa una reserva de una pista por parte de un socio.
 *
 * Invariantes importantes:
 * - idReserva, idSocio e idPista son obligatorios y se esperan no nulos.
 * - fecha y hora de inicio deben estar presentes para reservas concretas.
 * - duracionMin debe ser mayor que 0 y precio >= 0.
 */
public class Reserva implements Serializable {
    private final String idReserva; // único, inmutable
    private final String idSocio;
    private final String idPista;
    private  LocalDate fecha;
    private  LocalTime horaInicio;
    private int duracionMin; // > 0
    private double precio;

    /**
     * Constructor que valida los campos obligatorios mediante IdObligatorioException.
     *
     * @param idReserva identificador único de la reserva (no nulo/no vacío)
     * @param idSocio identificador del socio que realiza la reserva
     * @param idPista identificador de la pista reservada
     * @param fecha fecha de la reserva (no nula)
     * @param horaInicio hora inicial de la reserva (no nula)
     * @param duracionMin duración en minutos (>0)
     * @param precio precio de la reserva (>=0)
     * @throws IdObligatorioException si alguna validación de campos obligatorios falla
     */
    public Reserva(String idReserva, String idSocio, String idPista, LocalDate fecha, LocalTime horaInicio, int duracionMin, double precio) throws IdObligatorioException {
        if (idReserva == null || idReserva.isBlank()) throw new IdObligatorioException("idReserva obligatorio");
        if (idSocio == null || idSocio.isBlank()) throw new IdObligatorioException("idSocio obligatorio");
        if (idPista == null || idPista.isBlank()) throw new IdObligatorioException("idPista obligatorio");
        if (fecha == null) throw new IdObligatorioException("fecha obligatoria");
        if (horaInicio == null) throw new IdObligatorioException("horaInicio obligatoria");
        if (duracionMin <= 0) throw new IdObligatorioException("duración debe ser > 0");
        if (precio < 0) throw new IdObligatorioException("precio debe ser >= 0");

        this.idReserva = idReserva;
        this.idSocio = idSocio;
        this.idPista = idPista;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracionMin = duracionMin;
        this.precio = precio;
    }

    /**
     * Obtiene el id de reserva (inmutable).
     * @return idReserva
     */
    public String getIdReserva() { return idReserva; }

    /**
     * Obtiene el id del socio que hizo la reserva.
     * @return idSocio
     */
    public String getIdSocio() { return idSocio; }

    /**
     * Obtiene el id de la pista reservada.
     * @return idPista
     */
    public String getIdPista() { return idPista; }

    /**
     * Obtiene la fecha de la reserva.
     * @return fecha (puede ser null si se creó sin fecha)
     */
    public LocalDate getFecha() { return fecha; }

    /**
     * Establece la fecha de la reserva.
     * @param fecha nueva fecha
     */
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    /**
     * Obtiene la hora de inicio de la reserva.
     * @return horaInicio (puede ser null)
     */
    public LocalTime getHoraInicio() { return horaInicio; }

    /**
     * Establece la hora de inicio de la reserva.
     * @param horaInicio nueva hora de inicio
     */
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    /**
     * Obtiene la duración en minutos de la reserva.
     * @return duracionMin
     */
    public int getDuracionMin() { return duracionMin; }

    /**
     * Establece la duración en minutos de la reserva. No valida aquí valores; la validación de negocio
     * se realiza en ClubDeportivo.validarReserva.
     * @param duracionMin minutos
     */
    public void setDuracionMin(int duracionMin) { this.duracionMin = duracionMin; }

    /**
     * Obtiene el precio asociado a la reserva.
     * @return precio
     */
    public double getPrecio() { return precio; }

    /**
     * Establece el precio de la reserva.
     * @param precio nuevo precio
     */
    public void setPrecio(double precio) { this.precio = precio; }
}
