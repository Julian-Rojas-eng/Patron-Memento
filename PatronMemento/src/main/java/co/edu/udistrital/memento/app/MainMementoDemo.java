package co.edu.udistrital.memento.app;

import co.edu.udistrital.memento.control.GestorMementos;
import co.edu.udistrital.memento.model.PersonajeJuego;

/**
 * Clase de prueba para demostrar el uso del patrón Memento
 * en el sistema de personalización de un personaje de juego.
 */
public class MainMementoDemo {

    /**
     * Método principal que ejecuta una demostración del patrón Memento.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        PersonajeJuego pj = new PersonajeJuego("Alduin", "Guerrero");
        GestorMementos gestor = new GestorMementos();

        // Estado inicial
        pj.mostrarEstado();

        // Guardar estado inicial en historial
        gestor.guardarEnHistorial(pj);

        // Cambios normales (sin preview)
        pj.subirNivel();
        pj.distribuirPuntos("fuerza", 3);
        pj.distribuirPuntos("agilidad", 2);
        pj.mostrarEstado();

        // Deshacer cambios
        gestor.deshacer(pj);
        pj.mostrarEstado();

        // -------- PREVIEW 1: se cancela --------
        gestor.comenzarPreview(pj);
        pj.cambiarClase("Mago");
        pj.subirNivel();
        pj.distribuirPuntos("inteligencia", 5);
        System.out.println("Despues de cambios en preview (antes de cancelar):");
        pj.mostrarEstado();

        gestor.cancelarPreview(pj);
        System.out.println("Despues de cancelar el preview:");
        pj.mostrarEstado();

        // -------- PREVIEW 2: se aplica --------
        gestor.comenzarPreview(pj);
        pj.cambiarClase("Arquero");
        pj.subirNivel();
        pj.distribuirPuntos("agilidad", 4);
        System.out.println("Preview 2, antes de aplicar:");
        pj.mostrarEstado();

        gestor.aplicarPreview(pj);
        System.out.println("Despues de aplicar preview:");
        pj.mostrarEstado();

        // -------- BUILDS GUARDADAS --------

        // Guardar build PvE
        gestor.guardarBuild("Build PvE", pj);

        // Cambiar nuevamente (por ejemplo, build enfocada en Mago)
        gestor.comenzarPreview(pj);
        pj.cambiarClase("Mago");
        pj.subirNivel();
        pj.distribuirPuntos("inteligencia", 5);
        gestor.aplicarPreview(pj);

        // Guardar build PvP
        gestor.guardarBuild("Build PvP", pj);
        System.out.println("Estado actual (Build PvP):");
        pj.mostrarEstado();

        // Cargar build PvE
        gestor.cargarBuild("Build PvE", pj);
        System.out.println("Estado despues de cargar Build PvE:");
        pj.mostrarEstado();
    }
}
