package ar.edu.unlu.chatmvc.modelo;

/**
 * Interfaz del Observador en el patron Observer (tambien llamado Publisher-Subscriber).
 *
 * Toda clase que quiera ser notificada cuando el Modelo cambie su estado
 * debe implementar esta interfaz. En este ejemplo, la vista VentanaChat
 * implementa IObservador para refrescarse automaticamente.
 *
 * Relacion con MVC:
 *   - El Modelo es el "Sujeto Observable" (notifica cambios).
 *   - Las Vistas son los "Observadores" (reciben notificaciones).
 */
public interface IObservador {

    /**
     * Metodo que el Modelo invoca cada vez que su estado cambia.
     *
     * @param evento El tipo de cambio que ocurrio en el Modelo.
     */
    void actualizar(Evento evento);
}
