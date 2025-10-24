import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Producto1 {
    private String categoria;
    private String nombre;

    public Producto1(String categoria, String nombre) {
        this.categoria = categoria;
        this.nombre = nombre;

    }

    public String getCategoria() {
        return categoria;
    }

    public String getNombre() {
        return nombre;
    }

   public String toString() {
    return "- " + nombre + " (" + categoria + ")";
}
}

public class AgruparCateoriaStrem {
    public static void main(String[] args) {

        List<Producto1> productos = Arrays.asList(
                new Producto1("Fruta", "Manzana"),
                new Producto1("Fruta", "Pera"),
                new Producto1("Fruta", "Durazno"),
                new Producto1("Verdura", "Peregil"),
                new Producto1("Verdura", "Espinaca"),
                new Producto1("Grano", "Cebada"),
                new Producto1("Grano", "Trigo")

        );

        Map<String, List<Producto1>> agrupar = productos.stream()
                .collect(Collectors.groupingBy(Producto1::getCategoria));

        agrupar.forEach((categoria, lista) -> {
            System.out.println(categoria);
            lista.forEach(l -> {
                System.out.println(l);
            });
        });

    }
}
