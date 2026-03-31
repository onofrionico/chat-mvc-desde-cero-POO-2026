package ar.edu.unlu.chatmvc.controlador;

import ar.edu.unlu.chatmvc.modelo.Mensaje;

import java.util.List;

/**
 * Interfaz del Controlador en el patron MVC.
 *
 * El Controlador actua como intermediario entre la Vista y el Modelo:
 *   - La Vista llama metodos del Controlador cuando el usuario realiza acciones.
 *   - El Controlador procesa esas acciones invocando al Modelo.
 *   - La Vista nunca accede directamente al Modelo para modificar su estado.
 *
 * La Vista SI puede pedir datos al Controlador (getMensajes, getUsuariosConectados)
 * para refrescar su contenido cuando recibe una notificacion del Modelo.
 */
public interface IControlador {

    /**
     * Solicita conectar un usuario al chat.
     *
     * @param nombre Nombre ingresado por el usuario en la ventana de login.
     */
    void conectarUsuario(String nombre);

    /**
     * Solicita desconectar al usuario actualmente conectado en esta sesion.
     */
    void desconectarUsuario();

    /**
     * Solicita enviar un mensaje al chat.
     *
     * @param contenido Texto del mensaje a enviar.
     */
    void enviarMensaje(String contenido);

    /**
     * Retorna la lista actual de mensajes del chat.
     * La Vista llama a este metodo para refrescar el area de mensajes.
     */
    List<Mensaje> getMensajes();

    /**
     * Retorna la lista de nombres de usuarios actualmente conectados.
     * La Vista llama a este metodo para refrescar la lista de usuarios.
     */
    List<String> getUsuariosConectados();
}
