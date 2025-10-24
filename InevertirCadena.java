public class InevertirCadena {

    public static void main(String[] args) {

        String palabra = "hola mundo";

        String resultado = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {

            resultado = resultado + palabra.charAt(i);

        }

        System.out.println("palabra alrevezs "+ resultado);

    }

  

}
