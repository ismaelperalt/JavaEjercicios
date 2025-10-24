import java.util.Arrays;
import java.util.List;

public class ContarVocalesConstantes {
    public static void main(String[] args) {

        String palabra = "matematicas";
        int vocales = 0;
        int consonantes=0;

        List<String> letras = Arrays.asList(palabra.split(""));

        for (int i = 0; i < letras.size(); i++) {

            if (letras.get(i).equals("a")
                    || letras.get(i).equals("e")
                    || letras.get(i).equals("i")
                    || letras.get(i).equals("o")
                    || letras.get(i).equals("u")) {

                vocales++;

            }else{
               consonantes++;
            }
        }
        System.out.println("Palabra " + '"'+palabra+ '"' );
        System.out.println("Vocales " + vocales);
        System.out.println("Consonantes " + consonantes);

    }
}
