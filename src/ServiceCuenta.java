import java.util.ArrayList;
import java.util.List;

public class ServiceCuenta implements IServiceCuenta {

    private List<Cuenta> cuentas = new ArrayList<>();

    @Override
    public List<Cuenta> listarCuentas() {
        return cuentas;
    }

    @Override
    public Cuenta obtenerCuenta(String numeroCuenta) {
        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta().equals(numeroCuenta)) {
                return c;
            }
        }
        return null;
    }

    @Override
    public void crearCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }


        //para filtrar por tipo
    public List<Ahorro> listarAhorros() {
        List<Ahorro> lista = new ArrayList<>();
        for (Cuenta c : cuentas) {
            if (c instanceof Ahorro) {
                lista.add((Ahorro) c);
            }
        }
        return lista;
    }

    public List<Corriente> listarCorrientes() {
        List<Corriente> lista = new ArrayList<>();
        for (Cuenta c : cuentas) {
            if (c instanceof Corriente) {
                lista.add((Corriente) c);
            }
        }
        return lista;
    }
}
