import java.time.LocalDate;

// Herencia: especializacion de Producto.
public class Embutido extends Producto {
    private final String marca;
    public Embutido(String codigo, String nombre, double precio, double kg,
                 LocalDate caducidad, String proveedor, double temperatura, String marca) {
        super(codigo,nombre,precio,kg,caducidad,proveedor,temperatura);
        this.marca=marca;
    }
    // Sobrescritura: comportamiento polimorfico.
    @Override public void mostrarInformacion() {
        System.out.println("Categoria: Embutido");
        mostrarDatosComunes();
        System.out.println("Marca: " + marca);
    }
}
