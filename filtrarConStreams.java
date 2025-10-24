import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class filtrarConStreams {
    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(2,3,4,4,5);

        List<Integer> lista= numeros.stream()

        .filter(k-> k%2==0)
        .map(c-> c*2)
        .collect(Collectors.toList());

        ;
        System.out.println("Números pares: " + lista);
        
    }


    
}
