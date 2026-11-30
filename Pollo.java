import java.time.LocalDate;

// Herencia: especializacion de Producto.
public class Pollo extends Producto {
    private final String presentacion;
    public Pollo(String codigo, String nombre, double precio, double kg,
                 LocalDate caducidad, String proveedor, double temperatura, String presentacion) {
        super(codigo,nombre,precio,kg,caducidad,proveedor,temperatura);
        this.presentacion=presentacion;
    }
    // Sobrescritura: comportamiento polimorfico.
    @Override public void mostrarInformacion() {
        System.out.println("Categoria: Pollo");
        mostrarDatosComunes();
        System.out.println("Presentacion: " + presentacion);
    }
}
