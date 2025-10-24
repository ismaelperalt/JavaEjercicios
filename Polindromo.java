public class Polindromo {
    public static void main(String[] args) {


        String palabra ="OsO";
        String palabra1= palabra.toLowerCase();
        String resultado="";
        for(int i = palabra1.length()-1;i>=0;i--){

            resultado= resultado+palabra1.charAt(i);

        }

    if (palabra1.equals(resultado)) {
        System.out.println("La palabra polimdroma");
        
    }else{
        System.out.println("No es polindroma");
    }


    }
    
}
