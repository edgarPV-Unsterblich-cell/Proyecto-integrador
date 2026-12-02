# Mini-Buscador de Productos con Duelo de Búsquedas en Java

Proyecto integrador de cierre de curso para la asignatura, enfocado en la implementación de una **Tabla Hash con Exploración Lineal** usando arreglos tradicionales (`Producto[]`) y la comparación de su rendimiento real frente a la **Búsqueda Secuencial** y la **Búsqueda Binaria** mediante `System.nanoTime()`.

---

## Información del Proyecto

* **Asignatura:** Estructuras de Datos (ISC Sabatino)
* **Lenguaje:** Java (Consola)
Echo por: Edgar E Paredes V y Gustavo Angel Viveros Garrido
* **Estructura principal:**
  * `Producto.java`: Modelo de datos (`codigo`, `nombre`, `precio`, getters y `toString()`).
  * `TablaHash.java`: Tabla hash con función hash por módulo (`Math.abs(codigo) % TAM`), inserción y búsqueda con **Exploración Lineal**, conteo de colisiones y control anti-ciclos infinitos.
  * `Main.java`: Menú interactivo en consola, carga de `10,000` productos ordenados con saltos variables, **Búsqueda Secuencial**, **Búsqueda Binaria**, **Duelo de Velocidad** en nanosegundos (`ns`) y consulta de estadísticas.
* **Reglas del proyecto:**
  * Uso exclusivo de arreglos tradicionales (`Producto[]`) y **Exploración Lineal**.
  * Prohibido usar `HashMap`, `Hashtable` o librerías de búsqueda integradas.

---

## Cómo Clonar, Compilar y Ejecutar

### 1. Clonar el repositorio

```bash
git clone <URL_DE_TU_REPOSITORIO>
cd <CARPETA_DEL_PROYECTO>
2. Ejecutar desde la terminalSi tus archivos .java están en src/ (o en la raíz del proyecto):Bash# Compilar las clases
javac -d out src/*.java

# Ejecutar el programa principal
java -cp out Main
(Si los archivos .java están directamente en la carpeta actual, puedes compilar con javac *.java y ejecutar con java Main).3. Ejecutar en IntelliJ IDEAAbre el proyecto en IntelliJ IDEA con un JDK configurado.Abre Main.java.Haz clic en la flecha verde ($\triangleright$) junto a main y selecciona Run 'Main.main()'.Uso del menú en consolaOpción 1: Carga los 10,000 productos de prueba en el arreglo ordenado y en la tabla hash.Opción 2: Muestra los primeros 15 productos para consultar códigos válidos.Opción 3: Ejecuta el Duelo de Velocidad (Secuencial vs. Binaria vs. Tabla Hash) midiendo tiempos en nanosegundos (ns).Opción 4: Muestra el tamaño de la tabla (TAM), total de elementos guardados y total de colisiones.Opción 5: Sale del programa.Guía para la Defensa en Vivo (TAM = 15013 vs. TAM = 10007)Durante la defensa se solicita cambiar TAM de 15013 a 10007 en TablaHash.java y explicar qué ocurre:Modifica la constante en TablaHash.java:Javaprivate final int TAM = 10007;
Recompila y ejecuta: carga los 10,000 productos (Opción 1), revisa las estadísticas (Opción 4) y haz pruebas de búsqueda (Opción 3).¿Qué cambia y por qué?Aumenta el factor de carga ($\alpha = \frac{n}{\text{TAM}}$): Con 10,000 elementos, al pasar de TAM = 15013 ($\alpha \approx 0.666$) a TAM = 10007 ($\alpha \approx 0.999$), casi toda la tabla queda ocupada.Suben las colisiones al insertar: Al haber menos espacios libres y más agrupamientos (clustering) por la exploración lineal, totalColisiones crece notablemente.Aumentan los pasos y tiempos en la Tabla Hash: Tanto al insertar como al buscar con exploración lineal, el ciclo while debe avanzar más casillas hasta encontrar el elemento o un espacio vacío (null), incrementando el tiempo promedio de búsqueda en TablaHash.buscar(...) (mientras que la búsqueda binaria sigue operando en $O(\log n)$ sobre el arreglo ordenado y la secuencial en $O(n)$).
