
package modelo;

public class Comida extends Producto {

    private String categoria;

    public Comida(String nombre, double precio, String categoria) {
        super(nombre, precio);
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Comida: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Categoría: " + categoria);
    }
}
