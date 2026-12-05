package pe.hotel;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReservaHabitacionServiceTest {

    private final ReservaHabitacionService service = new ReservaHabitacionService();

    @Test
    @DisplayName("Test 1: Registrar habitación exitosamente con datos válidos")
    void test1RegistroExitoso() {
        String resultado = service.registrarHabitacion(
                "101",
                "Edward",
                LocalDate.now().plusDays(1)
        );
        assertEquals("El registro ha sido exitoso", resultado);
    }
    @Test
    @DisplayName("Test 2: Rechazar registro cuando hay campos en blanco")
    void test2CamposEnBlanco() {
        String resultado = service.registrarHabitacion("", "Edward", LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
    @Test
    @DisplayName("Test 3: Rechazar número de habitación inválido")
    void test3HabitacionInvalida() {
        String resultado = service.registrarHabitacion("405", "Edward", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
    }
    @Test
    @DisplayName("Test 4: Rechazar nombre de cliente con menos de 4 caracteres alfabéticos")
    void test4NombreClienteInvalido() {
        String resultado = service.registrarHabitacion("204", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }
    @Test
    @DisplayName("Test 5: Rechazar fecha de reserva igual o anterior a la fecha actual")
    void test5FechaReservaInvalida() {
        String resultado = service.registrarHabitacion("305", "Edward", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
    }
}