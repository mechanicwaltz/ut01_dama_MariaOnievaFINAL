# Club DAMA Sports - Proyecto

Resumen
-------
Aplicación de escritorio (Java/JavaFX) para gestionar un club deportivo con las entidades: socios, pistas y reservas.
Permite dar de alta/baja socios, crear/cancelar reservas, gestionar la disponibilidad de pistas y persistir los datos en varios formatos (binario, texto, XML).

Estructura del proyecto
-----------------------
- `src/modelo` - Clases del modelo (POJOs) y excepciones de validación.
- `src/servicio` - Lógica de negocio central (gestión de arrays en memoria y persistencia).
- `src/vista` - Aplicación JavaFX y vistas (formularios y dashboard).
- `datos/` - Ficheros de persistencia (binario, txt, xml). Los ficheros se crean/leyen por `ClubDeportivo`.

Clases y responsabilidades (resumen)
------------------------------------
- modelo.IdObligatorioException
  - Excepción usada por constructores cuando falta un id obligatorio.

- modelo.Socio
  - Representa un socio del club con campos: idSocio (inmutable), dni, nombre, apellidos, telefono, email.
  - Valida `idSocio` en el constructor y valida formato de `telefono`/`email` en los setters.

- modelo.Pista
  - Representa una pista con idPista (inmutable), deporte, descripcion y disponible (boolean).
  - El cambio de disponibilidad debe respetar las reglas del servicio (p. ej. no deshabilitar con reservas futuras).

- modelo.Reserva
  - Representa una reserva con idReserva, idSocio, idPista, fecha, horaInicio, duracionMin y precio.
  - El constructor valida campos obligatorios y restricciones básicas (duración > 0, precio >= 0).

- servicio.ClubDeportivo
  - Servicio central que mantiene listas en memoria (`socios`, `pistas`, `reservas`).
  - Operaciones principales:
    - `altaSocio`, `bajaSocio` (baja valida que no existan reservas futuras).
    - `altaPista`, `cambiarDisponibilidadPista` (comprobar reservas futuras antes de deshabilitar).
    - `crearReserva`, `cancelarReserva`, `validarReserva` (revisa existencia de socio/pista, disponibilidad, solapamientos y fecha futura).
  - Persistencia: guarda y carga datos en/desde `datos/` en formatos binario, texto y XML. Prioriza binario -> XML -> texto al cargar.

- vista.MainApp
  - Punto de entrada JavaFX, mantiene `ObservableList` compartidas para sincronizar las vistas y construye el menú principal.
  - Proporciona utilidades UI: `refreshLists`, `updateStatus`, `showInfo` y `showError`.

- vista.views.* (vistas)
  - `SocioFormView`, `PistaFormView`, `ReservaFormView` — formularios para crear entidades.
  - `BajaSocioView`, `CambiarDisponibilidadView`, `CancelarReservaView` — acciones de negocio (baja, cambiar disponibilidad y cancelar reserva).
  - `DashboardView` — vista resumen con tablas de socios, pistas y reservas.


Pruebas de funcionamiento: 
<img width="1192" height="831" alt="image" src="https://github.com/user-attachments/assets/18d6585a-dc26-4ac9-806c-2e5934cfa892" />
<img width="1198" height="833" alt="image" src="https://github.com/user-attachments/assets/68d679bd-a3f4-4842-a9f7-ae971d7bbc3c" />
<img width="1195" height="829" alt="image" src="https://github.com/user-attachments/assets/cb5834e0-397e-4acf-9520-1a8c2fc1473a" />
<img width="1198" height="835" alt="image" src="https://github.com/user-attachments/assets/42a856c7-5bb9-4296-96c3-4956b43cacf1" />
<img width="1202" height="834" alt="image" src="https://github.com/user-attachments/assets/bae248e7-65d5-4076-90c4-0f98a1d123a3" />
<img width="1194" height="824" alt="image" src="https://github.com/user-attachments/assets/dbf3351f-d564-4280-9626-8548bc5ef854" />







