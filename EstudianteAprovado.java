import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Persona {

    private String nombre;
    private Integer edad;
    private Integer nota;

    public Persona(String nombre, int edad, int nota) {

        this.nombre = nombre;
        this.edad = edad;
        this.nota = nota;

    }

    public String getNombre() {
        return nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public Integer getNota() {
        return nota;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", Nota: " + nota;
    }

}

public class EstudianteAprovado {

    public static void main(String[] args) {

        List<Persona> personas = Arrays.asList(
                new Persona("Ismael", 27, 83),
                new Persona("Juan", 30, 73),
                new Persona("Jhonatan", 20, 88),
                new Persona("Jose", 26, 60),
                new Persona("Luis", 27, 69)

        );

        // calcular(personas);

        Map<String,Integer>resultado=aprovados(personas);

        System.out.println("Aprovados: " + resultado);

    }

    public static void calcular(List<Persona> personas) {

        System.out.println("Notas mayores a 70");

        for (Persona persona : personas) {

            if (persona.getNota() > 70) {

                System.out.println(persona.getNombre() + " " + persona.getNota());

            }

        }

    }

    public static Map<String,Integer> aprovados(List<Persona> personas){

        Map<String,Integer>lista = new  HashMap<>();

        for (Persona persona : personas) {

            if (persona.getNota()>70) {
                lista.put(persona.getNombre(), persona.getNota());
            }

            
            
        }

        return lista;

    }
}