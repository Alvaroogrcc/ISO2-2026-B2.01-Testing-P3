# ISO2-2026-B2.01-Testing-P3

## Enunciado

Una empresa de domótica agrícola requiere el desarrollo de una aplicación que genere recomendaciones sobre el ciclo de riego para invernaderos, en función de la humedad del suelo, la temperatura ambiente, la previsión meteorológica de lluvia y la franja horaria. Para ello, se considerarán las siguientes reglas:

- Si la humedad del suelo es inferior al 20%, la temperatura es superior a 25 ºC y no hay previsión de lluvia en las próximas 24 horas, la recomendación es activar el "Riego Intenso".
- Si la humedad del suelo está entre el 20% y el 40%, la temperatura es superior a 25 ºC y no hay previsión de lluvia, se activará el "Riego Ligero".
- Si la humedad del suelo es inferior al 40% pero existe previsión de lluvia inminente, el sistema emitirá la instrucción de "No Regar".
- Si la humedad del suelo es superior al 60% y la temperatura desciende por debajo de los 5 ºC, se debe activar el "Drenaje de Emergencia" para prevenir la congelación de las raíces.
- Si el sistema se encuentra en la franja horaria de máxima insolación (de 12:00 a 16:00), se debe posponer cualquier tipo de riego, a menos que la humedad sea inferior al 10%, en cuyo caso se activará el protocolo de "Riego Crítico"

## Parejas

| Pareja   | Integrantes                              |
|----------|------------------------------------------|
| Pareja 1 | Víctor Bravo y Juan Zopeque              |
| Pareja 2 | Álvaro García y Marcelino Izquierdo      |
| Pareja 3 | Raúl Arroyo y Abraham Escalona           |

## Tareas

| Tarea                    | Pareja responsable |
|--------------------------|--------------------|
| Implementación           | Pareja 3           |
| Diseño de pruebas        | Pareja 1           |
| Implementación de pruebas| Pareja 2           |

## Implementación

Proyecto Java con Maven. El dominio no depende de la interfaz de usuario.

```
src/main/java/com/ejemplo/aparcamiento/
├── Main.java                         Punto de entrada y composición
├── dominio/
│   ├── Estancia.java                 Entidad inmutable con validación en constructor
│   ├── CalculadoraTarifa.java        Reglas de negocio
│   └── DatosEstanciaInvalidosException.java
└── ui/
    ├── AplicacionAparcamiento.java   Controlador de la consola
    ├── LectorTeclado.java            Lectura de teclado
    ├── EscritorPantalla.java         Escritura en pantalla
    └── FormatoFechaInvalidoException.java
```

### Reglas aplicadas

- Los primeros 30 minutos son gratuitos.
- A partir de ahí se cobran 0,05 € por minuto. Los minutos empezados se cobran
  completos.
- El coste máximo es de 20 € por cada período de 24 horas contado desde la
  entrada. El tramo gratuito se aplica una sola vez, al inicio de la estancia.

Ejemplos:

| Duración | Importe |
|---|---:|
| 30 min | 0,00 € |
| 31 min | 0,05 € |
| 1 h | 1,50 € |
| 6 h | 16,50 € |
| 12 h | 20,00 € |
| 25 h | 23,00 € |
| 48 h | 40,00 € |

### Validación y excepciones

`Estancia` valida en el constructor que las dos fechas no sean nulas y que la
salida no sea anterior a la entrada. Si falla alguna condición lanza
`DatosEstanciaInvalidosException` con un motivo concreto. El método
`CalculadoraTarifa.calcularCoste(LocalDateTime, LocalDateTime)` construye una
`Estancia`, por lo que reutiliza esas comprobaciones.

La consola captura las excepciones de formato y de dominio para informar al
usuario y volver a pedir los datos.

### Ejecución

Requiere JDK 17 o superior y Maven.

```bash
mvn test
mvn package
java -jar target/aparcamiento-1.0.0.jar
```

También se puede ejecutar directamente desde el código compilado:

```bash
mvn compile
java -cp target/classes com.ejemplo.aparcamiento.Main
```

### Ejemplo de uso

```
=== CÁLCULO DE ESTANCIA DE APARCAMIENTO ===
Formato: dd/MM/yyyy HH:mm (por ejemplo, 01/12/2026 09:30).
Deje una línea vacía para salir.

Fecha/hora de entrada: 01/12/2026 10:00
Fecha/hora de salida: 01/12/2026 11:00
Entrada : 01/12/2026 10:00
Salida  : 01/12/2026 11:00
Duración: 1 h 0 min
Coste total: 1,50 €
```

### Pruebas

`mvn test` ejecuta las pruebas de:

- validación del constructor de `Estancia`;
- tarifa (tramo gratuito, minutos empezados, importes normales, tope diario y
  estancias de varios días);
- consola (cálculo, errores de formato, salida anterior a la entrada y salida del
  programa con una línea vacía).
