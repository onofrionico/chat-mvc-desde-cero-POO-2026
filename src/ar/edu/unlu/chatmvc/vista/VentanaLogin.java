package ar.edu.unlu.chatmvc.vista;

import ar.edu.unlu.chatmvc.controlador.IControlador;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Ventana de inicio de sesion del chat.
 *
 * El usuario ingresa su nombre y presiona "Conectar" para unirse al chat.
 * Si hay algun error (nombre vacio, nombre duplicado), se muestra un
 * mensaje de error en color rojo debajo del boton.
 *
 * Esta ventana solo tiene conocimiento del Controlador (IControlador),
 * nunca del Modelo directamente.
 */
public class VentanaLogin extends Stage {

    private IControlador controlador;
    private TextField campoNombre;
    private Label etiquetaError;

    /**
     * @param controlador El controlador que procesara la accion de conectar.
     */
    public VentanaLogin(IControlador controlador) {
        this.controlador = controlador;
        construirInterfaz();
    }

    /**
     * Construye todos los componentes visuales y los organiza en la escena.
     */
    private void construirInterfaz() {
        setTitle("Chat MVC - Iniciar Sesion");
        setResizable(false);

        VBox contenedor = new VBox(12);
        contenedor.setPadding(new Insets(30));
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setStyle("-fx-background-color: #f5f5f5;");

        Label titulo = new Label("Bienvenido al Chat MVC");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitulo = new Label("Patron: Modelo - Vista - Controlador");
        subtitulo.setStyle("-fx-font-size: 12px; -fx-text-fill: #7f8c8d;");

        Label separador = new Label("");

        Label etiquetaNombre = new Label("Nombre de usuario:");
        etiquetaNombre.setStyle("-fx-font-size: 14px;");

        campoNombre = new TextField();
        campoNombre.setPromptText("Ingrese su nombre...");
        campoNombre.setMaxWidth(250);

        Button botonConectar = new Button("Conectar");
        botonConectar.setDefaultButton(true);
        botonConectar.setMinWidth(120);
        botonConectar.setStyle(
            "-fx-background-color: #3498db; -fx-text-fill: white; " +
            "-fx-font-size: 14px; -fx-padding: 8 20;"
        );
        botonConectar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                manejarConexion();
            }
        });

        etiquetaError = new Label();
        etiquetaError.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 12px;");

        contenedor.getChildren().addAll(
            titulo, subtitulo, separador,
            etiquetaNombre, campoNombre,
            botonConectar, etiquetaError
        );

        Scene escena = new Scene(contenedor, 380, 280);
        setScene(escena);
    }

    /**
     * Se ejecuta cuando el usuario presiona "Conectar" o la tecla Enter.
     */
    private void manejarConexion() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrarError("Por favor ingrese un nombre de usuario.");
            return;
        }
        etiquetaError.setText("");
        controlador.conectarUsuario(nombre);
    }

    /**
     * Muestra un mensaje de error debajo del boton Conectar.
     *
     * @param mensaje Texto del error a mostrar.
     */
    public void mostrarError(String mensaje) {
        etiquetaError.setText(mensaje);
    }

    /**
     * Limpia el campo de nombre y el mensaje de error.
     * Se llama cuando el usuario se desconecta y vuelve al login.
     */
    public void limpiar() {
        campoNombre.clear();
        etiquetaError.setText("");
    }
}
