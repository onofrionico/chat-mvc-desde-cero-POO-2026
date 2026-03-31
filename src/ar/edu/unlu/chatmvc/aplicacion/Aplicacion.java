package ar.edu.unlu.chatmvc.aplicacion;

import ar.edu.unlu.chatmvc.controlador.Controlador;
import ar.edu.unlu.chatmvc.modelo.IModelo;
import ar.edu.unlu.chatmvc.modelo.Modelo;
import ar.edu.unlu.chatmvc.vista.VentanaLogin;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Punto de entrada de la aplicacion Chat MVC con JavaFX.
 *
 * Esta clase extiende javafx.application.Application, que es el requisito
 * de JavaFX para iniciar la interfaz grafica. El metodo start() es invocado
 * automaticamente por el framework de JavaFX.
 *
 * Para demostrar el patron Observer del MVC, la aplicacion crea UN SOLO
 * Modelo compartido y DOS sesiones de usuario independientes. Cada sesion
 * tiene su propio Controlador y su propia VentanaLogin.
 *
 * Cuando ambos usuarios se conecten, podras ver como los mensajes de uno
 * aparecen en la ventana del otro gracias al patron Observer.
 */
public class Aplicacion extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // El Modelo es compartido: representa el "servidor" de chat local.
        // Ambos usuarios comparten el mismo estado (mensajes y lista de usuarios).
        IModelo modeloCompartido = new Modelo();

        // ----- Sesion del Usuario 1 -----
        Controlador controlador1 = new Controlador(modeloCompartido);
        VentanaLogin ventanaLogin1 = new VentanaLogin(controlador1);
        controlador1.setVentanaLogin(ventanaLogin1);
        ventanaLogin1.setTitle("Chat MVC - Ventana de Usuario 1");
        ventanaLogin1.show();

        // ----- Sesion del Usuario 2 -----
        // Comparte el mismo modeloCompartido pero tiene su propio controlador
        Controlador controlador2 = new Controlador(modeloCompartido);
        VentanaLogin ventanaLogin2 = new VentanaLogin(controlador2);
        controlador2.setVentanaLogin(ventanaLogin2);
        ventanaLogin2.setTitle("Chat MVC - Ventana de Usuario 2");
        ventanaLogin2.setX(430); // posicionamos la segunda ventana a la derecha
        ventanaLogin2.show();
    }

    /**
     * Metodo main: punto de entrada del programa.
     * En JavaFX 11+, este metodo llama a launch() que inicializa el framework.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
