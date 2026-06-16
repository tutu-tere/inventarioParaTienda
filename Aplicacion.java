import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {
  public static void main(String[] args) {
    TiendaElectronica tienda = new TiendaElectronica();
    Televisor tv1 = new Televisor("Samsung Smart TV", 500.0, 5, 55, "4K");
    ComputadoraPortatil laptop1 = new ComputadoraPortatil("Laptop Gamer", 1200.0, 3, "Asus", 16, "i7");

    tienda.agregarProducto(tv1);
    tienda.agregarProducto(laptop1);

    // Mostrar productos
    System.out.println("Inventario inicial:");
    tienda.mostrarProductos();

    // Realizar ventas
    tienda.realizarVenta("Samsung Smart TV");
    tienda.realizarVenta("Laptop Gamer");
    tienda.realizarVenta("Laptop Gamer");
    tienda.realizarVenta("Laptop Gamer");
    tienda.realizarVenta("Laptop Gamer"); // debería mostrar "Producto agotado"

    // Mostrar productos después de ventas
    System.out.println("\nInventario después de ventas:");
    tienda.mostrarProductos();
  }
}
