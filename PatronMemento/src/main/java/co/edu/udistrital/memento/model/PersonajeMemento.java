package co.edu.udistrital.memento.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Memento que guarda una "foto" del estado de un PersonajeJuego.
 * <p>
 * Esta clase no tiene lógica de negocio, solo almacena datos
 * que luego pueden usarse para restaurar el estado del personaje.
 */
public class PersonajeMemento {

    /** Clase del personaje (Guerrero, Mago, Arquero). */
    private final String clase;

    /** Nivel actual del personaje. */
    private final int nivel;

    /** Puntos de vida actuales. */
    private final int puntosVida;

    /** Puntos de maná actuales. */
    private final int puntosMana;

    /** Puntos disponibles para repartir en estadísticas. */
    private final int puntosDisponibles;

    /** Estadísticas del personaje (fuerza, inteligencia, agilidad). */
    private final Map<String, Integer> estadisticas;

    /**
     * Crea un nuevo memento con el estado del personaje.
     *
     * @param clase             clase del personaje
     * @param nivel             nivel del personaje
     * @param puntosVida        puntos de vida
     * @param puntosMana        puntos de maná
     * @param puntosDisponibles puntos disponibles para repartir
     * @param estadisticas      mapa de estadísticas
     */
    public PersonajeMemento(String clase,
                            int nivel,
                            int puntosVida,
                            int puntosMana,
                            int puntosDisponibles,
                            Map<String, Integer> estadisticas) {
        this.clase = clase;
        this.nivel = nivel;
        this.puntosVida = puntosVida;
        this.puntosMana = puntosMana;
        this.puntosDisponibles = puntosDisponibles;
        // Copia defensiva del mapa de estadísticas
        this.estadisticas = new HashMap<>(estadisticas);
    }

    /**
     * @return clase del personaje guardada en el memento.
     */
    public String getClase() {
        return clase;
    }

    /**
     * @return nivel guardado en el memento.
     */
    public int getNivel() {
        return nivel;
    }

    /**
     * @return puntos de vida guardados en el memento.
     */
    public int getPuntosVida() {
        return puntosVida;
    }

    /**
     * @return puntos de maná guardados en el memento.
     */
    public int getPuntosMana() {
        return puntosMana;
    }

    /**
     * @return puntos disponibles guardados en el memento.
     */
    public int getPuntosDisponibles() {
        return puntosDisponibles;
    }

    /**
     * Retorna una copia del mapa de estadísticas almacenado.
     *
     * @return mapa de estadísticas del personaje en el momento del guardado.
     */
    public Map<String, Integer> getEstadisticas() {
        return new HashMap<>(estadisticas);
    }
}
