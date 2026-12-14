/**
 * Paso 3 - Implementacion JUnit (Alvaro/Marcelino)
 */
package riego;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * Casos de prueba extraidos de {@code DisenoPruebas.md}:
 * apartado 6 (each use), 7 (pairwise), 8 (cobertura de decisiones) y 9 (MC/DC).
 */
@DisplayName("RiegoInvernadero.recomendarRiego - DisenoPruebas.md")
class RiegoInvernaderoTest {

    private static final String ERROR = "error";
    private static final String CRITICO = "Riego Critico";
    private static final String DRENAJE = "Drenaje de Emergencia";
    private static final String NO_REGAR = "No Regar";
    private static final String POSPONER = "Posponer Riego";
    private static final String INTENSO = "Riego Intenso";
    private static final String LIGERO = "Riego Ligero";
    // El diseno escribe "Sin Acción" (con tilde); la implementacion devuelve "Sin Accion".
    private static final String SIN_ACCION = "Sin Accion";

    @ParameterizedTest(name = "[{index}] hum={0}, temp={1}, lluvia={2}, hora={3} => {4}")
    @MethodSource("casosEachUse")
    @DisplayName("Apartado 6 - Each use (21 casos)")
    void eachUse(double humedad, double temperatura, boolean previsionLluvia, int hora, String esperado) {
        assertEquals(esperado, RiegoInvernadero.recomendarRiego(humedad, temperatura, previsionLluvia, hora));
    }

    static Stream<Arguments> casosEachUse() {
        return Stream.of(
                arguments(0.0, -4.0, false, 0, SIN_ACCION),
                arguments(1.0, 4.0, true, 1, NO_REGAR),
                arguments(9.0, 5.0, false, 11, SIN_ACCION),
                arguments(10.0, 15.0, true, 12, NO_REGAR),
                arguments(15.0, 25.0, false, 13, POSPONER),
                arguments(19.0, 26.0, true, 15, NO_REGAR),
                arguments(20.0, 30.0, false, 16, LIGERO),
                arguments(30.0, 999.0, true, 17, NO_REGAR),
                arguments(39.0, -4.0, false, 23, SIN_ACCION),
                arguments(40.0, 4.0, true, 0, SIN_ACCION),
                arguments(41.0, 5.0, false, 1, SIN_ACCION),
                arguments(50.0, 15.0, true, 11, SIN_ACCION),
                arguments(60.0, 25.0, false, 12, POSPONER),
                arguments(61.0, 26.0, true, 13, POSPONER),
                arguments(80.0, 30.0, false, 15, POSPONER),
                arguments(100.0, 999.0, true, 16, SIN_ACCION),
                arguments(-10.0, 15.0, false, -5, ERROR),
                arguments(-1.0, 15.0, false, -1, ERROR),
                arguments(101.0, 15.0, false, 24, ERROR),
                arguments(150.0, 15.0, false, 30, ERROR),
                arguments(999.0, 15.0, false, 999, ERROR));
    }

    @ParameterizedTest(name = "[{index}] hum={0}, temp={1}, lluvia={2}, hora={3} => {4}")
    @MethodSource("casosPairwise")
    @DisplayName("Apartado 7 - Pairwise (35 casos)")
    void pairwise(double humedad, double temperatura, boolean previsionLluvia, int hora, String esperado) {
        assertEquals(esperado, RiegoInvernadero.recomendarRiego(humedad, temperatura, previsionLluvia, hora));
    }

