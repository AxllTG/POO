# movilidad-urbana-POO

Proyecto Maven (Java 21, JavaFX 21, JUnit 5).

## Estructura

```
pom.xml
usuarios.txt, vehiculos.txt, servicios.txt   <- datos (se leen desde la raíz del proyecto)
src/main/java/        md.*, net.datastructures
src/main/resources/   config.properties, ui/javafx (FXML, CSS, mapa HTML)
src/test/java/        md.test (tests JUnit 5)
```

## Configuración (`src/main/resources/config.properties`)

- `app.ui=javafx` o `app.ui=cli`: elige la interfaz al iniciar (guardar y reiniciar para aplicar).
- `origen.datos=TXT` (único origen soportado por ahora).
- `latitud1/2`, `longitud1/2`: área de simulación; las coordenadas fuera de ella se rechazan.
- `ciudad.nombre`, `mapa.centro.latitud`, `mapa.centro.longitud`, `mapa.zoom`: centro y zoom del mapa.

> **Importante:** los `.txt` de datos se abren con rutas relativas, por lo que hay que ejecutar
> **siempre desde la raíz del proyecto** (la carpeta donde está el `pom.xml`).

## Comandos

```bash
mvn clean compile      # compilar
mvn test               # correr los tests
mvn clean javafx:run   # ejecutar (punto de entrada común: md.aplicacion.Aplicacion)
mvn compile exec:java  # idem, con exec-maven-plugin
mvn clean package      # genera target/movilidad-urbana-poo-1.0-SNAPSHOT.jar
```

Otras clases con `main`, por ejemplo:
`mvn compile exec:java -Dexec.mainClass=md.pruebas.PruebaDAO`

## Importar en Eclipse

File → Import → Maven → *Existing Maven Projects*; luego Maven → Update Project. Seleccionar un JDK 21
(Preferences → Java → Installed JREs y Execution Environments → JavaSE-21) y usar ese JDK en la pestaña
JRE de Run Configurations → Maven Build (`clean javafx:run`).
