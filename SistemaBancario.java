
class Cuenta {

    private String nCuenta;
    private Double saldo;

    public Cuenta(String nCuenta, Double saldoInicial) {

        this.nCuenta = nCuenta;
        this.saldo = saldoInicial;

    }

    public String getNCuenta(){
        return nCuenta;
    }

    public Double getSaldo(){
        return saldo;
    }

    public void depositar(Double monto) {

        if (monto > 0) {

            saldo = saldo + monto;

            System.out.println("Deposito exitoso : " + monto);

        } else {
            System.out.println("Deposito no Ejecutado");
        }

    }

    public void retirar(Double monto) {

        if (monto > 0 && monto <= saldo) {

            saldo = saldo - monto;

            System.out.println("El retiro se reliazo con exito:" + saldo);

        } else if (monto > saldo) {
            System.out.println("Saldo insuficiente");

        }

        else {
            System.out.println("Error");
        }

    }
 
    public void mostrar(){

        System.out.println("Numero de Cuenta: " + nCuenta);
        System.out.println("Saldo: "+ saldo);
    }
}

public class SistemaBancario {

    public static void main(String[] args) {

        Cuenta c = new Cuenta("dfsfsdf", 1000.0); 

        c.mostrar();

        c.depositar(100.0);

        c.retirar(200.0);
        c.mostrar();

    }

}