@echo off
REM ============================================================
REM Script de compilacion - Chat MVC con JavaFX (Windows)
REM ============================================================
REM
REM REQUISITOS PREVIOS:
REM   1. Java 11 o 17 instalado
REM   2. JavaFX SDK descargado de: https://gluonhq.com/products/javafx/
REM
REM INSTRUCCIONES:
REM   Edita la variable JAVAFX_LIB con la ruta a tu JavaFX SDK
REM   Ejemplo: SET JAVAFX_LIB=C:\javafx-sdk-17.0.2\lib
REM ============================================================

SET JAVAFX_LIB=C:\javafx-sdk-17\lib

IF NOT EXIST "%JAVAFX_LIB%" (
    echo ERROR: No se encontro JavaFX en: %JAVAFX_LIB%
    echo Por favor edita la variable JAVAFX_LIB en este archivo.
    pause
    exit /b 1
)

IF NOT EXIST bin mkdir bin

echo Compilando Chat MVC JavaFX...

javac --module-path "%JAVAFX_LIB%" ^
      --add-modules javafx.controls ^
      -d bin ^
      src\ar\edu\unlu\chatmvc\modelo\*.java ^
      src\ar\edu\unlu\chatmvc\controlador\*.java ^
      src\ar\edu\unlu\chatmvc\vista\*.java ^
      src\ar\edu\unlu\chatmvc\aplicacion\*.java

IF %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilacion exitosa! Ejecuta: ejecutar.bat
) ELSE (
    echo.
    echo Error en la compilacion. Revisa los mensajes de error arriba.
)
pause
