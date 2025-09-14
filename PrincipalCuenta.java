import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {

    private static final Scanner SC = new Scanner(System.in);
    private static final List<Cuenta> CUENTAS = new ArrayList<Cuenta>();
    private static Cuenta cuentaActual = null;

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1:
                    crearCuenta();
                    break;
                case 2:
                    System.out.println("Cantidad de Cuentas Creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                case 3:
                    listarCuentas();
                    break;
                case 4:
                    seleccionarCuentaActual();
                    break;
                case 5:
                    depositar();
                    break;
                case 6:
                    retirar();
                    break;
                case 7:
                    consultarSaldo();
                    break;
                case 8:
                    consultarEstado();
                    break;
                case 9:
                    asignarNombreCuentaHabiente();
                    break;
                case 0:
                    System.out.println("Saliendo... ¡Gracias!");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
            if (opcion != 0) {
                pausar();
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\nMenú principal");
        System.out.println("1) Crear Cuenta");
        System.out.println("2) Conocer la cantidad de Cuentas Creadas");
        System.out.println("3) Listar Cuentas");
        System.out.println("4) Seleccionar Cuenta actual");
        System.out.println("5) Depositar");
        System.out.println("6) Retirar");
        System.out.println("7) Consultar Saldo");
        System.out.println("8) Consultar Estado (toString)");
        System.out.println("9) Asignar/Editar nombreCuentaHabiente");
        System.out.println("0) Salir");
    }

    private static void pausar() {
        System.out.print("\nPresione Enter para continuar...");
        SC.nextLine();
    }

    private static int leerEntero(String instruccion) {
        while (true) {
            System.out.print(instruccion);
            String temporalEntero = SC.nextLine();
            try {
                return Integer.parseInt(temporalEntero.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Intente nuevamente.");
            }
        }
    }

    private static double leerDouble(String instruccion) {
        while (true) {
            System.out.print(instruccion);
            String temporalDouble = SC.nextLine();
            try {
                return Double.parseDouble(temporalDouble.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Intente nuevamente (use punto decimal).");
            }
        }
    }

    private static String leerTextoNoVacio(String instruccion) {
        while (true) {
            System.out.print(instruccion);
            String s = SC.nextLine();
            if (s != null && !s.trim().isEmpty()) {
                return s.trim();
            }
            System.out.println("El texto no puede estar vacío. Intente nuevamente.");
        }
    }

    private static void crearCuenta() {
        System.out.println("\nCrear Cuenta");
        System.out.println("1) Constructor de UN parámetro (pSaldo)");
        System.out.println("2) Constructor de DOS parámetros (nombreCuentaHabiente, pSaldo)");
        int tipo = leerEntero("Elija 1 o 2: ");
        if (tipo == 1) {
            double saldo = leerDouble("Saldo inicial: ");
            Cuenta temporalSaldoInicial = new Cuenta(saldo);
            CUENTAS.add(temporalSaldoInicial);
            System.out.println("Creada: " + temporalSaldoInicial);
        } else if (tipo == 2) {
            String nombre = leerTextoNoVacio("Nombre del cuentaHabiente: ");
            double saldo = leerDouble("Saldo inicial: ");
            Cuenta temporalSaldoInicial = new Cuenta(nombre, saldo);
            CUENTAS.add(temporalSaldoInicial);
            System.out.println("Creada: " + temporalSaldoInicial);
        } else {
            System.out.println("Tipo de dato inválido.");
        }
    }

    private static void listarCuentas() {
        if (CUENTAS.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
            return;
        }
        System.out.println("\nListado de cuentas:");
        for (Cuenta c : CUENTAS) {
            System.out.println(c);
        }
    }

    private static void seleccionarCuentaActual() {
        if (CUENTAS.isEmpty()) {
            System.out.println("No hay cuentas registradas.");
            return;
        }
        String codigo = leerTextoNoVacio("Ingrese el codCuenta (ej: cta-1): ");
        cuentaActual = null;
        for (Cuenta temporalCuenta : CUENTAS) {
            if (temporalCuenta.getCodCuenta().equalsIgnoreCase(codigo)) {
                cuentaActual = temporalCuenta;
                break;
            }
        }
        if (cuentaActual != null) {
            System.out.println("Cuenta seleccionada: " + cuentaActual.getCodCuenta());
        } else {
            System.out.println("No se encontró una cuenta con el código indicado.");
        }
    }

    private static void depositar() {
        if (!verificarCuentaActual()) return;
        double monto = leerDouble("Monto a depositar: ");
        double nuevoSaldo = cuentaActual.depositar(monto);
        System.out.printf("Saldo posterior al depósito: %.2f%n", nuevoSaldo);
    }

    private static void retirar() {
        if (!verificarCuentaActual()) return;
        double monto = leerDouble("Monto a retirar: ");
        double nuevoSaldo = cuentaActual.retirar(monto);
        System.out.printf("Saldo posterior al retiro: %.2f%n", nuevoSaldo);
    }

    private static void consultarSaldo() {
        if (!verificarCuentaActual()) return;
        System.out.printf("Saldo actual: %.2f%n", cuentaActual.getSaldo());
    }

    private static void consultarEstado() {
        if (!verificarCuentaActual()) return;
        System.out.println(cuentaActual.toString());
    }

    private static void asignarNombreCuentaHabiente() {
        if (!verificarCuentaActual()) return;
        String nombre = leerTextoNoVacio("Nuevo nombre del cuentaHabiente: ");
        cuentaActual.setNombreCuentaHabiente(nombre);
        System.out.println("Actualizado. Estado: " + cuentaActual);
    }

    private static boolean verificarCuentaActual() {
        if (cuentaActual == null) {
            System.out.println("Debe seleccionar primero la cuenta actual (opción 4).");
            return false;
        }
        return true;
    }
}