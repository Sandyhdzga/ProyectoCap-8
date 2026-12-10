package cap09.ej03;

/** Superclase (equivalente a EmpleadoPorComision3 de la figura 9.12): variables private. */
public class EmpleadoPorComision {
    private final String primerNombre;
    private final String apellidoPaterno;
    private final String numeroSeguroSocial;
    private double ventasBrutas;
    private double tarifaComision;

    public EmpleadoPorComision(String primerNombre, String apellidoPaterno, String numeroSeguroSocial,
                               double ventasBrutas, double tarifaComision) {
        this.primerNombre = primerNombre;
        this.apellidoPaterno = apellidoPaterno;
        this.numeroSeguroSocial = numeroSeguroSocial;
        establecerVentasBrutas(ventasBrutas);
        establecerTarifaComision(tarifaComision);
    }

    public String obtenerPrimerNombre() { return primerNombre; }
    public String obtenerApellidoPaterno() { return apellidoPaterno; }
    public String obtenerNumeroSeguroSocial() { return numeroSeguroSocial; }

    public void establecerVentasBrutas(double ventasBrutas) {
        if (ventasBrutas < 0.0) throw new IllegalArgumentException("Las ventas brutas deben ser >= 0.0");
        this.ventasBrutas = ventasBrutas;
    }
    public double obtenerVentasBrutas() { return ventasBrutas; }

    public void establecerTarifaComision(double tarifaComision) {
        if (tarifaComision <= 0.0 || tarifaComision >= 1.0)
            throw new IllegalArgumentException("La tarifa de comision debe ser > 0.0 y < 1.0");
        this.tarifaComision = tarifaComision;
    }
    public double obtenerTarifaComision() { return tarifaComision; }

    public double ingresos() { return tarifaComision * ventasBrutas; }

    @Override
    public String toString() {
        return String.format("%s: %s %s%n%s: %s%n%s: %.2f%n%s: %.2f",
                "empleado por comision", primerNombre, apellidoPaterno,
                "numero de seguro social", numeroSeguroSocial,
                "ventas brutas", ventasBrutas,
                "tarifa de comision", tarifaComision);
    }
}
