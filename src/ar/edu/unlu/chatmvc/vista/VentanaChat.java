package ar.edu.unlu.chatmvc.vista;

import ar.edu.unlu.chatmvc.controlador.IControlador;
import ar.edu.unlu.chatmvc.modelo.Evento;
import ar.edu.unlu.chatmvc.modelo.IObservador;
import ar.edu.unlu.chatmvc.modelo.Mensaje;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.List;

/**
 * Ventana principal del chat donde el usuario envia y recibe mensajes.
 *
 * Implementa IObservador: cuando el Modelo cambia su estado, esta ventana
 * recibe la notificacion a traves del metodo actualizar() y refresca la
 * interfaz grafica con los datos mas recientes pedidos al Controlador.
 *
 * Layout de la ventana:
 * +-----------------------------------------------+
 * | [Titulo]          [Usuario: xxx] [Desconectar] |  <- Panel superior
 * +------------------------------+----------------+
 * |                              |  Usuarios:     |
 * |   Area de mensajes           |  - Juan        |  <- Panel central
 * |   (no editable)              |  - Maria       |
 * |                              |                |
 * +------------------------------+----------------+
 * |  [Campo mensaje..................] [Enviar]    |  <- Panel inferior
 * +-----------------------------------------------+
 */
public class VentanaChat extends Stage implements IObservador {

    private IControlador controlador;
    private String nombreUsuario;

    // Componentes de la interfaz grafica
    private TextArea areaMensajes;
    private ListView<String> listaUsuarios;
    private TextField campoMensaje;

    /**
     * @param controlador  El controlador de esta sesion de usuario.
     * @param nombreUsuario Nombre del usuario conectado en esta ventana.
     */
    public VentanaChat(IControlador controlador, String nombreUsuario) {
        this.controlador = controlador;
        this.nombreUsuario = nombreUsuario;
        construirInterfaz();
    }

    // -------------------------------------------------------------------------
    // Construccion de la interfaz
    // -------------------------------------------------------------------------

    private void construirInterfaz() {
        setTitle("Chat MVC - " + nombreUsuario);
        setMinWidth(640);
        setMinHeight(420);

        BorderPane raiz = new BorderPane();
        raiz.setPadding(new Insets(10));
        raiz.setStyle("-fx-background-color: #ecf0f1;");

        raiz.setTop(construirPanelSuperior());
        BorderPane.setMargin(raiz.getTop(), new Insets(0, 0, 8, 0));

        raiz.setCenter(construirPanelCentral());

        raiz.setBottom(construirPanelInferior());
        BorderPane.setMargin(raiz.getBottom(), new Insets(8, 0, 0, 0));

        // Al cerrar la ventana con la X, desconectamos al usuario
        setOnCloseRequest(new EventHandler<WindowEvent>() {
            @Override
            public void handle(WindowEvent event) {
                event.consume(); // evitamos que se cierre automaticamente
                controlador.desconectarUsuario();
            }
        });

        Scene escena = new Scene(raiz, 720, 500);
        setScene(escena);
    }

    private HBox construirPanelSuperior() {
        HBox panel = new HBox(10);
        panel.setStyle("-fx-background-color: #2c3e50; -fx-padding: 10;");

        Label titulo = new Label("Chat MVC");
        titulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: white;");

        Label etiquetaUsuario = new Label("Conectado como: " + nombreUsuario);
        etiquetaUsuario.setStyle("-fx-font-size: 13px; -fx-text-fill: #bdc3c7;");

        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);

        Button botonDesconectar = new Button("Desconectar");
        botonDesconectar.setStyle(
            "-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-size: 13px;"
        );
        botonDesconectar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                controlador.desconectarUsuario();
            }
        });

        panel.getChildren().addAll(titulo, etiquetaUsuario, espacio, botonDesconectar);
        return panel;
    }

    private HBox construirPanelCentral() {
        HBox panel = new HBox(10);

        // --- Columna izquierda: mensajes ---
        VBox columnaIzquierda = new VBox(5);
        HBox.setHgrow(columnaIzquierda, Priority.ALWAYS);

        Label etiquetaMensajes = new Label("Mensajes:");
        etiquetaMensajes.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        areaMensajes = new TextArea();
        areaMensajes.setEditable(false);
        areaMensajes.setWrapText(true);
        areaMensajes.setStyle("-fx-font-family: monospace; -fx-font-size: 13px;");
        VBox.setVgrow(areaMensajes, Priority.ALWAYS);

        columnaIzquierda.getChildren().addAll(etiquetaMensajes, areaMensajes);

        // --- Columna derecha: lista de usuarios ---
        VBox columnaDerecha = new VBox(5);
        columnaDerecha.setMinWidth(160);
        columnaDerecha.setMaxWidth(200);

        Label etiquetaUsuarios = new Label("Usuarios conectados:");
        etiquetaUsuarios.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        listaUsuarios = new ListView<>();
        VBox.setVgrow(listaUsuarios, Priority.ALWAYS);

        columnaDerecha.getChildren().addAll(etiquetaUsuarios, listaUsuarios);

        panel.getChildren().addAll(columnaIzquierda, columnaDerecha);
        return panel;
    }

    private HBox construirPanelInferior() {
        HBox panel = new HBox(8);

        campoMensaje = new TextField();
        campoMensaje.setPromptText("Escribi tu mensaje aqui...");
        campoMensaje.setStyle("-fx-font-size: 14px;");
        HBox.setHgrow(campoMensaje, Priority.ALWAYS);

        Button botonEnviar = new Button("Enviar");
        botonEnviar.setDefaultButton(true);
        botonEnviar.setMinWidth(80);
        botonEnviar.setStyle(
            "-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-size: 14px;"
        );
        botonEnviar.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                enviarMensaje();
            }
        });

        panel.getChildren().addAll(campoMensaje, botonEnviar);
        return panel;
    }

    // -------------------------------------------------------------------------
    // Logica de la vista
    // -------------------------------------------------------------------------

    private void enviarMensaje() {
        String contenido = campoMensaje.getText().trim();
        if (!contenido.isEmpty()) {
            controlador.enviarMensaje(contenido);
            campoMensaje.clear();
            campoMensaje.requestFocus();
        }
    }

    // -------------------------------------------------------------------------
    // Implementacion de IObservador
    // -------------------------------------------------------------------------

    /**
     * El Modelo llama a este metodo cada vez que su estado cambia.
     * La vista refresca su contenido pidiendo los datos actualizados al Controlador.
     *
     * NOTA: Como este es el ejemplo MVC local (sin RMI), la llamada viene
     * desde el mismo hilo de JavaFX, por lo que no es necesario usar
     * Platform.runLater(). En el ejemplo con RMI si es necesario.
     *
     * @param evento Tipo de cambio que ocurrio en el Modelo.
     */
    @Override
    public void actualizar(Evento evento) {
        refrescarMensajes();
        refrescarUsuarios();
    }

    private void refrescarMensajes() {
        List<Mensaje> mensajes = controlador.getMensajes();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < mensajes.size(); i++) {
            sb.append(mensajes.get(i).toString());
            if (i < mensajes.size() - 1) {
                sb.append("\n");
            }
        }
        areaMensajes.setText(sb.toString());
        // Hacer scroll hasta el ultimo mensaje
        areaMensajes.setScrollTop(Double.MAX_VALUE);
    }

    private void refrescarUsuarios() {
        List<String> usuarios = controlador.getUsuariosConectados();
        listaUsuarios.getItems().clear();
        for (int i = 0; i < usuarios.size(); i++) {
            listaUsuarios.getItems().add(usuarios.get(i));
        }
    }
}
