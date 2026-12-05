package pe.hotel;

import java.time.LocalDate;

public class ReservaHabitacionService {

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.matches("^[1-3]\\d{2}$")) {
            return "Ingrese una habitación valida";
        }
        return "El registro ha sido exitoso";
    }
}