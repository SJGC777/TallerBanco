public class Corriente extends Cuenta {

    private double impuesto;
    public Corriente(){
    }

    public Corriente(String numeroCuenta, long dniCliente, double saldoActual, double impuesto){
        super(numeroCuenta, dniCliente, saldoActual);
    }

    public double getImpuesto(){
        return impuesto;
    }

    public void setImpuesto(double impuesto){
        this.impuesto = impuesto;
    }

    @Override
    public String toString() {
        return "Cuenta Corriente {" +
                "NumeroCuenta='" + getNumeroCuenta() + '\'' +
                ", DNI=" + getDniCliente() +
                ", Saldo=" + getSaldoActual() +
                ", Impuesto=" + impuesto +
                '}';
    }
}