// Clase abstracta base
abstract class Figura {

    // Método abstracto (sin cuerpo) que deben implementar las hijas
    public abstract double calcularArea();

    // Método concreto que utiliza el método abstracto
    public void mostrarArea() {
        System.out.println("El área de la figura es: " + calcularArea());
    }
}

// Clase derivada Circulo
class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    // Implementación obligatoria del método abstracto
    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}

// Clase derivada Rectangulo
class Rectangulo extends Figura {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    // Implementación obligatoria del método abstracto
    @Override
    public double calcularArea() {
        return ancho * alto;
    }
}

// Clase de prueba
public class MainFiguras {
    public static void main(String[] args) {
        // Instanciar las clases concretas
        Figura miCirculo = new Circulo(5.0);
        Figura miRectangulo = new Rectangulo(4.0, 6.0);

        System.out.println("--- Prueba de Círculo ---");
        miCirculo.mostrarArea();

        System.out.println("\n--- Prueba de Rectángulo ---");
        miRectangulo.mostrarArea();
    }
}