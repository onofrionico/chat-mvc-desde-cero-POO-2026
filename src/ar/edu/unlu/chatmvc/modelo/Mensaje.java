package ar.edu.unlu.chatmvc.modelo;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa un mensaje enviado en el chat.
 *
 * Contiene el nombre del autor, el contenido del mensaje y la hora de envio.
 * Esta clase es un simple objeto de datos (Value Object) que no tiene logica
 * de negocio propia.
 */
public class Mensaje {

    private String autor;
    private String contenido;
    private LocalTime hora;

    /**
     * Crea un nuevo mensaje registrando automaticamente la hora actual.
     *
     * @param autor     Nombre del usuario que envia el mensaje.
     * @param contenido Texto del mensaje.
     */
    public Mensaje(String autor, String contenido) {
        this.autor = autor;
        this.contenido = contenido;
        this.hora = LocalTime.now();
    }

    public String getAutor() {
        return autor;
    }

    public String getContenido() {
        return contenido;
    }

    public LocalTime getHora() {
        return hora;
    }

    /**
     * Retorna una representacion legible del mensaje con formato:
     * [HH:mm] Autor: Contenido
     */
    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
        return "[" + hora.format(formato) + "] " + autor + ": " + contenido;
    }
}
