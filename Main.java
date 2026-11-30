import java.util.Scanner;
import java.time.LocalDate;

public class Main {
    private static final Scanner sc=new Scanner(System.in);
    private static final Inventario inv=new Inventario();
    private static String leer(String mensaje){
        System.out.print(mensaje); String s=sc.nextLine().trim();
        if(s.isEmpty()) throw new IllegalArgumentException("Campo obligatorio"); return s;
    }
    private static double numero(String mensaje){
        double n=Double.parseDouble(leer(mensaje));
        if(!Double.isFinite(n)) throw new IllegalArgumentException("Numero invalido"); return n;
    }
    private static void registrar(){
        String tipo=leer("1. Res | 2. Cerdo | 3. Pollo | 4. Embutido: ");
        if(!tipo.matches("[1-4]")) throw new IllegalArgumentException("Categoria invalida");
        String codigo=leer("Codigo: "), nombre=leer("Nombre: ");
        double precio=numero("Precio por kg: "), kg=numero("Existencias kg: ");
        LocalDate fecha=LocalDate.parse(leer("Caducidad (AAAA-MM-DD): "));
        String proveedor=leer("Proveedor: "); double temp=numero("Temperatura C: ");
        Producto p;
        switch(tipo){
            case "1": p=new CarneRes(codigo,nombre,precio,kg,fecha,proveedor,temp,leer("Corte: "));break;
            case "2": p=new CarneCerdo(codigo,nombre,precio,kg,fecha,proveedor,temp,leer("Corte: "));break;
            case "3": p=new Pollo(codigo,nombre,precio,kg,fecha,proveedor,temp,leer("Presentacion: "));break;
            default: p=new Embutido(codigo,nombre,precio,kg,fecha,proveedor,temp,leer("Marca: "));
        }
        inv.registrar(p); System.out.println("Producto registrado.");
    }
    // Datos ficticios para demostrar el polimorfismo desde el inicio.
    private static void cargarEjemplos(){
        LocalDate hoy=LocalDate.now();
        inv.registrar(new CarneRes("RES001","Ribeye",450,25,hoy.plusDays(15),"Proveedor A",2,"Ribeye"));
        inv.registrar(new CarneCerdo("CER001","Costilla",180,20,hoy.plusDays(5),"Proveedor B",2,"Costilla"));
        inv.registrar(new Pollo("POL001","Pechuga",140,15,hoy.plusDays(2),"Proveedor C",2,"Sin hueso"));
        inv.registrar(new Embutido("EMB001","Chorizo",160,10,hoy.plusDays(20),"Proveedor D",2,"Marca ejemplo"));
    }
    public static void main(String[] args){
        cargarEjemplos();
        System.out.println("SISTEMA DE GESTION DE INVENTARIOS - CARNICERIA");
        System.out.println("Control de existencias, ventas y caducidad.");
        System.out.println("Todos los precios estan expresados en MXN.");
        System.out.println("Inventario inicial con datos ficticios.");
        while(true){
            System.out.println("\n1. Registrar producto\n2. Consultar inventario\n3. Buscar producto\n4. Entrada de mercancia\n5. Registrar venta\n6. Eliminar producto\n7. Bajo stock (5 kg o menos)\n8. Caducados o proximos a caducar (7 dias)\n9. Valor total\n10. Salir");
            System.out.print("Seleccione una opcion: ");
            if(!sc.hasNextLine()) break;
            try{
                switch(sc.nextLine().trim()){
                    case "1": registrar();break;
                    case "2": inv.mostrar();break;
                    case "3": inv.buscar(leer("Codigo: ")).mostrarInformacion();break;
                    case "4": inv.entrada(leer("Codigo: "),numero("Kg de entrada: "));System.out.println("Entrada registrada.");break;
                    case "5": inv.venta(leer("Codigo: "),numero("Kg vendidos: "));System.out.println("Venta registrada.");break;
                    case "6": inv.eliminar(leer("Codigo: "));System.out.println("Producto eliminado.");break;
                    case "7": inv.bajoStock(5);break;
                    case "8": inv.proximosCaducar(7);break;
                    case "9": System.out.printf("Valor total: $%.2f MXN%n",inv.valorTotal());break;
                    case "10": System.out.println("Hasta pronto.");return;
                    default: System.out.println("Opcion invalida.");
                }
            }catch(java.util.NoSuchElementException e){System.out.println("Entrada finalizada.");break;}
            catch(RuntimeException e){System.out.println("Error: "+e.getMessage());}
        }
    }
}
// Punto de entrada del sistema de inventarios.
