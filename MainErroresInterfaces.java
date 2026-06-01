interface Dibujable {
    void dibujar();
}

// 1. Intento de implementar una interfaz sin definir sus métodos (INCORRECTO)
// Si una clase usa 'implements', está OBLIGADA a darle cuerpo a TODOS sus métodos abstractos.
// Si no lo hace, el código genera un error de compilación inmediato a menos que la clase sea abstracta.

/* class Cuadrado implements Dibujable {
    // ERROR: Cuadrado is not abstract and does not override abstract method dibujar() in Dibujable
}
*/


// 2. Implementar una interfaz innecesaria o sin sentido técnico (MALA PRÁCTICA)
interface VoladorInnecesario {
    void volar();
}

// Aunque compila si implementamos el método, no tiene coherencia lógica con el objeto del mundo real.
class Piedra implements VoladorInnecesario {
    @Override
    public void volar() {
        // La lógica aquí no tiene sentido para una Piedra
        System.out.println("Las piedras no vuelan por sí mismas.");
    }
}

// Clase de prueba requerida
public class MainErroresInterfaces {
    public static void main(String[] args) {
        System.out.println("Análisis de errores y malas prácticas del Ejercicio 3:");
        System.out.println("1. No proporcionar la implementación de un método de una interfaz da error de compilación.");
        System.out.println("2. Forzar a una clase a implementar contratos que no corresponden a su naturaleza (como una Piedra que vuela) es un diseño de software incorrecto.");
        
        // Ejecución de la mala práctica corregida
        Piedra p = new Piedra();
        p.volar();
    }
}