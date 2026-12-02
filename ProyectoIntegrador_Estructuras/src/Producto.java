// Representa cada producto con su código, nombre y precio
//By: Edgar E Paredes Vergara y Gustavo Angel Viveros Garrido
public class Producto {
    private int codigo;     // Identificador único del producto
    private String nombre;  // Nombre del producto
    private double precio;  // Precio unitario

    // Constructor para inicializar un producto con sus datos
    public Producto(int codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Devuelve el código del producto
    public int getCodigo() {
        return codigo;
    }

    // Devuelve el nombre del producto
    public String getNombre() {
        return nombre;
    }

    // Devuelve el precio del producto
    public double getPrecio() {
        return precio;
    }

    // Formatea el producto como texto legible para mostrarlo en consola
    @Override
    public String toString() {
        return "Producto [Codigo=" + codigo + ", Nombre=" + nombre + ", Precio $" + precio + "]";
    }
}