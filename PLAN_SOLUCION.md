# Plan de solución

## Objetivo

Implementar una solución didáctica, orientada a objetos y verificable para procesar inscripciones de pádel desde ficheros `.txt`, generar parejas, generar partidos, escribir salidas y mover los ficheros procesados.

## Diseño aplicado

- `Main.kt`: punto de entrada mínimo.
- `CommandLineParser`: interpreta `--torneo` y `--path` para CE 5.a.
- `PadelProcessingApplication`: orquesta el caso de uso sin mezclar reglas de negocio con entrada/salida.
- `TextPlayerParser`: interpreta y valida el formato de cada fichero para CE 5.d.
- `FileSystemPlayerFileRepository`: localiza, lee y mueve ficheros con `Path` para CE 5.c y CE 5.e.
- `DefaultPairMaker`: crea parejas por nivel y registra jugadores sin pareja.
- `DefaultMatchScheduler`: crea partidos por nivel/franja y registra parejas sin rival.
- `TextOutputWriter`: escribe el CSV de parejas y el TXT de partidos para CE 5.e.
- `SummaryPrinter`: muestra el resumen por consola para CE 5.b.

## Reglas implementadas

- Niveles exactos: `iniciación`, `intermedio`, `avanzado`.
- Franjas exactas: `mañana`, `tarde`, `indiferente`.
- Cualquier nivel o franja no exacta genera incidencia.
- Los ficheros se procesan ordenados por nombre para tener resultados reproducibles.
- Los jugadores se emparejan por nivel y orden alfabético de apellidos/nombre.
- Las parejas se identifican como `P1`, `P2`, `P3`, etc.
- Los partidos se identifican como `Partido-1`, `Partido-2`, etc.
- Todos los ficheros `.txt` leídos se mueven a `procesados`, incluso si tienen errores.

## Verificación prevista

```bash
JAVA_HOME="/home/edu/.sdkman/candidates/java/21.0.1-tem" ./gradlew build
```

```bash
tmpdir=$(mktemp -d /tmp/opencode/procesa-padel-run-XXXXXX) && cp src/test/resources/jugadores-ejemplo/*.txt "$tmpdir" && JAVA_HOME="/home/edu/.sdkman/candidates/java/21.0.1-tem" ./gradlew run --args="--torneo PADEL-1 --path $tmpdir"
```

Resultado esperado:

```text
Ficheros procesados: 18
Ficheros con errores: 3
Jugadores válidos: 15
Parejas creadas: 7
Partidos creados: 2
```
