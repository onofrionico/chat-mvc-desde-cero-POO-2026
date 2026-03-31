package ar.edu.unlu.chatmvc.controlador;

import ar.edu.unlu.chatmvc.modelo.IModelo;
import ar.edu.unlu.chatmvc.modelo.Mensaje;
import ar.edu.unlu.chatmvc.vista.VentanaChat;
import ar.edu.unlu.chatmvc.vista.VentanaLogin;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion del Controlador en el patron MVC.
 *
 * Cada usuario tiene su propio Controlador. Este objeto:
 *   1. Recibe acciones de la VentanaLogin y VentanaChat.
 *   2. Las traduce en llamadas al Modelo.
 *   3. Gestiona la navegacion entre ventanas (login -> chat -> login).
 *
 * Ejemplo de flujo de conexion:
 *   VentanaLogin   ->  Controlador.conectarUsuario("Juan")
 *   Controlador    ->  Modelo.conectarUsuario("Juan")       [puede lanzar Exception]
 *   Modelo         ->  notifica a VentanaChat (USUARIO_CONECTADO)
 *   VentanaChat    ->  refresca la lista de usuarios y mensajes
 *   Controlador    ->  muestra VentanaChat, oculta VentanaLogin
 */
public class Controlador implements IControlador {

    private IModelo modelo;
    private VentanaLogin ventanaLogin;
    private VentanaChat ventanaChat;
    private String nombreUsuarioActual;

    /**
     * @param modelo El modelo compartido por todos los controladores de la aplicacion.
     */
    public Controlador(IModelo modelo) {
        this.modelo = modelo;
    }

    public void setVentanaLogin(VentanaLogin ventanaLogin) {
        this.ventanaLogin = ventanaLogin;
    }

    // -------------------------------------------------------------------------
    // Implementacion de IControlador
    // -------------------------------------------------------------------------

    @Override
    public void conectarUsuario(String nombre) {
        try {
            // Creamos la VentanaChat y la registramos como observador
            // ANTES de llamar al modelo, para que reciba el primer evento.
            ventanaChat = new VentanaChat(this, nombre);
            modelo.agregarObservador(ventanaChat);

            // Conectamos al usuario en el modelo
            modelo.conectarUsuario(nombre);

            // Si llego hasta aqui, la conexion fue exitosa
            nombreUsuarioActual = nombre;
            ventanaChat.show();
            ventanaLogin.hide();

        } catch (Exception e) {
            // Si fallo, limpiamos la ventana de chat que creamos
            modelo.quitarObservador(ventanaChat);
            ventanaChat = null;
            ventanaLogin.mostrarError(e.getMessage());
        }
    }

    @Override
    public void desconectarUsuario() {
        if (nombreUsuarioActual == null) {
            return;
        }
        try {
            modelo.desconectarUsuario(nombreUsuarioActual);
            modelo.quitarObservador(ventanaChat);
            ventanaChat.close();
            ventanaChat = null;
            nombreUsuarioActual = null;
            ventanaLogin.limpiar();
            ventanaLogin.show();
        } catch (Exception e) {
            System.err.println("Error al desconectar usuario: " + e.getMessage());
        }
    }

    @Override
    public void enviarMensaje(String contenido) {
        if (nombreUsuarioActual == null) {
            return;
        }
        try {
            modelo.enviarMensaje(nombreUsuarioActual, contenido);
        } catch (Exception e) {
            System.err.println("Error al enviar mensaje: " + e.getMessage());
        }
    }

    @Override
    public List<Mensaje> getMensajes() {
        return modelo.getMensajes();
    }

    @Override
    public List<String> getUsuariosConectados() {
        return modelo.getUsuariosConectados();
    }
}
