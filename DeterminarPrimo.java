public class DeterminarPrimo {
    public static void main(String[] args) {

        int numero=3;

        int resultado = primoD(numero);

        if (resultado==1) {
            System.out.println("Es primo " + numero);
            
        }else{
            System.out.println("No es primo" + numero);
        }

    }

    public static Integer primoD(int num) {

        if (num <= 1) {
            return 0; // 0 y 1 no son primos
        }
        for (int i = 0; i < Math.sqrt(num); i++) {
            if (num % 2 == 0) {

                return 0;
            }
        }
        return 1; // no tiene divisores → es primo
    }

}
