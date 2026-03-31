package ar.edu.unlu.chatmvc.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion concreta del Modelo del chat.
 *
 * Esta clase mantiene el estado de la aplicacion:
 *   - Lista de usuarios conectados.
 *   - Historial de mensajes.
 *   - Lista de observadores a notificar.
 *
 * Cuando el estado cambia (nuevo mensaje, usuario conectado, etc.) el Modelo
 * notifica a todos sus observadores registrados mediante el evento correspondiente.
 */
public class Modelo implements IModelo {

    private List<IObservador> observadores;
    private List<String> usuariosConectados;
    private List<Mensaje> mensajes;

    public Modelo() {
        this.observadores = new ArrayList<>();
        this.usuariosConectados = new ArrayList<>();
        this.mensajes = new ArrayList<>();
    }

    // -------------------------------------------------------------------------
    // Gestion de observadores
    // -------------------------------------------------------------------------

    @Override
    public void agregarObservador(IObservador observador) {
        observadores.add(observador);
    }

    @Override
    public void quitarObservador(IObservador observador) {
        observadores.remove(observador);
    }

    /**
     * Recorre todos los observadores registrados y les envia el evento indicado.
     * Este metodo es privado: solo el Modelo decide cuando notificar.
     */
    private void notificarObservadores(Evento evento) {
        for (int i = 0; i < observadores.size(); i++) {
            observadores.get(i).actualizar(evento);
        }
    }

    // -------------------------------------------------------------------------
    // Operaciones del chat
    // -------------------------------------------------------------------------

    @Override
    public void conectarUsuario(String nombre) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("El nombre de usuario no puede estar vacio.");
        }
        if (usuariosConectados.contains(nombre)) {
            throw new Exception("El usuario '" + nombre + "' ya esta conectado.");
        }

        usuariosConectados.add(nombre);
        mensajes.add(new Mensaje("Sistema", nombre + " se ha conectado al chat."));
        notificarObservadores(Evento.USUARIO_CONECTADO);
    }

    @Override
    public void desconectarUsuario(String nombre) throws Exception {
        if (!usuariosConectados.contains(nombre)) {
            throw new Exception("El usuario '" + nombre + "' no estaba conectado.");
        }

        usuariosConectados.remove(nombre);
        mensajes.add(new Mensaje("Sistema", nombre + " se ha desconectado del chat."));
        notificarObservadores(Evento.USUARIO_DESCONECTADO);
    }

    @Override
    public void enviarMensaje(String nombre, String contenido) throws Exception {
        if (!usuariosConectados.contains(nombre)) {
            throw new Exception("El usuario '" + nombre + "' no esta conectado.");
        }
        if (contenido == null || contenido.trim().isEmpty()) {
            throw new Exception("El mensaje no puede estar vacio.");
        }

        mensajes.add(new Mensaje(nombre, contenido));
        notificarObservadores(Evento.NUEVO_MENSAJE);
    }

    // -------------------------------------------------------------------------
    // Consultas de estado
    // -------------------------------------------------------------------------

    @Override
    public List<Mensaje> getMensajes() {
        // Retornamos una copia para proteger el estado interno del Modelo
        return new ArrayList<>(mensajes);
    }

    @Override
    public List<String> getUsuariosConectados() {
        return new ArrayList<>(usuariosConectados);
    }
}
