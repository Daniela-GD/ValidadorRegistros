
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // 1. Crear un arreglo para almacenar 4 registros
        RegistroSensor[] registros = new RegistroSensor[4];

        // 2. Crear los registros de prueba

        // Registro 1: Datos correctos
        registros[0] = new RegistroSensor(
                101, 25.5, 65.0, true, 'A',
                "Jardin",
                LocalDateTime.of(2026, 12, 1, 10, 30)
        );

        // Registro 2: Temperatura fuera de rango
        registros[1] = new RegistroSensor(
                102, 85.0, 50.0, true, 'B',
                "Cocina",
                LocalDateTime.of(2026, 12, 1, 11, 0)
        );

        // Registro 3: Varios datos incorrectos
        registros[2] = new RegistroSensor(
                -5, 20.0, 120.0, false, 'X',
                "",
                LocalDateTime.of(2026, 12, 1, 12, 0)
        );

        // Registro 4: Datos correctos
        registros[3] = new RegistroSensor(
                104, 18.5, 70.0, true, 'C',
                "Patio",
                LocalDateTime.of(2026, 12, 1, 13, 0)
        );

        // 3. Contadores
        int validos = 0;
        int invalidos = 0;

        System.out.println("======================================");
        System.out.println("     VALIDADOR DE REGISTROS");
        System.out.println("======================================");

        // 4. Recorrer el arreglo
        for (int i = 0; i < registros.length; i++) {

            System.out.println("\n--------------------------------------");
            System.out.println("REGISTRO NUMERO: " + (i + 1));
            System.out.println("--------------------------------------");

            // Mostrar información
            registros[i].mostrarRegistro();

            // Validar registro
            String resultado =
                    ValidadorRegistros.validar(registros[i]);

            System.out.println("Resultado: " + resultado);

            // 5. Contabilizar resultados
            if (resultado.equals("REGISTRO VÁLIDO")) {
                validos++;
            } else {
                invalidos++;
            }
        }

        // 6. Mostrar resumen final
        System.out.println("\n======================================");
        System.out.println("       RESUMEN DE VALIDACION");
        System.out.println("======================================");

        System.out.println("Total de registros: " + registros.length);
        System.out.println("Registros validos: " + validos);
        System.out.println("Registros invalidos: " + invalidos);

        System.out.println("======================================");
    }
}
