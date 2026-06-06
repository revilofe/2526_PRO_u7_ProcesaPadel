# ENTREGA

Autoría: solución de referencia de la práctica.

## Descripción breve de la solución

La aplicación `procesa-padel` es un programa de consola en Kotlin que procesa ficheros de inscripción de una jornada de pádel. El programa recibe el nombre del torneo con `--torneo` y, opcionalmente, la carpeta de entrada con `--path`.

La solución lee todos los ficheros `.txt` del directorio indicado, interpreta los campos `Nombre`, `Apellidos`, `Nivel` y `Horario`, valida los niveles y franjas permitidas, crea parejas del mismo nivel, genera partidos entre parejas compatibles, escribe los resultados en ficheros de salida y mueve los ficheros procesados a la carpeta `procesados`.

El diseño separa responsabilidades para que el código sea más claro:

- `Main.kt` inicia el programa.
- `CommandLineParser` interpreta los argumentos de consola.
- `PadelProcessingApplication` coordina el caso de uso completo.
- `TextPlayerParser` interpreta y valida el contenido de cada fichero.
- `FileSystemPlayerFileRepository` localiza, lee y mueve ficheros.
- `DefaultPairMaker` crea las parejas.
- `DefaultMatchScheduler` crea los partidos.
- `TextOutputWriter` escribe los ficheros de salida.
- `SummaryPrinter` muestra el resumen final por consola.

## Ejemplo de ejecución

Comando usado con una copia temporal de los datos de prueba:

```bash
JAVA_HOME="/home/edu/.sdkman/candidates/java/21.0.1-tem" ./gradlew run --args="--torneo PADEL-1 --path <directorio-temporal>"
```

### Fichero de parejas

Contenido generado en `PADEL-1-parejas.csv`:

```text
pareja|jugador1|jugador2|nivel|franja
P1|Laura Blanco Díaz|Irene Gómez Solís|INICIACIÓN|mañana
P2|Carlos Peña Mora|Diego Santos Vera|INICIACIÓN|tarde
P3|Sergio Castro Ríos|Ana García López|INTERMEDIO|tarde
P4|Elena Martín Gil|Hugo Molina Vega|INTERMEDIO|tarde
P5|Raúl Cortés Núñez|Beatriz Luna Sánchez|AVANZADO|mañana
P6|Olivia Marín Ortega|Marcos Rubio Pérez|AVANZADO|tarde
P7|Pablo Torres Díaz|Nicolás Vega Romero|AVANZADO|tarde
```

### Fichero de partidos

Contenido generado en `PADEL-1-partidos.txt`:

```text
[Partido-1]
Nivel: INTERMEDIO
Franja: tarde
P3: Sergio Castro Ríos / Ana García López
P4: Elena Martín Gil / Hugo Molina Vega

[Partido-2]
Nivel: AVANZADO
Franja: tarde
P6: Olivia Marín Ortega / Marcos Rubio Pérez
P7: Pablo Torres Díaz / Nicolás Vega Romero
```

### Salida por consola con incidencias

```text
Torneo recibido: PADEL-1
Directorio de trabajo: <directorio-temporal>

Ficheros procesados: 18
Ficheros con errores: 3
Jugadores válidos: 15
Parejas creadas: 7
Partidos creados: 2

Resumen de parejas:
- INICIACIÓN mañana: 1 pareja
- INICIACIÓN tarde: 1 pareja
- INTERMEDIO tarde: 2 parejas
- AVANZADO mañana: 1 pareja
- AVANZADO tarde: 2 parejas

Incidencias:
- archivo horario-invalido.txt: horario no reconocido, queda sin inscripción válida.
- archivo incompleto.txt: falta el campo Horario, queda sin inscripción válida.
- archivo lucia-sin-nivel.txt: nivel no reconocido, queda sin inscripción válida.
- jugador/a Marta Ruiz Cano: queda sin pareja en el nivel INTERMEDIO.
- pareja P1: queda pendiente porque no hay otra pareja de nivel INICIACIÓN en la franja mañana.
- pareja P2: queda pendiente porque no hay otra pareja de nivel INICIACIÓN en la franja tarde.
- pareja P5: queda pendiente porque no hay otra pareja de nivel AVANZADO en la franja mañana.
```

### Carpeta `procesados` con los ficheros movidos

Después de ejecutar el programa, la carpeta `procesados` contiene los 18 ficheros `.txt` de entrada, incluidos los que tenían errores de validación:

