# Subte POO2026

Iteración didáctica sin fachada: Singleton ContextoSubte, MVC, DAO/DTO, Abstract Factory e internacionalización español/inglés. JDK 21 y JavaFX 21.0.12. El contexto se prepara una vez antes de iniciar la presentación.

## Preparar el entorno

Utilizar un JDK completo 21 y comprobar `java -version` y `javac -version`. El Java que ejecuta Eclipse puede ser diferente: Eclipse 2026-09 incorpora Java 25. Configurar el JDK 21 específicamente para el proyecto y para las ejecuciones Maven.

No instalar manualmente el SDK de JavaFX ni agregar User Libraries al importar este proyecto Maven. El POM descarga los módulos necesarios. Se incluye Maven 3.9.6 en `.tools`; no requiere instalar Maven globalmente. Se necesita Internet para resolver dependencias la primera vez.

## Compilar y ejecutar en Ubuntu

Desde la carpeta que contiene este README y `pom.xml`:

```bash
bash .tools/apache-maven-3.9.6/bin/mvn -U clean test
bash ejecutar-javafx.sh
```

Para consola:

```bash
bash ejecutar-cli.sh
```

Si el comando muestra un JDK distinto, seleccionar el JDK para esa terminal, sin modificar el Java global de Ubuntu:

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
```

La ruta anterior corresponde al JDK OpenJDK 21 de Ubuntu; ajustarla si se utiliza otra distribución.

## Importar en Eclipse

1. Descomprimir esta entrega en una carpeta nueva.
2. Elegir `File > Import > Maven > Existing Maven Projects` y seleccionar el `pom.xml` de esta carpeta.
3. Configurar el JDK 21 en `Window > Preferences > Java > Installed JREs`. En el proyecto, asignar ese JDK al entorno JavaSE-21 y a las ejecuciones Maven.
4. Ejecutar `Maven > Update Project`, marcando `Force Update of Snapshots/Releases` si hay descargas fallidas previas.
5. Crear una ejecución `Run As > Maven build` con goals `clean test` y el JDK 21. Consultar el resultado: esta entrega conserva un fallo conocido para estaciones desconectadas, descrito al final de este README.
6. Crear otra ejecución Maven con goals `compile javafx:run`.

El código activo está únicamente en `src/main/java`; no agregar `old` como carpeta fuente. No crear `module-info.java`: la entrega es un proyecto no modular.

Si Eclipse no resuelve una dependencia, comprobar la consola Maven antes de modificar el código. Esta entrega declara explícitamente los cuatro módulos JavaFX por plataforma y excluye su resolución transitiva para evitar el classifier literal `${javafx.platform}` que se observó en el entorno anterior. Los perfiles del POM cubren Linux x64/ARM64, Windows x64 y macOS Intel/ARM64; solo afirmar ejecución en las plataformas que se hayan probado. Para otra arquitectura hace falta una combinación de JavaFX soportada y una configuración apropiada.

## Configuración y recursos

Editar `src/main/resources/application.properties`:

```properties
app.ui.type=JAVAFX
app.persistence.type=FILE
app.language=es
app.country=ES
```

Para inglés, utilizar `app.language=en` y `app.country=US`. El idioma se selecciona al iniciar; no se implementa cambio en caliente.

Las propiedades JVM `-D` tienen prioridad sobre las variables de entorno, el archivo y los valores predeterminados, en ese orden. El nombre de entorno se obtiene pasando a mayúsculas y reemplazando puntos por guiones bajos: por ejemplo, `persistencia.sql.password` → `PERSISTENCIA_SQL_PASSWORD`. Por ejemplo, consola en inglés:

```bash
bash ejecutar-cli.sh -Dapp.language=en -Dapp.country=US
```

Los textos de interfaz están en `src/main/resources/ui/i18n`. El recurso base es español. Los nombres de estaciones y líneas se conservan como datos. Las causas y trazas de errores técnicos mantienen sus mensajes originales.

Los datos activos están en `src/main/resources/datos`: 6 líneas, 90 estaciones y 98 tramos, procedentes de los últimos archivos adjuntos. Se copiaron sin alterar bytes ni reinterpretar su cuarto campo. Las copias de la raíz se sincronizaron para evitar datasets distintos; la configuración activa utiliza `datos/*.txt`.

El archivo `config.properties` de la raíz es heredado y no lo utiliza `CargaParametros`; el archivo vigente es `application.properties` dentro de recursos. Las clases DAO FILE dan prioridad a una ruta externa existente y luego buscan en el classpath. Evitar una carpeta externa `datos` con contenido diferente si se desea ejecutar el dataset empaquetado.

## MVC y patrones

La vista es FXML/CSS. Cada controlador obtiene el Singleton `ContextoSubte`, consulta su `Calculo` y actualiza sus propios controles. El controlador gráfico carga los selectores en `initialize()`, después de que FXMLLoader vincula los controles. La GUI no crea DAO ni manipula el grafo.

`AplicacionConsultas` selecciona una `DAOFactory`, llama a `ContextoSubte.inicializar(persistencia)` y luego inicia la presentación seleccionada mediante `UIEngine.start()`. Tanto la consola como JavaFX utilizan ese modelo compartido. No hay `SubteFacade`, `setFacade` ni puente `staticFacade` en esta iteración. Facade queda para una entrega posterior.

## Scene Builder

Abrir `src/main/resources/ui/javafx/view/MainWindowSubte.fxml` desde Scene Builder. Para reducir diferencias de API, preferir una versión de Scene Builder alineada con JavaFX 21. No usar controles o propiedades que solo existan en versiones posteriores. Cargar el recurso `ui/i18n/labels_es_ES.properties` o su equivalente inglés para previsualizar las claves `%...`.

Conservar `fx:controller`, `fx:id`, los manejadores `#handleCalcularRuta` y las claves de recursos. Guardar y refrescar el proyecto en Eclipse con F5. No hace falta un complemento de Eclipse para editar externamente el FXML.

## Alcance de esta entrega

Se conserva la biblioteca de grafos, los datos y los tipos de tramo. No se incorporan services, Swing, logging ni Observer. `Calculo` conserva las reglas de recorrido y de tiempos; las presentaciones solo formatean el resultado.

La familia SQL incluye soporte MySQL mediante Connector/J, scripts de esquema y carga y pruebas de integración opcionales. FILE sigue siendo la opción inicial. Consultar [la guía MySQL](docs/mysql_v151026-2201.md) y [el registro de validación](docs/verificacion_mysql_v151026-2201.md). El cierre editorial completo del apunte de cátedra en Word y su validación en Windows siguen siendo trabajos separados.

Consultar `docs/verificacion_v151026-1240.md` para los resultados ejecutados en esta revisión. No presentar las comprobaciones de recursos como una prueba visual de Eclipse o Scene Builder.

## Contexto compartido e inicialización

`ContextoSubte` conserva el constructor privado y los métodos `public static` de acceso e inicialización. `public` permite el acceso entre paquetes y `static` permite obtener el Singleton sin una instancia previa; `getInstancia()` ya tenía esos dos modificadores en old/gui_subte.

Se quita `synchronized`: el contrato de esta edición es inicializar secuencialmente, en el arranque, antes de iniciar JavaFX o la consola. No contempla inicializaciones concurrentes ni garantiza seguridad para futuras escrituras desde otros hilos. Varias ventanas JavaFX pueden consultar el mismo contexto y tener controladores distintos.

Se conserva la inicialización explícita: `getInstancia()` antes de inicializar produce un error. Si falla la carga, no se publica una instancia parcial; se puede reintentar. Una segunda inicialización correcta se rechaza. El contexto expone getters de líneas, estaciones, tramos y calculador, como en el enfoque histórico. Estas colecciones contienen objetos compartidos y no son inmutables.

## Itinerario y transbordos

La presentación recorre la lista desde la estación seleccionada y orienta el texto de cada tramo según el avance. No invierte ni modifica los objetos Tramo ni las aristas. Un cambio de línea se identifica como transbordo a pie, respetando el mismo criterio usado por Calculo para el desglose de tiempos, sin reinterpretar el campo tipo.

Se comprobó Río de Janeiro → Florida y el regreso, con dos controladores creados desde FXML, en español e inglés. La ida muestra 24 minutos: 16 en vagón y 8 a pie. Los transbordos aparecen entre Lima y Avenida de Mayo, y entre Diagonal Norte y Carlos Pellegrini. Ante empates se conserva un solo camino; no se exige que ida y vuelta elijan exactamente las mismas aristas.

## Estado de las pruebas y documentación

Maven informa 14 pruebas: 10 correctas, 1 fallida y 3 omitidas. El fallo restante es el caso de estaciones desconectadas: la biblioteca histórica produce IllegalArgumentException: Invalid edge en lugar de RutaNoEncontradaException. Se registra sin modificar la biblioteca. Las tres pruebas JDBC requieren preparar y habilitar un servidor; reconocer los drivers no verifica una conexión real.

Los documentos de docs y los Word anteriores conservan sus fechas y pueden describir iteraciones con fachada o nombres anteriores. Este README describe el código de esta entrega; el apunte de cátedra y la comparación se actualizarán después. old/gui_subte permanece sin modificaciones.
