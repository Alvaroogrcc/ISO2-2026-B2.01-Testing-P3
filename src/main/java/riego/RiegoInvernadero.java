/**
 * Paso 1 Implementacion (Abraham/Raul)
 */

package riego;

public class RiegoInvernadero {

    public static String recomendarRiego(double humedad, double temperatura, boolean previsionLluvia, int hora) {

        if (humedad < 0 || humedad > 100 || hora < 0 || hora > 23) {
            return "error";
        }

        boolean enFranjaInsolacion = (hora >= 12 && hora < 16);

        if (humedad < 10 && enFranjaInsolacion) {
            return "Riego Critico";
        }
        if (humedad > 60 && temperatura < 5) {
            return "Drenaje de Emergencia";
        }
        if (humedad < 40 && previsionLluvia) {
            return "No Regar";
        }
        if (enFranjaInsolacion) {
            return "Posponer Riego";
        }
        if (humedad < 20 && temperatura > 25 && !previsionLluvia) {
            return "Riego Intenso";
        }
        if (humedad >= 20 && humedad <= 40 && temperatura > 25 && !previsionLluvia) {
            return "Riego Ligero";
        }
        return "Sin Accion";
    }
}
