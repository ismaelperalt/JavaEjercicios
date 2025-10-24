import java.util.Arrays;
import java.util.List;

class Producto {

    private Integer id;
    private String nombre;
    private Double precio;
    private Integer stock;

    public Producto(Integer id, String nombre, Double precio, Integer stock) {

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;

    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Double getPrecio(){
        return precio;
    }

    public Integer getStock(){
        return stock;
    }

    public String toString(){
        return id + nombre + precio + stock ;

    }



}

public class InventarioProduct {

    public static void main(String[] args) {

        List<Producto> productos= Arrays.asList(
            new Producto(1, "Chocolate A", 35.0, 2),
            new Producto(1, "Chocolate B", 45.0, 0),
            new Producto(1, "Chocolate C", 55.0, 3),
            new Producto(1, "Chocolate D", 1.0, 0)

        );

     buscar(productos, 0);

    }

    public static void buscar(List<Producto> productos, int buscar){

        for (Producto producto : productos) {

            if (producto.getStock()==buscar) {

                System.out.println("Valor en stock a buscar: " + buscar);   
                System.out.println(producto.getNombre()+" "+" Stock "+ producto.getStock()); 
                            
            }
            
        }
    }
}
