package modelo;

import java.io.Serializable;

/**
 * Representa un socio del club con datos personales básicos.
 *
 * Notas de validación:
 * - idSocio es obligatorio e inmutable.
 * - telefono y email se validan en los setters; el campo puede quedar vacío.
 */
@SuppressWarnings({"unused"})
public class Socio implements Serializable {
    private final String idSocio; // único, inmutable
    private String dni;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;

    /**
     * Crea un nuevo socio. El idSocio es obligatorio y se valida lanzando
     * IdObligatorioException si no está presente.
     *
     * @param idSocio identificador único del socio (no nulo/no vacío)
     * @param dni documento nacional de identidad (opcional)
     * @param nombre nombre del socio (opcional)
     * @param apellidos apellidos del socio (opcional)
     * @param telefono teléfono (se valida mediante setTelefono)
     * @param email correo electrónico (se valida mediante setEmail)
     * @throws IdObligatorioException si idSocio es nulo o vacío
     */
    public Socio(String idSocio, String dni, String nombre, String apellidos, String telefono, String email) throws IdObligatorioException {
        if (idSocio==null ||idSocio.isEmpty()){
            throw new IdObligatorioException("El id del socio no puede ser vacío");
        }

        this.idSocio = idSocio;
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        setTelefono(telefono); // usar el setter para validar
        setEmail(email); // validar email
    }

    /**
     * Obtiene el identificador del socio. Es inmutable.
     *
     * @return idSocio
     */
    public String getIdSocio() {
        return idSocio;
    }

    /**
     * Obtiene el DNI del socio.
     *
     * @return dni o null si no está establecido
     */
    public String getDni() {
        return dni;
    }

    /**
     * Establece/actualiza el DNI del socio.
     *
     * @param dni nuevo DNI
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Obtiene el nombre del socio.
     *
     * @return nombre o null si no está establecido
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece/actualiza el nombre del socio.
     *
     * @param nombre nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene los apellidos del socio.
     *
     * @return apellidos o null si no está establecido
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Establece/actualiza los apellidos del socio.
     *
     * @param apellidos nuevos apellidos
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * Obtiene el teléfono del socio.
     *
     * @return teléfono o null si no está establecido
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Establece el número de teléfono del socio.
     *
     * Validaciones:
     * - Se permite vacío.
     * - Debe contener solo dígitos, espacios, guiones y un '+' opcional al inicio.
     *
     * @param telefono El número de teléfono a establecer.
     * @throws IllegalArgumentException Si el formato del teléfono es inválido.
     */
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            this.telefono = telefono; // permitido vacío
            return;
        }
        // permitir dígitos, espacios, guiones y signo + al inicio
        String t = telefono.trim();
        if (!t.matches("\\+?[0-9\\- ]+")) {
            throw new IllegalArgumentException("Teléfono inválido: solo se permiten dígitos, espacios, guiones y un '+' opcional al inicio");
        }
        this.telefono = telefono;
    }

    /**
     * Obtiene el correo electrónico del socio.
     *
     * @return email o null si no está establecido
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el correo electrónico del socio.
     *
     * Validaciones:
     * - Se permite vacío.
     * - Debe seguir el formato básico: algo@algo.algo (sin espacios).
     *
     * @param email El correo electrónico a establecer.
     * @throws IllegalArgumentException Si el formato del email es inválido.
     */
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            this.email = email; // permitido vacío
            return;
        }
        String e = email.trim();
        // regex simple: algo@algo.algo (sin espacios)
        if (!e.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Email inválido");
        }
        this.email = email;
    }

    /**
     * Helper que permite establecer el email sin lanzar excepción (uso interno).
     *
     * @param email correo a asignar sin validación
     */
    public void setEmailNoThrow(String email) {
        // helper si se necesita asignar sin validar (uso interno)
        this.email = email;
    }
}
