import java.time.LocalDate;

// Herencia: especializacion de Producto.
public class CarneRes extends Producto {
    private final String corte;
    public CarneRes(String codigo, String nombre, double precio, double kg,
                 LocalDate caducidad, String proveedor, double temperatura, String corte) {
        super(codigo,nombre,precio,kg,caducidad,proveedor,temperatura);
        this.corte=corte;
    }
    // Sobrescritura: comportamiento polimorfico.
    @Override public void mostrarInformacion() {
        System.out.println("Categoria: Carne de res");
        mostrarDatosComunes();
        System.out.println("Corte: " + corte);
    }
}
