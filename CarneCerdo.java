import java.time.LocalDate;

// Herencia: especializacion de Producto.
public class CarneCerdo extends Producto {
    private final String corte;
    public CarneCerdo(String codigo, String nombre, double precio, double kg,
                 LocalDate caducidad, String proveedor, double temperatura, String corte) {
        super(codigo,nombre,precio,kg,caducidad,proveedor,temperatura);
        this.corte=corte;
    }
    // Sobrescritura: comportamiento polimorfico.
    @Override public void mostrarInformacion() {
        System.out.println("Categoria: Carne de cerdo");
        mostrarDatosComunes();
        System.out.println("Corte: " + corte);
    }
}
