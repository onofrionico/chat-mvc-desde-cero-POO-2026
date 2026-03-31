package ar.edu.unlu.chatmvc.modelo;

/**
 * Enumera los posibles eventos que el Modelo puede generar para notificar
 * a sus observadores cuando su estado cambia.
 *
 * Este enum forma parte del patron Observer aplicado al patron MVC:
 * el Modelo notifica a sus observadores (las vistas) indicando QUE cambio.
 */
public enum Evento {

    /** Se agrego un nuevo mensaje al chat. */
    NUEVO_MENSAJE,

    /** Un usuario se conecto exitosamente al chat. */
    USUARIO_CONECTADO,

    /** Un usuario se desconecto del chat. */
    USUARIO_DESCONECTADO
}
