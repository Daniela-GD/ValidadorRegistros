# Validador de Registros y Modelado de Entidades

## 1. Descripción del proyecto

El proyecto consiste en desarrollar un programa en Java que permite gestionar y validar registros de sensores ambientales.

Su objetivo es comprobar que los datos almacenados cumplan con determinadas condiciones, como rangos de temperatura, humedad, identificación del sensor, estado, calidad, ubicación y fecha.

También permite demostrar el uso de tipos de datos primitivos, clases, objetos y arreglos en Java.

## 2. Objetivo general

Desarrollar un programa que permita almacenar diferentes registros de sensores ambientales y validar su información mediante reglas establecidas, identificando datos correctos e incorrectos.

## 3. Flujo del programa

El programa sigue el siguiente flujo:

1. Se inicia la aplicación desde la clase Main.
2. Se crea un arreglo con capacidad para cuatro registros.
3. Se generan cuatro objetos de tipo RegistroSensor.
4. Cada objeto almacena información mediante tipos primitivos y objetos.
5. Se recorre el arreglo utilizando un ciclo for.
6. Cada registro se envía a la clase ValidadorRegistros.
7. Se comprueban las condiciones establecidas para cada atributo.
8. Se determina si el registro es válido o inválido.
9. Se muestra el resultado de cada registro.
10. Se contabilizan los registros válidos e inválidos.
11. Finalmente, se presenta un resumen de los resultados.

## 4. Descripción de las clases

### RegistroSensor.java

Representa la entidad del sensor ambiental. Contiene los siguientes atributos:

- ID.
- Temperatura.
- Humedad.
- Estado del sensor.
- Calidad.
- Ubicación.
- Fecha y hora.

También contiene un constructor, métodos getters y un método para mostrar la información del registro.

### ValidadorRegistros.java

Contiene el método validar(), encargado de comprobar que los registros cumplan con las reglas establecidas.

Identifica errores como temperaturas fuera de rango, humedad incorrecta, identificadores negativos, sensores inactivos, calidad inválida y datos faltantes.

### Main.java

Es la clase principal del proyecto. Se encarga de crear los registros, almacenarlos en un arreglo, ejecutar las validaciones y mostrar los resultados.

## 5. Tipos de datos utilizados

| Tipo de dato | Memoria | Rango o capacidad | Aplicación |
|---|---|---|---|
| int | 4 bytes | -2,147,483,648 a 2,147,483,647 | Identificador |
| double | 8 bytes | Aproximadamente ±1.7976931348623157 × 10³⁰⁸ | Temperatura y humedad |
| boolean | No especificado por Java | true / false | Estado |
| char | 2 bytes | 0 a 65,535 | Calidad |
| String | Variable | Depende de su contenido | Ubicación |
| LocalDateTime | Variable | Fecha y hora | Marca de tiempo |

Nota: Los tamaños de los tipos primitivos corresponden a las especificaciones de Java, excepto boolean, cuya representación física no tiene un tamaño definido por el lenguaje. Los objetos requieren memoria adicional según su implementación en la JVM.

### Justificación de los tipos de datos

- int: se utiliza porque el identificador es un número entero.
- double: permite representar temperaturas y porcentajes con decimales.
- boolean: representa el estado activo o inactivo del sensor.
- char: almacena una letra para clasificar la calidad.
- String: permite guardar información textual como la ubicación.
- LocalDateTime: permite representar la fecha y hora de cada registro.

## 6. Reglas de validación

El programa aplica las siguientes condiciones:

1. El identificador debe ser mayor que cero.
2. La temperatura debe estar entre -50 y 60 grados Celsius.
3. La humedad debe estar entre 0 y 100 por ciento.
4. El sensor debe encontrarse activo.
5. La calidad debe ser A, B o C.
6. La ubicación no debe estar vacía.
7. La fecha y hora no deben ser nulas.
8. Los valores numéricos deben ser finitos.

## 7. Casos de prueba

Se realizaron cuatro pruebas para comprobar el funcionamiento del programa.

| Caso | Entrada | Resultado esperado |
|---|---|---|
| 1 | ID 101, temperatura 25.5, humedad 65, activo y calidad A | Válido |
| 2 | Temperatura 85 | Inválido |
| 3 | ID -5, humedad 120, sensor inactivo, calidad X y ubicación vacía | Inválido |
| 4 | ID 104, temperatura 18.5, humedad 70, activo y calidad C | Válido |

### Resultados obtenidos

- Total de registros: 4.
- Registros válidos: 2.
- Registros inválidos: 2.

Las pruebas demuestran que el programa identifica correctamente los registros que cumplen las condiciones y aquellos que contienen información incorrecta.

## 8. Propiedades fundamentales de los algoritmos

### Precisión o definición

Los métodos cuentan con instrucciones claras y condiciones específicas para realizar las validaciones de cada atributo.

### Finitud

El ciclo for recorre una cantidad determinada de registros y termina al llegar al final del arreglo.

### Entrada y salida

El método validar() recibe un objeto de tipo RegistroSensor, procesa sus atributos y devuelve un mensaje que indica si el registro es válido o contiene errores.

## 9. Cómo ejecutar el programa

Para ejecutar el proyecto se deben seguir estos pasos:

1. Descargar o clonar el repositorio de GitHub.
2. Abrir el proyecto en IntelliJ IDEA.
3. Verificar que se encuentre instalado Java JDK 17 o superior.
4. Abrir la carpeta src.
5. Localizar el archivo Main.java.
6. Ejecutar el método main.
7. Consultar los resultados en la consola de IntelliJ IDEA.

## 10. Resultados esperados

Al ejecutar el programa se mostrarán cuatro registros de sensores ambientales.

Dos registros serán aceptados porque cumplen con las condiciones establecidas.

Los otros dos serán rechazados porque contienen datos fuera de rango o información incorrecta.

Al finalizar se mostrará un resumen con el total de registros, la cantidad de registros válidos y la cantidad de registros inválidos.

## 11. Estructura del proyecto

ValidadorRegistros/

- src/
    - RegistroSensor.java
    - ValidadorRegistros.java
    - Main.java
- README.md

## 12. Conclusión

El proyecto nos ayuda a entender la importancia de saber el funcionamiento de cada dato dentro de Java, como tambien las clases, objetos y arreglos para mejor organización de la información. Reforzando los conocimientos adquiridos dentro de la materia.