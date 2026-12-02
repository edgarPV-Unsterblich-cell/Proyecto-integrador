// Implementa una Tabla Hash con arreglo tradicional y Exploración Lineal
//By: Edgar E Paredes Vergara y Gustavo Angel Viveros Garrido
public class TablaHash {
    // Tamaño primo mayor a 10,000 para reducir colisiones (cambiar a 10007 en la defensa)
    private final int TAM = 15013;
    private Producto[] tabla;     // Arreglo donde se almacenan los productos
    private int totalElementos;   // Cantidad actual de productos insertados
    private int totalColisiones;  // Contador de colisiones ocurridas al insertar

    // Inicializa la tabla vacía y los contadores en cero
    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    // TODO 1: Calcula el índice inicial usando valor absoluto y módulo TAM
    public int funcionHash(int codigo) {
        return Math.abs(codigo) % TAM;
    }

    // TODO 2: Inserta un producto usando Exploración Lineal si la casilla está ocupada
    public void insertar(Producto p) {
        // Verifica que haya espacio disponible en la tabla
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash esta llena.");
            return;
        }

        int indice = funcionHash(p.getCodigo()); // Calcula la posición inicial

        // Avanza de forma circular mientras la casilla ya esté ocupada
        while (tabla[indice] != null) {
            totalColisiones++;              // Registra una colisión
            indice = (indice + 1) % TAM;    // Salta al siguiente espacio disponible
        }

        tabla[indice] = p;  // Guarda el producto en el espacio libre encontrado
        totalElementos++;   // Incrementa el total de elementos guardados
    }

    // TODO 3: Busca un producto por código aplicando Exploración Lineal
    public Producto buscar(int codigo) {
        int indice = funcionHash(codigo); // Calcula el índice inicial
        int intentos = 0;                 // Evita ciclos infinitos si la tabla está llena

        // Recorre mientras haya elementos y no se revisen más casillas que TAM
        while (tabla[indice] != null && intentos < TAM) {
            // Si coincide el código, devuelve el producto encontrado
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }
            indice = (indice + 1) % TAM; // Avanza circularmente a la siguiente posición
            intentos++;
        }

        return null; // No se encontró el producto
    }

    // Devuelve el tamaño total de la tabla hash
    public int getTam() {
        return TAM;
    }

    // Devuelve cuántos productos hay almacenados
    public int getTotalElementos() {
        return totalElementos;
    }

    // Devuelve el total de colisiones acumuladas
    public int getTotalColisiones() {
        return totalColisiones;
    }
}