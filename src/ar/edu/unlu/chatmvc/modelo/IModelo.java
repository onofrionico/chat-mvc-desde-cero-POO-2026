package ar.edu.unlu.chatmvc.modelo;

import java.util.List;

/**
 * Interfaz que define el contrato del Modelo en el patron MVC.
 *
 * El Modelo es responsable de la logica de negocio y el estado de la
 * aplicacion. Gestiona los usuarios conectados, los mensajes del chat y
 * notifica a sus observadores (las vistas) cuando algo cambia.
 *
 * Programar contra esta interfaz (en lugar de la clase concreta Modelo)
 * permite cambiar la implementacion sin afectar al resto del sistema.
 */
public interface IModelo {

    // -------------------------------------------------------------------------
    // Gestion de observadores (patron Observer)
    // -------------------------------------------------------------------------

    /**
     * Registra un observador para recibir notificaciones de cambios.
     *
     * @param observador El objeto que desea ser notificado.
     */
    void agregarObservador(IObservador observador);

    /**
     * Elimina un observador: ya no recibira notificaciones.
     *
     * @param observador El objeto que deja de ser notificado.
     */
    void quitarObservador(IObservador observador);

    // -------------------------------------------------------------------------
    // Operaciones del chat
    // -------------------------------------------------------------------------

    /**
     * Conecta un usuario al chat.
     *
     * @param nombre Nombre del usuario a conectar.
     * @throws Exception Si el nombre esta vacio o el usuario ya esta conectado.
     */
    void conectarUsuario(String nombre) throws Exception;

    /**
     * Desconecta un usuario del chat.
     *
     * @param nombre Nombre del usuario a desconectar.
     * @throws Exception Si el usuario no estaba conectado.
     */
    void desconectarUsuario(String nombre) throws Exception;

    /**
     * Envia un mensaje al chat en nombre de un usuario conectado.
     *
     * @param nombre    Nombre del usuario que envia el mensaje.
     * @param contenido Texto del mensaje.
     * @throws Exception Si el usuario no esta conectado o el mensaje esta vacio.
     */
    void enviarMensaje(String nombre, String contenido) throws Exception;

    // -------------------------------------------------------------------------
    // Consultas de estado
    // -------------------------------------------------------------------------

    /**
     * Retorna una copia de la lista de mensajes del chat.
     */
    List<Mensaje> getMensajes();

    /**
     * Retorna una copia de la lista de nombres de usuarios conectados.
     */
    List<String> getUsuariosConectados();
}
