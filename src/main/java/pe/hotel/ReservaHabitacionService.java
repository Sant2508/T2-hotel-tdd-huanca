package pe.hotel;

import java.time.LocalDate;

public class ReservaHabitacionService {

    private static final String REGEX_HABITACION = "^[1-3]\\d{2}$";
    private static final int MIN_LETRAS_NOMBRE = 4;

    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (hayCamposVacios(numeroHabitacion, nombreCliente, fechaReserva)) {
            return "Debe ingresar los datos requeridos";
        }
        if (!esHabitacionValida(numeroHabitacion)) {
            return "Ingrese una habitación valida";
        }
        if (!esNombreValido(nombreCliente)) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!esFechaValida(fechaReserva)) {
            return "Debe ingresar una fecha valida";
        }
        return "El registro ha sido exitoso";
    }

    private boolean hayCamposVacios(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        return numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null;
    }

    private boolean esHabitacionValida(String numeroHabitacion) {
        return numeroHabitacion.matches(REGEX_HABITACION);
    }

    private boolean esNombreValido(String nombreCliente) {
        String soloLetras = nombreCliente.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", "");
        return soloLetras.length() >= MIN_LETRAS_NOMBRE;
    }

    private boolean esFechaValida(LocalDate fechaReserva) {
        return fechaReserva.isAfter(LocalDate.now());
    }
}