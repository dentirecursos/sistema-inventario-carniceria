import java.util.*;
import java.time.LocalDate;

public class Inventario {
    private final Map<String,Producto> productos = new LinkedHashMap<>();
    public void registrar(Producto p){
        if(productos.putIfAbsent(p.getCodigo().toUpperCase(Locale.ROOT),p)!=null)
            throw new IllegalArgumentException("Codigo duplicado");
    }
    public Producto buscar(String codigo){
        Producto p=productos.get(codigo.toUpperCase(Locale.ROOT));
        if(p==null) throw new IllegalArgumentException("Producto no encontrado");
        return p;
    }
    public void eliminar(String codigo){buscar(codigo); productos.remove(codigo.toUpperCase(Locale.ROOT));}
    public void entrada(String codigo,double kg){validarKg(kg); Producto p=buscar(codigo); p.setExistenciasKg(p.getExistenciasKg()+kg);}
    public void venta(String codigo,double kg){
        validarKg(kg); Producto p=buscar(codigo);
        if(p.getCaducidad().isBefore(LocalDate.now())) throw new IllegalArgumentException("Producto caducado");
        if(kg>p.getExistenciasKg()) throw new IllegalArgumentException("Stock insuficiente");
        p.setExistenciasKg(p.getExistenciasKg()-kg);
    }
    private void validarKg(double kg){if(!Double.isFinite(kg)||kg<=0) throw new IllegalArgumentException("Cantidad debe ser positiva");}
    // Polimorfismo: una referencia Producto ejecuta el metodo de su subclase.
    public void mostrar(){mostrarLista(productos.values());}
    private void mostrarLista(Collection<Producto> lista){
        if(lista.isEmpty()) System.out.println("No hay productos para mostrar.");
        for(Producto p:lista){p.mostrarInformacion();System.out.println("--------------------------------");}
    }
    public void bajoStock(double limite){
        List<Producto> lista=new ArrayList<>();
        for(Producto p:productos.values()) if(p.getExistenciasKg()<=limite) lista.add(p);
        mostrarLista(lista);
    }
    public void proximosCaducar(int dias){
        List<Producto> lista=new ArrayList<>();
        for(Producto p:productos.values()) if(!p.getCaducidad().isAfter(LocalDate.now().plusDays(dias))) lista.add(p);
        mostrarLista(lista);
    }
    public double valorTotal(){double total=0; for(Inventariable p:productos.values()) total+=p.calcularValor(); return total;}
}