```text
ana-garcia.txt
beatriz-luna.txt
carlos-pena.txt
diego-santos.txt
elena-martin.txt
horario-invalido.txt
hugo-molina.txt
incompleto.txt
irene-gomez.txt
laura-blanco.txt
lucia-sin-nivel.txt
marcos-rubio.txt
marta-ruiz.txt
nicolas-vega.txt
olivia-marin.txt
pablo-torres.txt
raul-cortes.txt
sergio-castro.txt
```

## Preguntas: COMPLEMENTA LAS RESPUESTAS CON ENLACES PERMANENTES DE GITHUB

### [CE 5.a] 1.a. Muestra cómo tu programa recibe y utiliza los argumentos `--torneo` y `--path`

Enlaces permanentes al código:

- [`Main.kt`, líneas 14-19](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/Main.kt#L14-L19)
- [`CommandLineParser.kt`, líneas 27-55](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/cli/CommandLineParser.kt#L27-L55)
- [`CliOptions.kt`, líneas 14-17](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/cli/CliOptions.kt#L14-L17)
- [`PadelProcessingApplication.kt`, líneas 41-53](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/application/PadelProcessingApplication.kt#L41-L53)

El programa recibe los argumentos en `main(args: Array<String>)`. Después, `CommandLineParser.parse` recorre el array de argumentos y reconoce dos opciones: `--torneo`, que es obligatoria, y `--path`, que es opcional. Si `--path` no se indica, se usa el directorio actual mediante `Path(".")`.

El resultado del parseo se guarda en un objeto `CliOptions`, que transporta el nombre del torneo y la ruta de trabajo. La aplicación usa esos datos para localizar los ficheros de entrada y para nombrar los ficheros de salida.

Ejemplo real de ejecución:

```bash
JAVA_HOME="/home/edu/.sdkman/candidates/java/21.0.1-tem" ./gradlew run --args="--torneo PADEL-1 --path <directorio-temporal>"
```

Salida inicial relacionada con los argumentos:

```text
Torneo recibido: PADEL-1
Directorio de trabajo: <directorio-temporal>
```

### [CE 5.b] 2.a. Muestra la salida completa por consola tras procesar varios ficheros

Enlaces permanentes al código:

- [`PadelProcessingApplication.kt`, líneas 55-63](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/application/PadelProcessingApplication.kt#L55-L63)
- [`SummaryPrinter.kt`, líneas 7-17](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/domain/service/SummaryPrinter.kt#L7-L17)
- [`SummaryPrinter.kt`, líneas 19-45](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/domain/service/SummaryPrinter.kt#L19-L45)

La salida muestra los contadores principales del procesamiento: ficheros procesados, ficheros con errores, jugadores válidos, parejas creadas y partidos creados. Después muestra un resumen agrupado por nivel y franja horaria, y finalmente lista las incidencias detectadas.

El formato se ha estructurado en bloques separados por líneas en blanco para que sea legible: primero los totales, después el resumen de parejas y finalmente las incidencias. Las incidencias se imprimen como lista para que cada problema pueda localizarse de forma independiente.

Salida completa de una ejecución real:

```text
Torneo recibido: PADEL-1
Directorio de trabajo: <directorio-temporal>

Ficheros procesados: 18
Ficheros con errores: 3
Jugadores válidos: 15
Parejas creadas: 7
Partidos creados: 2

Resumen de parejas:
- INICIACIÓN mañana: 1 pareja
- INICIACIÓN tarde: 1 pareja
- INTERMEDIO tarde: 2 parejas
- AVANZADO mañana: 1 pareja
- AVANZADO tarde: 2 parejas

Incidencias:
- archivo horario-invalido.txt: horario no reconocido, queda sin inscripción válida.
- archivo incompleto.txt: falta el campo Horario, queda sin inscripción válida.
- archivo lucia-sin-nivel.txt: nivel no reconocido, queda sin inscripción válida.
- jugador/a Marta Ruiz Cano: queda sin pareja en el nivel INTERMEDIO.
- pareja P1: queda pendiente porque no hay otra pareja de nivel INICIACIÓN en la franja mañana.
- pareja P2: queda pendiente porque no hay otra pareja de nivel INICIACIÓN en la franja tarde.
- pareja P5: queda pendiente porque no hay otra pareja de nivel AVANZADO en la franja mañana.
```

### [CE 5.c] 3.a. Indica qué clases o métodos has utilizado para trabajar con ficheros y por qué los has elegido

Enlace permanente al código:

- [`FileSystemPlayerFileRepository.kt`, líneas 17-35](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/infrastructure/FileSystemPlayerFileRepository.kt#L17-L35)

Para trabajar con ficheros se utiliza `java.nio.file.Path` junto con extensiones de Kotlin como `exists`, `isDirectory`, `listDirectoryEntries`, `readText`, `createDirectories` y `moveTo`.

El método `findInputFiles` valida que la ruta exista y que sea un directorio. Después localiza únicamente los ficheros `*.txt`, los ordena por nombre para obtener resultados reproducibles y los convierte en objetos `PlayerFile`.

El método `readText` lee el contenido de cada fichero. El método `moveToProcessed` crea la carpeta `procesados` si no existe y mueve allí cada fichero procesado, sobrescribiendo si ya existía un fichero con el mismo nombre.

He elegido `Path` y las funciones de `kotlin.io.path` porque son la forma moderna y expresiva de trabajar con rutas en Kotlin/JVM. Son más seguras y claras que concatenar cadenas de texto manualmente, evitan errores con separadores de ruta y permiten expresar operaciones de ficheros con métodos específicos.

### [CE 5.d] 4.a. Muestra cómo interpretas el formato del fichero de entrada y cómo validas que sea correcto

Enlaces permanentes al código:

- [`TextPlayerParser.kt`, líneas 14-38](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/infrastructure/TextPlayerParser.kt#L14-L38)
- [`TextPlayerParser.kt`, líneas 40-62](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/infrastructure/TextPlayerParser.kt#L40-L62)
- [`PlayerLevel.kt`, líneas 3-14](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/domain/model/PlayerLevel.kt#L3-L14)
- [`TimeSlot.kt`, líneas 3-14](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/domain/model/TimeSlot.kt#L3-L14)

El parser lee el contenido línea a línea, elimina espacios sobrantes, descarta líneas vacías y acepta como separador tanto `:` como `=`. Cada línea válida se transforma en una pareja `clave -> valor`, y las claves se normalizan a minúsculas para poder localizar los campos esperados.

Después se comprueba que existan los cuatro campos obligatorios: `Nombre`, `Apellidos`, `Nivel` y `Horario`. Si falta alguno, se devuelve un `ParseResult.Error` con una incidencia. Si están todos, se valida el nivel con `PlayerLevel.fromInput` y la franja con `TimeSlot.fromInput`.

La validación exige coincidencia exacta con los valores permitidos. Los niveles válidos son `iniciación`, `intermedio` y `avanzado`. Las franjas válidas son `mañana`, `tarde` e `indiferente`.

Ejemplo de error detectado:

```text
- archivo lucia-sin-nivel.txt: nivel no reconocido, queda sin inscripción válida.
```

Ese fichero contiene un nivel que no pertenece a los valores permitidos. El programa registra la incidencia, no crea un jugador válido a partir de ese fichero y aun así mueve el fichero a `procesados`, porque también ha sido revisado.

### [CE 5.e] 5.a. Breve comentario sobre tu código, con enlaces permanentes, acerca de cómo realizas lectura, escritura y movimiento de ficheros

Lectura de ficheros:

- [`FileSystemPlayerFileRepository.kt`, líneas 17-27](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/infrastructure/FileSystemPlayerFileRepository.kt#L17-L27)

La lectura empieza localizando los ficheros `.txt` del directorio de entrada con `listDirectoryEntries("*.txt")`. Luego cada fichero se lee como texto completo con `readText`, porque el formato de entrada es pequeño y está pensado para representar una única inscripción por fichero.

Escritura de resultados CSV y TXT:

- [`TextOutputWriter.kt`, líneas 11-42](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/infrastructure/TextOutputWriter.kt#L11-L42)

La escritura de parejas genera un fichero `<torneo>-parejas.csv` con separador `|`. La escritura de partidos genera un fichero `<torneo>-partidos.txt` con bloques de texto separados por líneas en blanco. En ambos casos se usa `writeText` sobre una ruta construida a partir del directorio de salida y el nombre del torneo.

Movimiento de ficheros a `procesados`:

- [`FileSystemPlayerFileRepository.kt`, líneas 29-35](https://github.com/revilofe/2526_PRO_u7_ProcesaPadel/blob/38ee64005c4c1803bafc7aa0e7a455ba1ec0dec0/src/main/kotlin/org/iesra/procesapadel/infrastructure/FileSystemPlayerFileRepository.kt#L29-L35)

Después de leer cada fichero, el programa crea la carpeta `procesados` con `createDirectories` y mueve el fichero con `moveTo`. Esta operación se ejecuta tanto para ficheros válidos como para ficheros con errores, porque todos han sido procesados por el programa.

## Checklist final

- [x] He rellenado todos los `TODO`.
- [x] He añadido enlaces permanentes de GitHub.
- [x] He incluido ejemplos reales de ejecución y salida.
- [x] He revisado el formato final.
