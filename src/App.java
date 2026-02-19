import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ServiceCuenta service = new ServiceCuenta();

        int opcion;

        do {
            System.out.println("\n=== MENU BANCO ===");
            System.out.println("1. Listar cuentas Ahorro");
            System.out.println("2. Listar cuentas Corriente");
            System.out.println("3. Crear cuenta Ahorro");
            System.out.println("4. Crear cuenta Corriente");
            System.out.println("5. Obtener cuenta por numero");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    for (Ahorro a : service.listarAhorros()) {
                        System.out.println(a);
                    }
                    break;

                case 2:
                    for (Corriente c : service.listarCorrientes()) {
                        System.out.println(c);
                    }
                    break;

                case 3:
                    System.out.print("Numero cuenta: ");
                    String numA = sc.nextLine();
                    System.out.print("DNI: ");
                    long dniA = sc.nextLong();
                    System.out.print("Saldo: ");
                    double saldoA = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Fecha Creacion: ");
                    String fecha = sc.nextLine();

                    Ahorro ahorro = new Ahorro(numA, dniA, saldoA, fecha);
                    service.crearCuenta(ahorro);
                    System.out.println("Cuenta Ahorro creada!");
                    break;

                case 4:
                    System.out.print("Numero cuenta: ");
                    String numC = sc.nextLine();
                    System.out.print("DNI: ");
                    long dniC = sc.nextLong();
                    System.out.print("Saldo: ");
                    double saldoC = sc.nextDouble();
                    System.out.print("Impuesto: ");
                    double impuesto = sc.nextDouble();

                    Corriente corriente = new Corriente(numC, dniC, saldoC, impuesto);
                    service.crearCuenta(corriente);
                    System.out.println("Cuenta Corriente creada!");
                    break;

                case 5:
                    System.out.print("Ingrese numero de cuenta: ");
                    String buscar = sc.nextLine();
                    Cuenta cuenta = service.obtenerCuenta(buscar);

                    if (cuenta != null) {
                        System.out.println(cuenta);
                    } else {
                        System.out.println("Cuenta no encontrada.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
