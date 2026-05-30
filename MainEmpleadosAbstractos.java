// Clase abstracta Empleado
abstract class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Método abstracto para ser especializado por las subclases
    public abstract double calcularSalario();

    // Método concreto para mostrar la información unificada
    public void mostrarDetalles() {
        System.out.println("Empleado: " + nombre + " | Salario Total: $" + calcularSalario());
    }
}

// Clase derivada Gerente
class Gerente extends Empleado {
    private double bono;

    public Gerente(String nombre, double salarioBase, double bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    // El gerente gana el salario base más un bono fijo
    @Override
    public double calcularSalario() {
        return salarioBase + bono;
    }
}

// Clase derivada Vendedor
class Vendedor extends Empleado {
    private double comisiones;

    public Vendedor(String nombre, double salarioBase, double comisiones) {
        super(nombre, salarioBase);
        this.comisiones = comisiones;
    }

    // El vendedor gana el salario base más sus comisiones por ventas
    @Override
    public double calcularSalario() {
        return salarioBase + comisiones;
    }
}

// Clase de prueba
public class MainEmpleadosAbstractos {
    public static void main(String[] args) {
        Empleado gerente = new Gerente("Diana", 3000000, 800000);
        Empleado vendedor = new Vendedor("Pedro", 1300000, 450000);

        System.out.println("--- Detalles de Nomina ---");
        gerente.mostrarDetalles();
        vendedor.mostrarDetalles();
    }
}
