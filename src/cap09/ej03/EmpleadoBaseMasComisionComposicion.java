package cap09.ej03;

/**
 * Ejercicio 9.3 - Misma funcionalidad con COMPOSICIÓN: la clase "tiene un" EmpleadoPorComision
 * y delega en él, en lugar de extenderlo.
 */
public class EmpleadoBaseMasComisionComposicion {
    private final EmpleadoPorComision empleadoPorComision;  // relación "tiene un"
    private double salarioBase;

    public EmpleadoBaseMasComisionComposicion(String primerNombre, String apellidoPaterno,
            String numeroSeguroSocial, double ventasBrutas, double tarifaComision, double salarioBase) {
        empleadoPorComision = new EmpleadoPorComision(primerNombre, apellidoPaterno,
                numeroSeguroSocial, ventasBrutas, tarifaComision);
        establecerSalarioBase(salarioBase);
    }

    // Delegación: hay que reenviar manualmente cada método que se desea exponer
    public String obtenerPrimerNombre() { return empleadoPorComision.obtenerPrimerNombre(); }
    public String obtenerApellidoPaterno() { return empleadoPorComision.obtenerApellidoPaterno(); }
    public String obtenerNumeroSeguroSocial() { return empleadoPorComision.obtenerNumeroSeguroSocial(); }
    public void establecerVentasBrutas(double v) { empleadoPorComision.establecerVentasBrutas(v); }
    public double obtenerVentasBrutas() { return empleadoPorComision.obtenerVentasBrutas(); }
    public void establecerTarifaComision(double t) { empleadoPorComision.establecerTarifaComision(t); }
    public double obtenerTarifaComision() { return empleadoPorComision.obtenerTarifaComision(); }

    public void establecerSalarioBase(double salarioBase) {
        if (salarioBase < 0.0) throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }
    public double obtenerSalarioBase() { return salarioBase; }

    public double ingresos() { return salarioBase + empleadoPorComision.ingresos(); }

    @Override
    public String toString() {
        return String.format("%s %s%n%s: %.2f", "con salario base", empleadoPorComision,
                "salario base", salarioBase);
    }
}
