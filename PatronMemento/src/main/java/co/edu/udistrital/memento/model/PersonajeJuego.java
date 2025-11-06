package co.edu.udistrital.memento.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Clase que representa un personaje del juego.
 * <p>
 * Actúa como Originator en el patrón Memento, ya que
 * puede crear y restaurar su propio memento.
 */
public class PersonajeJuego {

    /** Nombre del personaje. */
    private String nombre;

    /** Clase del personaje: "Guerrero", "Mago" o "Arquero". */
    private String clase;

    /** Nivel actual del personaje. */
    private int nivel;

    /** Puntos de vida actuales. */
    private int puntosVida;

    /** Puntos de maná actuales. */
    private int puntosMana;

    /** Mapa de estadísticas: fuerza, inteligencia, agilidad. */
    private Map<String, Integer> estadisticas;

    /** Puntos disponibles para repartir en las estadísticas. */
    private int puntosDisponibles;

    /**
     * Construye un personaje inicial a nivel 1, con vida, maná
     * y estadísticas básicas.
     *
     * @param nombre nombre del personaje
     * @param clase  clase inicial del personaje
     */
    public PersonajeJuego(String nombre, String clase) {
        this.nombre = nombre;
        cambiarClase(clase); // valida la clase
        this.nivel = 1;
        this.puntosVida = 100;
        this.puntosMana = 50;
        this.puntosDisponibles = 10;

        this.estadisticas = new HashMap<>();
        this.estadisticas.put("fuerza", 5);
        this.estadisticas.put("inteligencia", 5);
        this.estadisticas.put("agilidad", 5);
    }

    // ---------- LÓGICA DEL PERSONAJE ----------

    /**
     * Cambia la clase del personaje si es válida.
     *
     * @param nuevaClase nueva clase del personaje ("Guerrero", "Mago", "Arquero")
     * @throws IllegalArgumentException si la clase no es válida
     */
    public void cambiarClase(String nuevaClase) {
        if (!nuevaClase.equals("Guerrero") &&
            !nuevaClase.equals("Mago") &&
            !nuevaClase.equals("Arquero")) {
            throw new IllegalArgumentException("Clase invalida: " + nuevaClase);
        }
        this.clase = nuevaClase;
    }

    /**
     * Sube el nivel del personaje y aumenta sus atributos
     * básicos y los puntos disponibles para repartir.
     */
    public void subirNivel() {
        nivel++;
        puntosVida += 10;
        puntosMana += 5;
        puntosDisponibles += 5;
    }

    /**
     * Aumenta una estadística usando puntos disponibles.
     * <p>
     * Valida que la estadística exista, que la cantidad sea positiva,
     * que no exceda los puntos disponibles y que la estadística no quede negativa.
     *
     * @param estadistica nombre de la estadística (fuerza, inteligencia, agilidad)
     * @param cantidad    puntos a sumar a la estadística
     * @throws IllegalArgumentException si la estadística no existe, la cantidad no es válida
     *                                  o no hay puntos suficientes
     */
    public void distribuirPuntos(String estadistica, int cantidad) {
        if (!estadisticas.containsKey(estadistica)) {
            throw new IllegalArgumentException("Estadistica invalida: " + estadistica);
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
        if (cantidad > puntosDisponibles) {
            throw new IllegalArgumentException("No hay puntos suficientes. Disponibles: " + puntosDisponibles);
        }

        int actual = estadisticas.get(estadistica);
        int nuevo = actual + cantidad;

        if (nuevo < 0) {
            throw new IllegalArgumentException("La estadistica no puede ser negativa.");
        }

        estadisticas.put(estadistica, nuevo);
        puntosDisponibles -= cantidad;
    }

    /**
     * Simula la acción de equipar un ítem.
     * <p>
     * En esta versión solo se muestra un mensaje por consola.
     *
     * @param item nombre del ítem a equipar
     */
    public void equiparItem(String item) {
        System.out.println(nombre + " equipa el item: " + item);
    }

    /**
     * Muestra en consola el estado actual del personaje.
     */
    public void mostrarEstado() {
        System.out.println("=== Estado del personaje ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Clase: " + clase);
        System.out.println("Nivel: " + nivel);
        System.out.println("Vida: " + puntosVida);
        System.out.println("Mana: " + puntosMana);
        System.out.println("Puntos disponibles: " + puntosDisponibles);
        System.out.println("Estadisticas: " + estadisticas);
        System.out.println("============================");
    }

    // ---------- PATRÓN MEMENTO ----------

    /**
     * Crea un memento con el estado actual del personaje.
     *
     * @return instancia de PersonajeMemento con una copia del estado.
     */
    public PersonajeMemento crearMemento() {
        return new PersonajeMemento(clase, nivel, puntosVida, puntosMana, puntosDisponibles, estadisticas);
    }

    /**
     * Restaura el estado del personaje a partir de un memento.
     *
     * @param m memento desde el cual se restaurará el estado
     */
    public void restaurar(PersonajeMemento m) {
        if (m == null) {
            return;
        }
        this.clase = m.getClase();
        this.nivel = m.getNivel();
        this.puntosVida = m.getPuntosVida();
        this.puntosMana = m.getPuntosMana();
        this.puntosDisponibles = m.getPuntosDisponibles();
        this.estadisticas = m.getEstadisticas();
    }
}
