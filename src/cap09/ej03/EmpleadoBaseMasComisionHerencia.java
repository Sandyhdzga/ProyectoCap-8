package cap09.ej03;

/** Versión original con HERENCIA (figura 9.13): BaseMasComision "es un" EmpleadoPorComision. */
public class EmpleadoBaseMasComisionHerencia extends EmpleadoPorComision {
    private double salarioBase;

    public EmpleadoBaseMasComisionHerencia(String primerNombre, String apellidoPaterno,
            String numeroSeguroSocial, double ventasBrutas, double tarifaComision, double salarioBase) {
        super(primerNombre, apellidoPaterno, numeroSeguroSocial, ventasBrutas, tarifaComision);
        establecerSalarioBase(salarioBase);
    }

    public void establecerSalarioBase(double salarioBase) {
        if (salarioBase < 0.0) throw new IllegalArgumentException("El salario base debe ser >= 0.0");
        this.salarioBase = salarioBase;
    }
    public double obtenerSalarioBase() { return salarioBase; }

    @Override
    public double ingresos() { return obtenerSalarioBase() + super.ingresos(); }

    @Override
    public String toString() {
        return String.format("%s %s%n%s: %.2f", "con salario base", super.toString(),
                "salario base", obtenerSalarioBase());
    }
}
