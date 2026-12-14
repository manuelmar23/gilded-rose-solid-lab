# Gilded Rose · Versión de estudio

Ejemplo generado con Codex a partir del [Lab 04 de Universidad San Jorge](https://github.com/usj-software-engineering/gilded-rose-solid-lab/tree/c85b0e9). El código original de la kata es de Emily Bache. Se conserva la licencia MIT en LICENSE.

## Ejecutar en este Mac

Desde esta carpeta, con el Java de IntelliJ, ejecuta

```sh
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
./mvnw clean test
```

En otros equipos usa un JDK 17 o posterior. En master pasan las 43 pruebas.

## Comparar los intentos

1. Ejecuta `git show first-try` para ver cómo el primer intento añade el pescado y el envío directo de correo. Seis pruebas dan error porque el remitente del ejercicio lanza una excepción en este equipo.
2. En master, abre `src/main/java/com/gildedrose/ShelfItems.java`. Localiza la selección de FreshFish y sigue la llamada a endOfDay en ShelfItem. La calidad se calcula antes de restar un día. Por eso un pescado con un día disponible y calidad 20 termina con calidad 17. A la noche siguiente pasa a cero.
3. En GildedRose compara la calidad anterior con la nueva. Si ya era cero, la tienda no vuelve a avisar. En `src/test/java/com/gildedrose/ShelfAlertTest.java`, RecordingSender guarda los mensajes en memoria para comprobarlo. El EmailSender original sigue lanzando una excepción al intentar enviar correo real.

Para repasar, intenta explicar qué archivos cambiarías al añadir un nuevo producto y por qué las alertas funcionan también para él.
