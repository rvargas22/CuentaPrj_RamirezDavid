import java.text.SimpleDateFormat;
import java.util.Date;

public class Cuenta {

    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        inicializarCuenta(pSaldo);
        setNombreCuentaHabiente(nombreCuentaHabiente);
    }

    public Cuenta(double pSaldo) {
        inicializarCuenta(pSaldo);
    }

    private void inicializarCuenta(double pSaldo) {
        if (pSaldo < 0) {
            pSaldo = 0.0;
        }
        this.saldo = pSaldo;

        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.fechaCreacion = f.format(new Date());

        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;

        cantCuentasCreadas++;
        this.codCuenta = this.codCuenta + cantCuentasCreadas;
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        if (pNombreCuentaHabiente != null) {
            String temporalNombreCuentaHabiente = pNombreCuentaHabiente.trim();
            if (!temporalNombreCuentaHabiente.isEmpty()) {
                this.nombreCuentaHabiente = temporalNombreCuentaHabiente;
            }
        }
    }

    public String getCodCuenta() {
        return this.codCuenta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            this.cantDepositosRealizados++;
        }
        return this.saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            this.saldo -= monto;
            this.cantRetirosExitososRealizados++;
        }
        return this.saldo;
    }

    public Boolean validarRetiro(double monto) {
        return (monto > 0 && monto <= this.saldo);
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public String toString() {
        String titular = (this.nombreCuentaHabiente == null || this.nombreCuentaHabiente.trim().isEmpty())
                ? "NO ASIGNADO" : this.nombreCuentaHabiente.trim();

        StringBuilder sb = new StringBuilder();
        sb.append("Cuenta{");
        sb.append("codCuenta=").append(codCuenta);
        sb.append(", saldo=").append(String.format("%.2f", saldo));
        sb.append(", nombreCuentaHabiente=").append(titular);
        sb.append(", fechaCreacion=").append(fechaCreacion);
        sb.append(", cantDepositosRealizados=").append(cantDepositosRealizados);
        sb.append(", cantRetirosExitososRealizados=").append(cantRetirosExitososRealizados);
        sb.append(", cantCuentasCreadas=").append(getCantCuentasCreadas());
        sb.append("}");
        return sb.toString();
    }
}