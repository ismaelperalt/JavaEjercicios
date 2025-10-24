import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Empleado {

    private String nombre;
    private Double salario;

    public Empleado(String nombre, Double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public Double getSalario() {
        return salario;
    }

    public String toString() {
        return nombre + salario;
    }

}

public class EmpleadoSalario {
    public static void main(String[] args) {

        List<Empleado> empleados = Arrays.asList(
            new Empleado("Ismael", 1200.0),
            new Empleado("Liliana", 700.0),
            new Empleado("Juan", 1700.0)
        );

       List<Empleado> lista = empleados.stream()
       .sorted((e1,e2)->Double.compare(e2.getSalario(),e1.getSalario()))
       .collect(Collectors.toList());

       lista.stream().forEach(e->{
        System.out.println("Nombre: " + e.getNombre()+ " -> Salario: "+e.getSalario());
       });
        

    }
}