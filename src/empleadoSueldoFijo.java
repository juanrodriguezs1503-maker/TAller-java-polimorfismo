public class empleadoSueldoFijo extends empleado {

    private double sueldoBase;
    private int meses;

    public empleadoSueldoFijo(String nombre, int codigo, double sueldoBase, int meses) {
        super(nombre, codigo, "A sueldo fijo");
        this.sueldoBase = sueldoBase;
        this.meses = meses;
    }

    public empleadoSueldoFijo(String nombre, int codigo) {
        super(nombre, codigo, "A sueldo fijo");
        this.sueldoBase = 1_000_000; // valor por defecto
        this.meses = 1;
    }

    // Solo sueldo base
    public empleadoSueldoFijo(double sueldoBase) {
        super("Sin nombre", 0, "A sueldo fijo");
        this.sueldoBase = sueldoBase;
        this.meses = 1;
    }

    @Override
    public double calcularSalario() {
        return sueldoBase * meses;
    }
}
