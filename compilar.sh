#!/bin/bash
# ============================================================
# Script de compilacion - Chat MVC con JavaFX (Linux/Mac)
# ============================================================
# Edita JAVAFX_LIB con la ruta a tu JavaFX SDK
# Ejemplo: JAVAFX_LIB=/opt/javafx-sdk-17/lib
# ============================================================

JAVAFX_LIB=/opt/javafx-sdk-17/lib

if [ ! -d "$JAVAFX_LIB" ]; then
    echo "ERROR: No se encontro JavaFX en: $JAVAFX_LIB"
    echo "Por favor edita la variable JAVAFX_LIB en este archivo."
    exit 1
fi

mkdir -p bin

echo "Compilando Chat MVC JavaFX..."

javac --module-path "$JAVAFX_LIB" \
      --add-modules javafx.controls \
      -d bin \
      src/ar/edu/unlu/chatmvc/modelo/*.java \
      src/ar/edu/unlu/chatmvc/controlador/*.java \
      src/ar/edu/unlu/chatmvc/vista/*.java \
      src/ar/edu/unlu/chatmvc/aplicacion/*.java

if [ $? -eq 0 ]; then
    echo ""
    echo "Compilacion exitosa! Ejecuta: ./ejecutar.sh"
else
    echo ""
    echo "Error en la compilacion. Revisa los mensajes de error arriba."
fi
