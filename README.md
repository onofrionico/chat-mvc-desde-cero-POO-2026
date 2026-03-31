# Chat MVC con JavaFX

Ejemplo de chat que implementa el patron **Modelo - Vista - Controlador (MVC)**
con interfaz grafica construida en **JavaFX**.

Este proyecto es la version JavaFX del ejemplo original de la catedra.

---

## Patron MVC aplicado

```
  [VentanaLogin]                    [VentanaChat]
       |                                 |
       |  accion del usuario             |  accion del usuario
       v                                 v
  [Controlador] -----> [Modelo] <----- [Controlador]
                           |
                           | notifica (patron Observer)
                           v
                      [VentanaChat]
                      [VentanaChat]
```

- **Modelo**: Gestiona el estado (usuarios, mensajes). Notifica a sus observadores cuando cambia.
- **Vista**: VentanaLogin y VentanaChat. Solo conoce al Controlador (nunca modifica el Modelo directamente).
- **Controlador**: Intermediario entre Vista y Modelo. Traduce acciones de usuario en operaciones del Modelo.

---

## Patron Observer en accion

El Modelo mantiene una lista de **IObservador**. Cuando un usuario envia un
mensaje o se conecta/desconecta, el Modelo llama a `actualizar(Evento)` en
cada observador registrado.

En este ejemplo, VentanaChat implementa IObservador. Al abrirse la aplicacion
se crean DOS ventanas de chat para que puedas ver en tiempo real como los
mensajes de un usuario aparecen en la ventana del otro.

---

## Estructura del proyecto

```
src/
  ar/edu/unlu/chatmvc/
    modelo/
      Evento.java          <- Enum con los tipos de eventos del Modelo
      IObservador.java     <- Interfaz del patron Observer
      Mensaje.java         <- Clase de datos: autor, contenido, hora
      IModelo.java         <- Contrato del Modelo
      Modelo.java          <- Implementacion del Modelo
    controlador/
      IControlador.java    <- Contrato del Controlador
      Controlador.java     <- Implementacion del Controlador
    vista/
      VentanaLogin.java    <- Pantalla de inicio de sesion (JavaFX)
      VentanaChat.java     <- Pantalla de chat (JavaFX, implementa IObservador)
    aplicacion/
      Aplicacion.java      <- Clase principal (extiende Application de JavaFX)
```

---

## Como ejecutar

### Requisitos
- Java 11 o 17 instalado
- JavaFX SDK 17 descargado desde: https://gluonhq.com/products/javafx/

### Pasos

1. Edita `compilar.bat` (Windows) o `compilar.sh` (Linux/Mac)
   y cambia la variable `JAVAFX_LIB` con la ruta a tu JavaFX SDK.

2. Compila:
   ```
   compilar.bat   (Windows)
   ./compilar.sh  (Linux/Mac)
   ```

3. Ejecuta:
   ```
   ejecutar.bat   (Windows)
   ./ejecutar.sh  (Linux/Mac)
   ```

Se abriran DOS ventanas de login. Conecta un usuario en cada una y podes
chatear entre ellas para ver el patron Observer en funcionamiento.

---

## Diferencia con el ejemplo RMI

En este ejemplo el Modelo vive **en la misma JVM** que las vistas.
Los observadores son objetos Java comunes (no remotos).

En el ejemplo **Chat RMI-MVC**, el Modelo corre en un **servidor separado**
y las vistas se conectan via RMI. Eso permite chatear entre maquinas distintas.
