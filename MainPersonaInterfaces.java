// Interfaz 1
interface Hablador {
    void hablar(); // Método abstracto por defecto en una interfaz
}

// Interfaz 2
interface Trabajador {
    void trabajar();
}

// Clase Persona que implementa ambas interfaces usando comas
class Persona implements Hablador, Trabajador {
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    // Implementación obligatoria del método de Hablador
    @Override
    public void hablar() {
        System.out.println(nombre + " dice: ¡Hola! Estoy conversando.");
    }

    // Implementación obligatoria del método de Trabajador
    @Override
    public void trabajar() {
        System.out.println(nombre + " está trabajando en sus proyectos.");
    }
}

// Clase de prueba
public class MainPersonaInterfaces {
    public static void main(String[] args) {
        // Instanciar el objeto Persona
        Persona pers = new Persona("Juan");

        // Validar el funcionamiento de ambos métodos
        pers.hablar();
        pers.trabajar();
    }
}