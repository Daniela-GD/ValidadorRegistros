
public class ValidadorRegistros {

    // Método para validar los registros
    public static String validar(RegistroSensor registro) {

        String errores = "";

        // 1. Verificar que el registro exista
        if (registro == null) {
            return "Error: El registro está vacío.";
        }

        // 2. Validar identificador
        if (registro.getId() <= 0) {
            errores += "ID inválido. ";
        }

        // 3. Validar temperatura
        if (!Double.isFinite(registro.getTemperatura()) ||
                registro.getTemperatura() < -50 ||
                registro.getTemperatura() > 60) {

            errores += "Temperatura fuera de rango. ";
        }

        // 4. Validar humedad
        if (!Double.isFinite(registro.getHumedad()) ||
                registro.getHumedad() < 0 ||
                registro.getHumedad() > 100) {

            errores += "Humedad fuera de rango. ";
        }

        // 5. Validar estado del sensor
        if (!registro.isActivo()) {
            errores += "El sensor está inactivo. ";
        }

        // 6. Validar calidad
        char calidad = registro.getCalidad();

        if (calidad != 'A' &&
                calidad != 'B' &&
                calidad != 'C') {

            errores += "Calidad inválida. ";
        }

        // 7. Validar ubicación
        if (registro.getUbicacion() == null ||
                registro.getUbicacion().trim().isEmpty()) {

            errores += "Falta la ubicación. ";
        }

        // 8. Validar fecha y hora
        if (registro.getFechaHora() == null) {
            errores += "Falta la fecha y hora. ";
        }

        // 9. Mostrar resultado
        if (errores.isEmpty()) {
            return "REGISTRO VÁLIDO";
        }

        return "REGISTRO INVÁLIDO: " + errores;
    }
}
