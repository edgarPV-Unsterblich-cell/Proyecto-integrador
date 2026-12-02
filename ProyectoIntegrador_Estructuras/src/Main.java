import java.util.Scanner;
//By: Edgar E Paredes Vergara y Gustavo Angel Viveros Garrido
// Programa principal con menú interactivo y duelo de búsquedas en consola
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int TOTAL_PRODUCTOS = 10000;
        Producto[] arregloProductos = new Producto[TOTAL_PRODUCTOS]; // Arreglo ordenado por código
        TablaHash tablaHash = new TablaHash();                        // Estructura hash con exploración lineal
        boolean datosCargados = false;                                // Indica si ya se cargaron los datos
        int opcion = 0;

        // Menú repetitivo hasta que el usuario elija la opción 5 (Salir)
        do {
            System.out.println("\n=== MINI-BUSCADOR DE PRODUCTOS ===");
            System.out.println("1. Cargar 10,000 productos de prueba");
            System.out.println("2. Ver los primeros 15 productos (para ver codigos de ejemplo)");
            System.out.println("3. Buscar producto (Duelo de Velocidad)");
            System.out.println("4. Ver estadisticas de la Tabla Hash");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    // Reinicia la tabla hash por si se vuelve a cargar el inventario
                    tablaHash = new TablaHash();
                    int codigoGenerado = 0;

                    for (int i = 0; i < TOTAL_PRODUCTOS; i++) {
                        // Genera códigos crecientes (ordenados) con saltos variables para provocar colisiones
                        codigoGenerado += (i % 5) + 1;
                        Producto p = new Producto(codigoGenerado, "Producto #" + (i + 1), 15.0 + (i * 0.25));
                        arregloProductos[i] = p; // Guarda en el arreglo tradicional
                        tablaHash.insertar(p);   // Guarda en la tabla hash
                    }

                    datosCargados = true;
                    System.out.println("Se cargaron 10,000 productos correctamente!");
                    System.out.println("Ultimo codigo generado: " + codigoGenerado);
                    break;

                case 2:
                    // Impide mostrar datos si aún no se cargan los 10,000 productos
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opcion 1).");
                        break;
                    }
                    System.out.println("\n--- PRIMEROS 15 PRODUCTOS ---");
                    for (int i = 0; i < 15; i++) {
                        System.out.println(arregloProductos[i]);
                    }
                    break;

                case 3:
                    if (!datosCargados) {
                        System.out.println("Primero carga los datos (Opcion 1).");
                        break;
                    }
                    System.out.print("Ingresa el codigo a buscar (ej. 1 a 30000): ");
                    int buscarCod = sc.nextInt();
                    sc.nextLine();

                    // 1. BÚSQUEDA SECUENCIAL: mide tiempo en nanosegundos
                    long inicioSec = System.nanoTime();
                    Producto resSec = busquedaSecuencial(arregloProductos, buscarCod);
                    long finSec = System.nanoTime();
                    long tiempoSec = finSec - inicioSec;

                    // TODO 6a: 2. BÚSQUEDA BINARIA: mide tiempo en nanosegundos
                    long inicioBin = System.nanoTime();
                    Producto resBin = busquedaBinaria(arregloProductos, buscarCod);
                    long finBin = System.nanoTime();
                    long tiempoBin = finBin - inicioBin;

                    // TODO 6b: 3. BÚSQUEDA POR TABLA HASH: mide tiempo en nanosegundos
                    long inicioHash = System.nanoTime();
                    Producto resHash = tablaHash.buscar(buscarCod);
                    long finHash = System.nanoTime();
                    long tiempoHash = finHash - inicioHash;

                    // Muestra los resultados y tiempos de cada método
                    System.out.println("\n--- RESULTADOS DEL DUELO ---");
                    if (resSec != null) {
                        System.out.println("Encontrado (Secuencial): " + resSec);
                        if (resBin != null) {
                            System.out.println("Encontrado (Binaria)   : " + resBin);
                        }
                        if (resHash != null) {
                            System.out.println("Encontrado (Tabla Hash): " + resHash);
                        }
                        System.out.println("Indice inicial en Tabla Hash: [" + tablaHash.funcionHash(buscarCod) + "]");
                    } else {
                        System.out.println("Producto NO encontrado.");
                    }
                    System.out.println("Tiempo Secuencial : " + tiempoSec + " ns");
                    System.out.println("Tiempo Binaria    : " + tiempoBin + " ns");
                    System.out.println("Tiempo Tabla Hash : " + tiempoHash + " ns");
                    break;

                case 4:
                    // Muestra estadísticas clave de la tabla hash
                    System.out.println("\n--- ESTADISTICAS TABLA HASH ---");
                    System.out.println("Tamano del arreglo (TAM) : " + tablaHash.getTam());
                    System.out.println("Productos guardados      : " + tablaHash.getTotalElementos());
                    System.out.println("Colisiones ocurridas     : " + tablaHash.getTotalColisiones());
                    break;

                case 5:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 5);

        sc.close();
    }

    // TODO 4: Recorre el arreglo uno por uno desde el inicio hasta encontrar el código
    public static Producto busquedaSecuencial(Producto[] arr, int codigo) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].getCodigo() == codigo) {
                return arr[i];
            }
        }
        return null;
    }

    // TODO 5: Busca dividiendo el arreglo ordenado a la mitad en cada paso
    public static Producto busquedaBinaria(Producto[] arr, int codigo) {
        int inicio = 0;
        int fin = arr.length - 1;

        while (inicio <= fin) {
            int medio = inicio + (fin - inicio) / 2; // Evita desbordamiento en índices grandes
            int codMedio = arr[medio].getCodigo();

            if (codMedio == codigo) {
                return arr[medio];       // Código encontrado
            } else if (codMedio < codigo) {
                inicio = medio + 1;      // Busca en la mitad derecha
            } else {
                fin = medio - 1;         // Busca en la mitad izquierda
            }
        }

        return null; // No existe el código en el arreglo
    }
}