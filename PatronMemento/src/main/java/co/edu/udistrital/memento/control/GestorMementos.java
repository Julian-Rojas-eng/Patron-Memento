package co.edu.udistrital.memento.control;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

import co.edu.udistrital.memento.model.PersonajeJuego;
import co.edu.udistrital.memento.model.PersonajeMemento;

/**
 * Caretaker del patrón Memento.
 * <p>
 * Se encarga de:
 * <ul>
 *     <li>Manejar el historial de estados (para deshacer).</li>
 *     <li>Manejar el modo preview (aplicar/cancelar cambios temporales).</li>
 *     <li>Guardar y cargar builds con nombre.</li>
 * </ul>
 */
public class GestorMementos {

    /** Pila de estados previos para permitir deshacer. */
    private Deque<PersonajeMemento> historial = new ArrayDeque<>();

    /** Estado original almacenado al iniciar un preview de cambios. */
    private PersonajeMemento previewOriginal;

    /** Mapa de builds guardadas, identificadas por nombre. */
    private Map<String, PersonajeMemento> builds = new HashMap<>();

    // ---------- HISTORIAL (DESHACER) ----------

    /**
     * Guarda el estado actual del personaje en el historial.
     *
     * @param personaje personaje cuyo estado se va a guardar
     */
    public void guardarEnHistorial(PersonajeJuego personaje) {
        historial.push(personaje.crearMemento());
    }

    /**
     * Restaura el estado anterior del personaje si hay estados en el historial.
     *
     * @param personaje personaje a restaurar
     */
    public void deshacer(PersonajeJuego personaje) {
        if (historial.isEmpty()) {
            System.out.println("No hay estados previos para deshacer.");
            return;
        }
        PersonajeMemento m = historial.pop();
        personaje.restaurar(m);
        System.out.println("Se ha deshecho al estado anterior.");
    }

    // ---------- PREVIEW DE CAMBIOS ----------

    /**
     * Inicia un modo preview guardando el estado actual del personaje.
     * <p>
     * Los cambios que se hagan después pueden cancelarse o aplicarse.
     *
     * @param personaje personaje cuyo estado se va a guardar como original de preview
     */
    public void comenzarPreview(PersonajeJuego personaje) {
        if (previewOriginal != null) {
            System.out.println("Ya hay un preview en curso.");
            return;
        }
        previewOriginal = personaje.crearMemento();
        System.out.println("Preview iniciado. Haz tus cambios temporales.");
    }

    /**
     * Cancela el preview y restaura el estado original.
     *
     * @param personaje personaje a restaurar al estado guardado en preview
     */
    public void cancelarPreview(PersonajeJuego personaje) {
        if (previewOriginal == null) {
            System.out.println("No hay preview activo.");
            return;
        }
        personaje.restaurar(previewOriginal);
        previewOriginal = null;
        System.out.println("Preview cancelado. Se volvio al estado original.");
    }

    /**
     * Aplica los cambios hechos en preview.
     * <p>
     * El estado original se guarda en el historial para poder deshacer
     * más adelante.
     *
     * @param personaje personaje sobre el cual se aplican los cambios de preview
     */
    public void aplicarPreview(PersonajeJuego personaje) {
        if (previewOriginal == null) {
            System.out.println("No hay preview activo.");
            return;
        }
        historial.push(previewOriginal);
        previewOriginal = null;
        System.out.println("Cambios de preview aplicados.");
    }

    // ---------- BUILDS GUARDADAS ----------

    /**
     * Guarda la configuración actual del personaje con un nombre de build.
     *
     * @param nombreBuild nombre de la build (por ejemplo, "Build PvP")
     * @param personaje   personaje cuya configuración se guardará
     */
    public void guardarBuild(String nombreBuild, PersonajeJuego personaje) {
        builds.put(nombreBuild, personaje.crearMemento());
        System.out.println("Build '" + nombreBuild + "' guardada.");
    }

    /**
     * Carga una build previamente guardada y la aplica al personaje.
     * <p>
     * Antes de aplicar la build, el estado actual se guarda en el historial.
     *
     * @param nombreBuild nombre de la build a cargar
     * @param personaje   personaje sobre el cual se aplicará la build
     */
    public void cargarBuild(String nombreBuild, PersonajeJuego personaje) {
        PersonajeMemento m = builds.get(nombreBuild);
        if (m == null) {
            System.out.println("No existe la build: " + nombreBuild);
            return;
        }
        guardarEnHistorial(personaje);
        personaje.restaurar(m);
        System.out.println("Build '" + nombreBuild + "' cargada.");
    }
}
