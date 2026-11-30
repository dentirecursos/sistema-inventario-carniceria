import java.time.LocalDate;

// Abstraccion y encapsulamiento de los datos comunes.
public abstract class Producto implements Inventariable {
    private final String codigo, nombre, proveedor;
    private final double precioKg, temperatura;
    private double existenciasKg;
    private final LocalDate caducidad;
    public Producto(String codigo, String nombre, double precioKg, double existenciasKg,
                    LocalDate caducidad, String proveedor, double temperatura) {
        if (!Double.isFinite(precioKg) || !Double.isFinite(existenciasKg) || precioKg < 0 || existenciasKg < 0 || !Double.isFinite(temperatura))
            throw new IllegalArgumentException("Datos numericos invalidos");
        this.codigo=codigo; this.nombre=nombre; this.precioKg=precioKg;
        this.existenciasKg=existenciasKg; this.caducidad=caducidad;
        this.proveedor=proveedor; this.temperatura=temperatura;
    }
    public String getCodigo(){return codigo;}
    public String getNombre(){return nombre;}
    public double getPrecioKg(){return precioKg;}
    public double getExistenciasKg(){return existenciasKg;}
    public LocalDate getCaducidad(){return caducidad;}
    public void setExistenciasKg(double kg){
        if (!Double.isFinite(kg) || kg<0) throw new IllegalArgumentException("Existencias invalidas");
        existenciasKg=kg;
    }
    @Override public double calcularValor(){return precioKg*existenciasKg;}
    protected void mostrarDatosComunes(){
        System.out.printf("%s | %s | %.2f kg | $%.2f/kg | Valor: $%.2f%n",codigo,nombre,existenciasKg,precioKg,calcularValor());
        System.out.printf("Caducidad: %s | Proveedor: %s | Temperatura: %.1f C%n",caducidad,proveedor,temperatura);
    }
    // Cada subclase proporciona su propia implementacion.
    @Override public abstract void mostrarInformacion();
}