    static Stream<Arguments> casosPairwise() {
        // Tabla del documento: humedad | hora | lluvia | temp -> se reordena a (hum, temp, lluvia, hora).
        return Stream.of(
                arguments(-10.0, -4.0, false, -5, ERROR),
                arguments(-10.0, 15.0, false, 1, ERROR),
                arguments(-10.0, 30.0, false, 13, ERROR),
                arguments(-10.0, -4.0, true, 17, ERROR),
                arguments(-10.0, 15.0, true, 30, ERROR),
                arguments(1.0, 15.0, false, -5, ERROR),
                arguments(1.0, 30.0, false, 1, INTENSO),
                arguments(1.0, -4.0, true, 13, CRITICO),
                arguments(1.0, 15.0, true, 17, NO_REGAR),
                arguments(1.0, 30.0, true, 30, ERROR),
                arguments(15.0, 30.0, false, -5, ERROR),
                arguments(15.0, -4.0, true, 1, NO_REGAR),
                arguments(15.0, 15.0, true, 13, NO_REGAR),
                arguments(15.0, 30.0, true, 17, NO_REGAR),
                arguments(15.0, -4.0, false, 30, ERROR),
                arguments(30.0, -4.0, true, -5, ERROR),
                arguments(30.0, 15.0, true, 1, NO_REGAR),
                arguments(30.0, 30.0, true, 13, NO_REGAR),
                arguments(30.0, -4.0, false, 17, SIN_ACCION),
                arguments(30.0, 15.0, false, 30, ERROR),
                arguments(50.0, 15.0, true, -5, ERROR),
                arguments(50.0, 30.0, true, 1, SIN_ACCION),
                arguments(50.0, -4.0, false, 13, POSPONER),
                arguments(50.0, 15.0, false, 17, SIN_ACCION),
                arguments(50.0, 30.0, false, 30, ERROR),
                arguments(80.0, 30.0, true, -5, ERROR),
                arguments(80.0, -4.0, false, 1, DRENAJE),
                arguments(80.0, 15.0, false, 13, POSPONER),
                arguments(80.0, 30.0, false, 17, SIN_ACCION),
                arguments(80.0, -4.0, true, 30, ERROR),
                arguments(150.0, -4.0, false, -5, ERROR),
                arguments(150.0, 15.0, false, 1, ERROR),
                arguments(150.0, 30.0, false, 13, ERROR),
                arguments(150.0, -4.0, true, 17, ERROR),
                arguments(150.0, 15.0, true, 30, ERROR));
    }

    @ParameterizedTest(name = "[{index}] hum={0}, temp={1}, lluvia={2}, hora={3} => {4}")
    @MethodSource("casosCoberturaDecisiones")
    @DisplayName("Apartado 8 - Cobertura de decisiones (8 casos)")
    void coberturaDeDecisiones(double humedad, double temperatura, boolean previsionLluvia, int hora, String esperado) {
        assertEquals(esperado, RiegoInvernadero.recomendarRiego(humedad, temperatura, previsionLluvia, hora));
    }

    static Stream<Arguments> casosCoberturaDecisiones() {
        // D1=error, D2=Critico, D3=Drenaje, D4=No Regar, D5=Posponer, D6=Intenso, D7=Ligero, todas=F.
        return Stream.of(
                arguments(-1.0, 15.0, false, 1, ERROR),
                arguments(1.0, 15.0, false, 13, CRITICO),
                arguments(80.0, -4.0, false, 1, DRENAJE),
                arguments(30.0, 15.0, true, 1, NO_REGAR),
                arguments(50.0, 15.0, false, 13, POSPONER),
                arguments(15.0, 30.0, false, 1, INTENSO),
                arguments(30.0, 30.0, false, 1, LIGERO),
                arguments(50.0, 15.0, false, 1, SIN_ACCION));
    }

    @ParameterizedTest(name = "[{index}] hum={0}, temp={1}, lluvia={2}, hora={3} => {4}")
    @MethodSource("casosMcdc")
    @DisplayName("Apartado 9 - MC/DC consolidada (16 casos)")
    void mcdc(double humedad, double temperatura, boolean previsionLluvia, int hora, String esperado) {
        assertEquals(esperado, RiegoInvernadero.recomendarRiego(humedad, temperatura, previsionLluvia, hora));
    }

    static Stream<Arguments> casosMcdc() {
        return Stream.of(
                arguments(-1.0, 15.0, false, 1, ERROR),
                arguments(101.0, 15.0, false, 1, ERROR),
                arguments(50.0, 15.0, false, -1, ERROR),
                arguments(50.0, 15.0, false, 24, ERROR),
                arguments(1.0, 15.0, false, 13, CRITICO),
                arguments(1.0, 15.0, false, 1, SIN_ACCION),
                arguments(50.0, 15.0, false, 13, POSPONER),
                arguments(80.0, -4.0, false, 1, DRENAJE),
                arguments(80.0, 15.0, false, 1, SIN_ACCION),
                arguments(50.0, -4.0, false, 17, SIN_ACCION),
                arguments(30.0, 15.0, true, 1, NO_REGAR),
                arguments(30.0, 15.0, false, 1, SIN_ACCION),
                arguments(15.0, 30.0, false, 1, INTENSO),
                arguments(30.0, 30.0, false, 1, LIGERO),
                arguments(50.0, 30.0, false, 1, SIN_ACCION),
                arguments(40.0, 30.0, true, 1, SIN_ACCION));
    }
}
