
package modelo;

public class Bebida extends Producto {

    private String tamaño;

    public Bebida(String nombre, double precio, String tamaño) {
        super(nombre, precio);
        this.tamaño = tamaño;
    }

    public String getTamaño() {
        return tamaño;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Bebida: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Tamaño: " + tamaño);
    }
}
